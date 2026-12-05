package com.recruit.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.UserDao;
import com.recruit.model.User;
import com.recruit.util.PasswordUtil;

/**
 * 注册：求职者与企业两种身份。
 * 校验用户名唯一、两次密码一致；企业注册必须填写公司名称。
 */
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String password2 = request.getParameter("password2");
        String role = request.getParameter("role");
        String realName = request.getParameter("realName");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String companyName = request.getParameter("companyName");

        username = username == null ? "" : username.trim();
        if (username.isEmpty() || password == null || password.isEmpty()) {
            request.setAttribute("msg", "用户名和密码不能为空");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }
        if (!password.equals(password2)) {
            request.setAttribute("msg", "两次输入的密码不一致");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }
        if (!"seeker".equals(role) && !"company".equals(role)) {
            role = "seeker";
        }
        if ("company".equals(role) && (companyName == null || companyName.trim().isEmpty())) {
            request.setAttribute("msg", "企业用户注册时必须填写公司名称");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }
        UserDao userDao = new UserDao();
        if (userDao.findByUsername(username) != null) {
            request.setAttribute("msg", "该用户名已被注册，请换一个");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(PasswordUtil.md5(password));
        user.setRole(role);
        user.setRealName(realName);
        user.setPhone(phone);
        user.setEmail(email);
        if ("company".equals(role)) {
            user.setCompanyName(companyName.trim());
        }
        if (userDao.addUser(user)) {
            request.setAttribute("msg", "注册成功，请登录");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            request.setAttribute("msg", "注册失败，请稍后再试");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
