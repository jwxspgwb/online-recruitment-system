package com.recruit.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.JobDao;
import com.recruit.model.User;

/**
 * 删除职位（企业用户）：只能删除自己发布的职位，
 * 删除时一并清理该职位的投递与收藏记录。
 */
public class DeleteJobServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null || !"company".equals(user.getRole())) {
            response.sendRedirect("login");
            return;
        }
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            new JobDao().deleteJob(id, user.getId());
        } catch (Exception e) {
            // 参数异常时直接返回列表页
        }
        response.sendRedirect("myJobs");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("myJobs");
    }
}
