-- =============================================
-- 在线招聘求职系统 数据库脚本
-- 使用方法：在 MySQL 中执行本文件即可建库、建表并导入示例数据
-- 演示账号（密码均为 123456，库中以 MD5 摘要形式保存）：
--   求职者：zhangsan / lisi
--   企业：xingchen_hr（星辰科技）、yunfan_hr（云帆软件）、lanqiao_hr（蓝桥网络）
-- =============================================

CREATE DATABASE IF NOT EXISTS recruit_db DEFAULT CHARACTER SET utf8mb4;
USE recruit_db;

-- 用户表：role=seeker 求职者，role=company 企业
DROP TABLE IF EXISTS messages;
DROP TABLE IF EXISTS favorites;
DROP TABLE IF EXISTS applications;
DROP TABLE IF EXISTS jobs;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    id            INT PRIMARY KEY AUTO_INCREMENT,
    username      VARCHAR(50)  NOT NULL UNIQUE COMMENT '用户名',
    password      VARCHAR(100) NOT NULL COMMENT '密码(MD5摘要)',
    role          VARCHAR(10)  NOT NULL COMMENT 'seeker求职者/company企业',
    real_name     VARCHAR(50)  COMMENT '姓名',
    phone         VARCHAR(20)  COMMENT '手机号',
    email         VARCHAR(100) COMMENT '邮箱',
    company_name  VARCHAR(100) COMMENT '公司名称(企业用户)',
    company_intro TEXT         COMMENT '公司介绍(企业用户)',
    school        VARCHAR(100) COMMENT '学校(求职者简历)',
    major         VARCHAR(100) COMMENT '专业(求职者简历)',
    skills        VARCHAR(255) COMMENT '技能特长(求职者简历)',
    intro         TEXT         COMMENT '自我介绍(求职者简历)',
    create_time   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 职位表
