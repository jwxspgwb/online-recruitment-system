package com.recruit.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.ApplicationDao;
import com.recruit.dao.JobDao;
import com.recruit.dao.UserDao;
import com.recruit.model.Application;
import com.recruit.model.Job;
import com.recruit.model.User;

/**
 * 投递职位（求职者）：把个人资料中的简历信息随投递一并发送给企业，
 * 同一职位只能投递一次。
 */
public class ApplyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null || !"seeker".equals(user.getRole())) {
            response.sendRedirect("login");
            return;
        }
        int jobId;
        try {
            jobId = Integer.parseInt(request.getParameter("jobId"));
        } catch (Exception e) {
            response.sendRedirect("jobs");
            return;
        }
        Job job = new JobDao().findById(jobId);
        if (job == null || job.getStatus() != 1) {
            response.sendRedirect("jobs");
            return;
        }
        ApplicationDao applicationDao = new ApplicationDao();
        if (applicationDao.hasApplied(user.getId(), jobId)) {
            response.sendRedirect("jobDetail?id=" + jobId);
            return;
        }
        // 取数据库中最新的个人资料组装简历文本
        User fresh = new UserDao().findById(user.getId());
        if (fresh != null) {
            user = fresh;
        }
        StringBuilder resume = new StringBuilder();
        if (user.getSchool() != null && !user.getSchool().isEmpty()) {
            resume.append("学校：").append(user.getSchool()).append("\n");
        }
        if (user.getMajor() != null && !user.getMajor().isEmpty()) {
            resume.append("专业：").append(user.getMajor()).append("\n");
        }
        if (user.getSkills() != null && !user.getSkills().isEmpty()) {
            resume.append("技能：").append(user.getSkills()).append("\n");
        }
        if (user.getIntro() != null && !user.getIntro().isEmpty()) {
            resume.append("自我介绍：").append(user.getIntro());
        }
        if (resume.length() == 0) {
            resume.append("（该求职者尚未填写简历信息）");
        }
        Application app = new Application();
        app.setJobId(jobId);
        app.setSeekerId(user.getId());
        app.setJobTitle(job.getTitle());
        app.setCompanyName(job.getCompanyName());
        app.setSeekerName(user.getRealName() == null || user.getRealName().isEmpty()
                ? user.getUsername() : user.getRealName());
        app.setPhone(user.getPhone());
        app.setEmail(user.getEmail());
        app.setResume(resume.toString());
        applicationDao.addApplication(app);
        response.sendRedirect("myApplications");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("jobs");
    }
}
