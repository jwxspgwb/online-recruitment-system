package com.recruit.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.ApplicationDao;
import com.recruit.model.User;

/**
 * 处理投递（企业用户）：把投递状态改为已查看、邀面试或已拒绝。
 */
public class HandleApplicationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null || !"company".equals(user.getRole())) {
            response.sendRedirect("login");
            return;
        }
        String status = request.getParameter("status");
        if (!"已查看".equals(status) && !"邀面试".equals(status) && !"已拒绝".equals(status)) {
            response.sendRedirect("received");
            return;
        }
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            new ApplicationDao().updateStatus(id, user.getId(), status);
        } catch (Exception e) {
            // 参数异常时直接返回列表页
        }
        response.sendRedirect("received");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("received");
    }
}