CREATE TABLE jobs (
    id           INT PRIMARY KEY AUTO_INCREMENT,
    company_id   INT NOT NULL COMMENT '发布企业(用户id)',
    title        VARCHAR(100) NOT NULL COMMENT '职位名称',
    company_name VARCHAR(100) COMMENT '公司名称',
    city         VARCHAR(30)  COMMENT '工作城市',
    salary_min   INT DEFAULT 0 COMMENT '最低月薪(元)',
    salary_max   INT DEFAULT 0 COMMENT '最高月薪(元)',
    category     VARCHAR(30)  COMMENT '职位类别',
    job_type     VARCHAR(10)  COMMENT '全职/兼职/实习',
    description  TEXT         COMMENT '职位描述',
    requirement  TEXT         COMMENT '任职要求',
    status       TINYINT DEFAULT 1 COMMENT '1招聘中 0已下线',
    create_time  DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    FOREIGN KEY (company_id) REFERENCES users(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='职位表';

-- 投递记录表
CREATE TABLE applications (
    id           INT PRIMARY KEY AUTO_INCREMENT,
    job_id       INT NOT NULL COMMENT '职位id',
    seeker_id    INT NOT NULL COMMENT '求职者id',
    job_title    VARCHAR(100) COMMENT '职位名称(快照)',
    company_name VARCHAR(100) COMMENT '公司名称(快照)',
    seeker_name  VARCHAR(50)  COMMENT '求职者姓名(快照)',
    phone        VARCHAR(20)  COMMENT '联系电话(快照)',
    email        VARCHAR(100) COMMENT '邮箱(快照)',
    resume       TEXT         COMMENT '简历信息(快照)',
    status       VARCHAR(10) DEFAULT '待处理' COMMENT '待处理/已查看/邀面试/已拒绝',
    apply_time   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '投递时间',
    UNIQUE KEY uk_job_seeker (job_id, seeker_id),
    FOREIGN KEY (job_id) REFERENCES jobs(id),
    FOREIGN KEY (seeker_id) REFERENCES users(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='投递记录表';

-- 收藏表
CREATE TABLE favorites (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    seeker_id   INT NOT NULL COMMENT '求职者id',
    job_id      INT NOT NULL COMMENT '职位id',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
    UNIQUE KEY uk_fav (seeker_id, job_id),
    FOREIGN KEY (seeker_id) REFERENCES users(id),
    FOREIGN KEY (job_id) REFERENCES jobs(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收藏表';

-- 职位问答留言表（课程要求 6 类页面中的问答页）
CREATE TABLE messages (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    job_id      INT NOT NULL COMMENT '提问针对的职位id',
    user_id     INT NOT NULL COMMENT '提问者(用户id)',
    user_name   VARCHAR(50) COMMENT '提问者姓名(快照)',
    content     VARCHAR(1000) NOT NULL COMMENT '提问内容',
    reply       VARCHAR(1000) COMMENT '企业回复(NULL表示暂未回复)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '提问时间',
    FOREIGN KEY (job_id) REFERENCES jobs(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='职位问答留言表';

-- =============================================
-- 示例数据
-- =============================================

-- 企业用户（密码 123456 的 MD5：e10adc3949ba59abbe56e057f20f883e）
INSERT INTO users(id, username, password, role, real_name, phone, email, company_name, company_intro) VALUES
(1, 'xingchen_hr', 'e10adc3949ba59abbe56e057f20f883e', 'company', '王小明', '13800000001', 'hr@xingchen.com', '星辰科技有限公司', '星辰科技成立于2015年，专注企业级软件与云服务，现有员工800余人，在北京、上海、天津设有办公室。'),
(2, 'yunfan_hr',   'e10adc3949ba59abbe56e057f20f883e', 'company', '刘小红', '13800000002', 'hr@yunfan.com',   '云帆软件有限公司', '云帆软件是一家移动互联网公司，产品覆盖在线教育与效率工具方向，用户量超过2000万。'),
(3, 'lanqiao_hr',  'e10adc3949ba59abbe56e057f20f883e', 'company', '陈小军', '13800000003', 'hr@lanqiao.com',  '蓝桥网络技术有限公司', '蓝桥网络主营电子商务平台开发与运营服务，为中小商家提供一站式数字化解决方案。');

-- 求职者用户
INSERT INTO users(id, username, password, role, real_name, phone, email, school, major, skills, intro) VALUES
(4, 'zhangsan', 'e10adc3949ba59abbe56e057f20f883e', 'seeker', '张三', '13900000004', 'zhangsan@qq.com', '天津理工大学中环信息学院', '计算机科学与技术', 'Java、MySQL、HTML/CSS、JavaScript', '在校期间完成多个课程设计项目，熟悉 JSP/Servlet 开发流程，能独立完成中小型 Web 系统的开发与调试。'),
(5, 'lisi',     'e10adc3949ba59abbe56e057f20f883e', 'seeker', '李四', '13900000005', 'lisi@qq.com',     '天津大学', '软件工程', 'Java、Spring、Vue、软件测试', '做过完整的软件测试实习，熟悉功能测试与缺陷管理，做事认真细致，学习能力强。'),
(6, 'wangwu',   'e10adc3949ba59abbe56e057f20f883e', 'seeker', '王五', '13900000006', 'wangwu@qq.com',   '天津工业大学', '网络工程', 'Python、Linux、网络基础', '在校期间参加过蓝桥杯，熟悉 Linux 常用命令，能独立搭建小型局域网实验环境。'),
(7, 'zhaoliu',  'e10adc3949ba59abbe56e057f20f883e', 'seeker', '赵六', '13900000007', 'zhaoliu@qq.com',  '河北工业大学', '物联网工程', 'Java、HTML/CSS、微信小程序', '做过两个微信小程序课程项目，熟悉前后端联调，沟通能力较强。'),
(8, 'chenqi',   'e10adc3949ba59abbe56e057f20f883e', 'seeker', '陈七', '13900000008', 'chenqi@qq.com',   '天津科技大学', '信息管理与信息系统', 'Excel、SQL、数据分析', '擅长用 Excel 和 SQL 做数据整理与分析，在校期间协助老师完成过问卷数据统计。'),
(9, 'sunba',    'e10adc3949ba59abbe56e057f20f883e', 'seeker', '孙八', '13900000009', 'sunba@qq.com',    '天津师范大学', '电子商务', 'PS、短视频剪辑、新媒体运营', '运营过个人公众号，有过电商客服实习经历，熟悉主流短视频平台玩法。'),
(10, 'zhoujiu', 'e10adc3949ba59abbe56e057f20f883e', 'seeker', '周九', '13900000010', 'zhoujiu@qq.com',  '天津财经大学', '会计学', '用友、金蝶、Office', '持有初级会计职称，在校期间在代理记账公司实习过一个学期。');

-- 职位数据
INSERT INTO jobs(id, company_id, title, company_name, city, salary_min, salary_max, category, job_type, description, requirement) VALUES
(1, 1, 'Java开发工程师', '星辰科技有限公司', '北京', 10000, 15000, '技术', '全职',
 '负责公司云服务平台后端接口的开发与维护；参与需求评审和系统设计；编写技术文档，配合测试完成上线。',
 '本科及以上学历，计算机相关专业；熟悉 Java 基础与常用集合框架；熟悉 MySQL，能独立编写 SQL；了解 JSP/Servlet 或主流 Web 框架者优先。'),
(2, 1, '前端开发工程师', '星辰科技有限公司', '北京', 9000, 14000, '技术', '全职',
 '负责公司产品 Web 前端页面开发；与产品、设计、后端协作完成迭代；持续优化页面性能与用户体验。',
 '熟悉 HTML、CSS、JavaScript 基础；熟悉一种主流前端框架；有良好的代码规范意识，应届毕业生可投递。'),
(3, 1, '产品经理', '星辰科技有限公司', '上海', 12000, 18000, '产品', '全职',
 '负责企业服务产品的需求调研与规划；输出原型和需求文档；跟进开发测试，推动产品按期上线。',
 '本科及以上学历；逻辑清晰，沟通能力强；熟悉常用原型工具；有互联网产品实习经历者优先。'),
(4, 2, '软件测试工程师', '云帆软件有限公司', '深圳', 8000, 12000, '技术', '全职',
 '负责移动端与 Web 产品的功能测试；编写测试用例并执行；跟踪缺陷直至关闭，输出测试报告。',
 '熟悉软件测试流程与方法；能编写基本 SQL 语句核查数据；工作细致耐心，应届毕业生可投递。'),
(5, 2, 'UI设计师', '云帆软件有限公司', '深圳', 7000, 11000, '设计', '全职',
 '负责产品界面与运营物料的视觉设计；参与设计评审，维护设计规范。',
 '熟练使用 Figma、Photoshop 等设计工具；有完整的作品集；审美良好，注重细节。'),
(6, 2, '新媒体运营', '云帆软件有限公司', '广州', 6000, 9000, '运营', '全职',
 '负责公司公众号、短视频账号的日常运营；策划线上活动，提升用户活跃与转化。',
 '文字功底好，熟悉主流新媒体平台玩法；有运营实习或个人账号经验者优先。'),
(7, 3, 'Java开发实习生', '蓝桥网络技术有限公司', '杭州', 3000, 4000, '技术', '实习',
 '在导师指导下参与电商平台后端功能开发；完成分配的编码与自测任务；表现优秀者可转正。',
 '在校本科生，计算机相关专业；学过 Java 与数据库课程；每周至少到岗4天，可实习3个月以上。'),
(8, 3, '销售代表', '蓝桥网络技术有限公司', '天津', 7000, 13000, '销售', '全职',
 '负责公司数字化服务产品的客户开发与维护；完成月度销售目标；收集市场反馈。',
 '沟通表达能力强，抗压能力好；有销售实习或社团外联经验者优先；提供无责底薪加提成。'),
(9, 1, '数据分析师', '星辰科技有限公司', '北京', 11000, 16000, '技术', '全职',
 '负责业务数据的提取、清洗与分析；搭建日常数据报表；为运营决策提供数据支持。',
 '熟练使用 SQL，熟悉 Excel 数据透视；了解 Python 者优先；对数据敏感，逻辑严谨。'),
(10, 3, '行政专员', '蓝桥网络技术有限公司', '杭州', 5000, 7000, '行政', '全职',
 '负责日常行政事务与会议支持；办公用品采购与资产管理；协助组织员工活动。',
 '熟练使用 Office 办公软件；做事条理清晰，服务意识强；应届毕业生可投递。'),
(11, 2, '市场专员', '云帆软件有限公司', '深圳', 6500, 9500, '市场', '全职',
 '协助完成市场推广活动策划与执行；维护合作渠道；整理市场数据并输出周报。',
 '市场营销相关专业优先；执行力强，能接受偶尔出差；有活动策划经验者优先。'),
(12, 1, '财务会计', '星辰科技有限公司', '天津', 6000, 9000, '财务', '全职',
 '负责日常账务处理与凭证录入；协助完成月度结账与报表编制；配合审计工作。',
 '财务、会计相关专业；熟悉用友或金蝶财务软件；持有初级会计职称者优先。');

-- 投递记录示例
INSERT INTO applications(job_id, seeker_id, job_title, company_name, seeker_name, phone, email, resume, status) VALUES
(1, 4, 'Java开发工程师', '星辰科技有限公司', '张三', '13900000004', 'zhangsan@qq.com',
 '学校：天津理工大学中环信息学院\n专业：计算机科学与技术\n技能：Java、MySQL、HTML/CSS、JavaScript\n自我介绍：在校期间完成多个课程设计项目，熟悉 JSP/Servlet 开发流程，能独立完成中小型 Web 系统的开发与调试。', '已查看'),
(4, 4, '软件测试工程师', '云帆软件有限公司', '张三', '13900000004', 'zhangsan@qq.com',
 '学校：天津理工大学中环信息学院\n专业：计算机科学与技术\n技能：Java、MySQL、HTML/CSS、JavaScript\n自我介绍：在校期间完成多个课程设计项目，熟悉 JSP/Servlet 开发流程，能独立完成中小型 Web 系统的开发与调试。', '待处理'),
(1, 5, 'Java开发工程师', '星辰科技有限公司', '李四', '13900000005', 'lisi@qq.com',
 '学校：天津大学\n专业：软件工程\n技能：Java、Spring、Vue、软件测试\n自我介绍：做过完整的软件测试实习，熟悉功能测试与缺陷管理，做事认真细致，学习能力强。', '邀面试'),
(2, 4, '前端开发工程师', '星辰科技有限公司', '张三', '13900000004', 'zhangsan@qq.com',
 '学校：天津理工大学中环信息学院\n专业：计算机科学与技术\n技能：Java、MySQL、HTML/CSS、JavaScript\n自我介绍：在校期间完成多个课程设计项目，熟悉 JSP/Servlet 开发流程，能独立完成中小型 Web 系统的开发与调试。', '待处理'),
(3, 4, '产品经理', '星辰科技有限公司', '张三', '13900000004', 'zhangsan@qq.com',
 '学校：天津理工大学中环信息学院\n专业：计算机科学与技术\n技能：Java、MySQL、HTML/CSS、JavaScript\n自我介绍：在校期间完成多个课程设计项目，熟悉 JSP/Servlet 开发流程，能独立完成中小型 Web 系统的开发与调试。', '已查看'),
(5, 5, 'UI设计师', '云帆软件有限公司', '李四', '13900000005', 'lisi@qq.com',
 '学校：天津大学\n专业：软件工程\n技能：Java、Spring、Vue、软件测试\n自我介绍：做过完整的软件测试实习，熟悉功能测试与缺陷管理，做事认真细致，学习能力强。', '待处理'),
(6, 5, '新媒体运营', '云帆软件有限公司', '李四', '13900000005', 'lisi@qq.com',
 '学校：天津大学\n专业：软件工程\n技能：Java、Spring、Vue、软件测试\n自我介绍：做过完整的软件测试实习，熟悉功能测试与缺陷管理，做事认真细致，学习能力强。', '待处理'),
(2, 5, '前端开发工程师', '星辰科技有限公司', '李四', '13900000005', 'lisi@qq.com',
 '学校：天津大学\n专业：软件工程\n技能：Java、Spring、Vue、软件测试\n自我介绍：做过完整的软件测试实习，熟悉功能测试与缺陷管理，做事认真细致，学习能力强。', '已拒绝'),
(7, 4, 'Java开发实习生', '蓝桥网络技术有限公司', '张三', '13900000004', 'zhangsan@qq.com',
 '学校：天津理工大学中环信息学院\n专业：计算机科学与技术\n技能：Java、MySQL、HTML/CSS、JavaScript\n自我介绍：在校期间完成多个课程设计项目，熟悉 JSP/Servlet 开发流程，能独立完成中小型 Web 系统的开发与调试。', '邀面试'),
(9, 5, '数据分析师', '星辰科技有限公司', '李四', '13900000005', 'lisi@qq.com',
 '学校：天津大学\n专业：软件工程\n技能：Java、Spring、Vue、软件测试\n自我介绍：做过完整的软件测试实习，熟悉功能测试与缺陷管理，做事认真细致，学习能力强。', '已查看');

-- 收藏示例
INSERT INTO favorites(seeker_id, job_id) VALUES
(4, 3),
(4, 9),
(4, 1),
(4, 2),
(4, 4),
(4, 5),
(5, 1),
(5, 2),
(5, 4),
(5, 6);

-- 职位问答留言示例（reply 为 NULL 表示企业暂未回复）
INSERT INTO messages(job_id, user_id, user_name, content, reply) VALUES
(1, 4, '张三', '这个岗位接受应届生吗？需要先实习吗？', '接受应届生，入职有导师带教，不需要先实习。'),
(1, 5, '李四', 'Java开发工程师平时加班多吗？', '项目上线期偶尔加班，平时不强制加班。'),
(2, 4, '张三', '前端岗位用 Vue 还是 React？', '目前主要用 Vue 3，新人入职会安排技术分享。'),
(4, 4, '张三', '软件测试工程师需要会写自动化脚本吗？', '会手工测试即可，自动化是加分项，入职后有培训。'),
(4, 5, '李四', '测试岗有笔试吗？考什么内容？', '有一轮笔试，考测试基础和简单 SQL，不考算法。'),
(7, 6, '王五', 'Java开发实习生每周最少到岗几天？', '每周至少到岗4天，实习期3个月以上。'),
(1, 6, '王五', '薪资是 10-15K，试用期打几折？', '试用期薪资为转正后的 80%，转正后按区间定级。'),
(2, 7, '赵六', '前端岗位可以远程办公吗？', NULL),
(4, 7, '赵六', '深圳的测试岗提供住宿吗？', NULL),
(7, 5, '李四', '实习生表现优秀能转正吗？', '表现优秀且通过考核即可转正，去年转正率约七成。'),
(1, 8, '陈七', '投递后一般多久会有反馈？', 'HR 会在 3 个工作日内筛选简历并电话联系。'),
(4, 8, '陈七', '云帆软件的测试团队大概多少人？', NULL);
