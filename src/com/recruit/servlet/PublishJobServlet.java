package com.recruit.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.recruit.dao.JobDao;
import com.recruit.model.Job;
import com.recruit.model.User;

/**
 * 发布职位（企业用户）：GET 显示发布表单，POST 保存新职位。
 */
public class PublishJobServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /** 取当前登录的企业用户，未登录或身份不对返回 null */
    private User currentCompany(HttpServletRequest request) {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user != null && "company".equals(user.getRole())) {
            return user;
        }
        return null;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (currentCompany(request) == null) {
            response.sendRedirect("login");
            return;
        }
        request.getRequestDispatcher("publish_job.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User company = currentCompany(request);
        if (company == null) {
            response.sendRedirect("login");
            return;
        }
        Job job = new Job();
        job.setCompanyId(company.getId());
        job.setCompanyName(company.getCompanyName());
        job.setTitle(request.getParameter("title"));
        job.setCity(request.getParameter("city"));
        job.setCategory(request.getParameter("category"));
        job.setJobType(request.getParameter("jobType"));
        job.setDescription(request.getParameter("description"));
        job.setRequirement(request.getParameter("requirement"));
        try {
            job.setSalaryMin(Integer.parseInt(request.getParameter("salaryMin")));
            job.setSalaryMax(Integer.parseInt(request.getParameter("salaryMax")));
        } catch (Exception e) {
            request.setAttribute("msg", "薪资必须填写数字（单位：元/月）");
            request.getRequestDispatcher("publish_job.jsp").forward(request, response);
            return;
        }
        if (job.getTitle() == null || job.getTitle().trim().isEmpty()) {
            request.setAttribute("msg", "职位名称不能为空");
            request.getRequestDispatcher("publish_job.jsp").forward(request, response);
            return;
        }
        if (new JobDao().addJob(job)) {
            response.sendRedirect("myJobs");
        } else {
            request.setAttribute("msg", "发布失败，请稍后再试");
            request.getRequestDispatcher("publish_job.jsp").forward(request, response);
        }
    }
}
