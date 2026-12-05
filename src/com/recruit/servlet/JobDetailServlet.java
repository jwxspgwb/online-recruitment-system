package com.recruit.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.recruit.dao.ApplicationDao;
import com.recruit.dao.FavoriteDao;
import com.recruit.dao.JobDao;
import com.recruit.model.Job;
import com.recruit.model.User;

/**
 * 职位详情：展示职位完整信息；
 * 求职者登录时同时查询其是否已投递、是否已收藏。
 */
public class JobDetailServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        int id = 0;
        try {
            id = Integer.parseInt(idStr);
        } catch (Exception e) {
            response.sendRedirect("jobs");
            return;
        }
        Job job = new JobDao().findById(id);
        if (job == null) {
            response.sendRedirect("jobs");
            return;
        }
        request.setAttribute("job", job);

        HttpSession session = request.getSession();
        User loginUser = (User) session.getAttribute("loginUser");
        boolean hasApplied = false;
        boolean isFavorite = false;
        if (loginUser != null && "seeker".equals(loginUser.getRole())) {
            hasApplied = new ApplicationDao().hasApplied(loginUser.getId(), id);
            isFavorite = new FavoriteDao().isFavorite(loginUser.getId(), id);
        }
        request.setAttribute("hasApplied", hasApplied);
        request.setAttribute("isFavorite", isFavorite);
        request.getRequestDispatcher("job_detail.jsp").forward(request, response);
    }
}
