package com.recruit.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.FavoriteDao;
import com.recruit.model.Job;
import com.recruit.model.User;

/**
 * 我的收藏（求职者）：列出收藏过的职位。
 */
public class MyFavoritesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null || !"seeker".equals(user.getRole())) {
            response.sendRedirect("login");
            return;
        }
        List<Job> jobs = new FavoriteDao().findJobsBySeeker(user.getId());
        request.setAttribute("jobs", jobs);
        request.getRequestDispatcher("my_favorites.jsp").forward(request, response);
    }
}
