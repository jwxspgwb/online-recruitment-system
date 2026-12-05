package com.recruit.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.recruit.dao.JobDao;
import com.recruit.model.Job;
import com.recruit.model.User;

/**
 * 企业职位管理：列出本企业发布的全部职位（含投递人数）。
 */
public class MyJobsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user == null || !"company".equals(user.getRole())) {
            response.sendRedirect("login");
            return;
        }
        List<Job> myJobs = new JobDao().findByCompany(user.getId());
        request.setAttribute("myJobs", myJobs);
        request.getRequestDispatcher("my_jobs.jsp").forward(request, response);
    }
}
