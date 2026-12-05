package com.recruit.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.ApplicationDao;
import com.recruit.model.Application;
import com.recruit.model.User;

/**
 * 我的投递（求职者）：查看自己投递过的职位及企业处理状态。
 */
public class MyApplicationsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null || !"seeker".equals(user.getRole())) {
            response.sendRedirect("login");
            return;
        }
        List<Application> list = new ApplicationDao().findBySeeker(user.getId());
        request.setAttribute("applications", list);
        request.getRequestDispatcher("my_applications.jsp").forward(request, response);
    }
}
