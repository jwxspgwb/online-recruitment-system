package com.recruit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.recruit.model.Job;
import com.recruit.util.DBUtil;

/**
 * 职位数据访问类：职位的增删改查、条件搜索和首页热门职位。
 */
public class JobDao {

    private Job wrap(ResultSet rs) throws SQLException {
        Job j = new Job();
        j.setId(rs.getInt("id"));
        j.setCompanyId(rs.getInt("company_id"));
        j.setTitle(rs.getString("title"));
        j.setCompanyName(rs.getString("company_name"));
        j.setCity(rs.getString("city"));
        j.setSalaryMin(rs.getInt("salary_min"));
        j.setSalaryMax(rs.getInt("salary_max"));
        j.setCategory(rs.getString("category"));
        j.setJobType(rs.getString("job_type"));
        j.setDescription(rs.getString("description"));
        j.setRequirement(rs.getString("requirement"));
        j.setStatus(rs.getInt("status"));
        j.setCreateTime(rs.getTimestamp("create_time"));
        return j;
    }

    /** 发布新职位 */
    public boolean addJob(Job j) {
        String sql = "insert into jobs(company_id,title,company_name,city,salary_min,salary_max,"
                + "category,job_type,description,requirement,status) values(?,?,?,?,?,?,?,?,?,?,1)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, j.getCompanyId());
            ps.setString(2, j.getTitle());
            ps.setString(3, j.getCompanyName());
            ps.setString(4, j.getCity());
            ps.setInt(5, j.getSalaryMin());
            ps.setInt(6, j.getSalaryMax());
            ps.setString(7, j.getCategory());
            ps.setString(8, j.getJobType());
            ps.setString(9, j.getDescription());
            ps.setString(10, j.getRequirement());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    /** 修改职位信息 */
    public boolean updateJob(Job j) {
        String sql = "update jobs set title=?,city=?,salary_min=?,salary_max=?,category=?,job_type=?,"
                + "description=?,requirement=?,status=? where id=? and company_id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, j.getTitle());
            ps.setString(2, j.getCity());
            ps.setInt(3, j.getSalaryMin());
            ps.setInt(4, j.getSalaryMax());
            ps.setString(5, j.getCategory());
            ps.setString(6, j.getJobType());
            ps.setString(7, j.getDescription());
            ps.setString(8, j.getRequirement());
            ps.setInt(9, j.getStatus());
            ps.setInt(10, j.getId());
            ps.setInt(11, j.getCompanyId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    /** 删除职位（同时删掉该职位的投递记录和收藏记录，保证数据完整性） */
    public boolean deleteJob(int jobId, int companyId) {
        Connection conn = null;
        try {
            conn = DBUtil.getConnection();
            conn.setAutoCommit(false);
            try (PreparedStatement ps1 = conn.prepareStatement("delete from applications where job_id=?");
                 PreparedStatement ps2 = conn.prepareStatement("delete from favorites where job_id=?");
                 PreparedStatement ps3 = conn.prepareStatement("delete from jobs where id=? and company_id=?")) {
                ps1.setInt(1, jobId);
                ps1.executeUpdate();
                ps2.setInt(1, jobId);
                ps2.executeUpdate();
                ps3.setInt(1, jobId);
                ps3.setInt(2, companyId);
                int rows = ps3.executeUpdate();
                conn.commit();
                return rows > 0;
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, null);
        }
    }

    /** 按 id 查询单个职位 */
    public Job findById(int id) {
        String sql = "select * from jobs where id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return wrap(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return null;
    }

    /**
     * 条件查询职位（信息查询功能）：
     * keyword 匹配职位名称或公司名称，city、category 精确匹配，
     * 参数为空时不加该条件。只查招聘中的职位。
     */
    public List<Job> search(String keyword, String city, String category) {
        StringBuilder sql = new StringBuilder("select * from jobs where status=1");
        List<Object> params = new ArrayList<>();
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" and (title like ? or company_name like ?)");
            params.add("%" + keyword.trim() + "%");
            params.add("%" + keyword.trim() + "%");
        }
        if (city != null && !city.isEmpty()) {
            sql.append(" and city=?");
            params.add(city);
        }
        if (category != null && !category.isEmpty()) {
            sql.append(" and category=?");
            params.add(category);
        }
        sql.append(" order by create_time desc");
        List<Job> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(wrap(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    /** 首页热门职位：按投递人数从高到低取前 n 条 */
    public List<Job> findHot(int n) {
        String sql = "select j.*, count(a.id) as apply_count from jobs j "
                + "left join applications a on a.job_id=j.id where j.status=1 "
                + "group by j.id order by apply_count desc, j.create_time desc limit ?";
        List<Job> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, n);
            rs = ps.executeQuery();
            while (rs.next()) {
                Job j = wrap(rs);
                j.setApplyCount(rs.getInt("apply_count"));
                list.add(j);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    /** 某企业发布的全部职位（含已下线，并统计每条投递数） */
    public List<Job> findByCompany(int companyId) {
        String sql = "select j.*, count(a.id) as apply_count from jobs j "
                + "left join applications a on a.job_id=j.id where j.company_id=? "
                + "group by j.id order by j.create_time desc";
        List<Job> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, companyId);
            rs = ps.executeQuery();
            while (rs.next()) {
                Job j = wrap(rs);
                j.setApplyCount(rs.getInt("apply_count"));
                list.add(j);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    /** 统计招聘中的职位总数（首页展示用） */
    public int countActive() {
        String sql = "select count(*) from jobs where status=1";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return 0;
    }
}
