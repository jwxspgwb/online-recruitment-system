package com.recruit.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.FavoriteDao;
import com.recruit.model.User;

/**
 * 收藏/取消收藏（求职者）：在职位详情页切换收藏状态。
 */
public class FavoriteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null || !"seeker".equals(user.getRole())) {
            response.sendRedirect("login");
            return;
        }
        try {
            int jobId = Integer.parseInt(request.getParameter("jobId"));
            new FavoriteDao().toggle(user.getId(), jobId);
            response.sendRedirect("jobDetail?id=" + jobId);
        } catch (Exception e) {
            response.sendRedirect("jobs");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("jobs");
    }
}
