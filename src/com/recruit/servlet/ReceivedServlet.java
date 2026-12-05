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
 * 收到的投递（企业用户）：查看投给本企业全部职位的投递记录，
 * 也可按单个职位筛选（参数 jobId）。
 */
public class ReceivedServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null || !"company".equals(user.getRole())) {
            response.sendRedirect("login");
            return;
        }
        ApplicationDao dao = new ApplicationDao();
        List<Application> list;
        String jobIdStr = request.getParameter("jobId");
        if (jobIdStr != null && !jobIdStr.isEmpty()) {
            try {
                list = dao.findByJob(Integer.parseInt(jobIdStr));
            } catch (Exception e) {
                list = dao.findByCompany(user.getId());
            }
        } else {
            list = dao.findByCompany(user.getId());
        }
        request.setAttribute("applications", list);
        request.getRequestDispatcher("received_applications.jsp").forward(request, response);
    }
}
