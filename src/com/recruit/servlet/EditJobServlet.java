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
 * 修改职位（企业用户）：只能修改自己发布的职位，
 * 可同时调整职位状态（招聘中/已下线）。
 */
public class EditJobServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private User currentCompany(HttpServletRequest request) {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user != null && "company".equals(user.getRole())) {
            return user;
        }
        return null;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User company = currentCompany(request);
        if (company == null) {
            response.sendRedirect("login");
            return;
        }
        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (Exception e) {
            response.sendRedirect("myJobs");
            return;
        }
        Job job = new JobDao().findById(id);
        if (job == null || job.getCompanyId() != company.getId()) {
            response.sendRedirect("myJobs");
            return;
        }
        request.setAttribute("job", job);
        request.getRequestDispatcher("edit_job.jsp").forward(request, response);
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
        try {
            job.setId(Integer.parseInt(request.getParameter("id")));
            job.setSalaryMin(Integer.parseInt(request.getParameter("salaryMin")));
            job.setSalaryMax(Integer.parseInt(request.getParameter("salaryMax")));
            job.setStatus(Integer.parseInt(request.getParameter("status")));
        } catch (Exception e) {
            response.sendRedirect("myJobs");
            return;
        }
        job.setTitle(request.getParameter("title"));
        job.setCity(request.getParameter("city"));
        job.setCategory(request.getParameter("category"));
        job.setJobType(request.getParameter("jobType"));
        job.setDescription(request.getParameter("description"));
        job.setRequirement(request.getParameter("requirement"));
        new JobDao().updateJob(job);
        response.sendRedirect("myJobs");
    }
}
