package com.recruit.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.recruit.dao.UserDao;
import com.recruit.model.User;
import com.recruit.util.PasswordUtil;

/**
 * 登录：校验用户名和密码（密码与库中 MD5 摘要比对），
 * 成功后把用户对象存入 Session 并跳回首页。
 */
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        UserDao userDao = new UserDao();
        User user = userDao.findByUsername(username == null ? "" : username.trim());
        if (user != null && user.getPassword().equals(PasswordUtil.md5(password == null ? "" : password))) {
            HttpSession session = request.getSession();
            session.setAttribute("loginUser", user);
            response.sendRedirect("home");
        } else {
            request.setAttribute("msg", "用户名或密码不正确，请重新输入");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
