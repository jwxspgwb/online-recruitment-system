package com.recruit.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.UserDao;
import com.recruit.model.User;

/**
 * 个人中心：查看并修改个人资料。
 * 求职者维护简历信息（学校、专业、技能、自我介绍），
 * 企业用户维护公司名称与公司介绍。
 */
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null) {
            response.sendRedirect("login");
            return;
        }
        User fresh = new UserDao().findById(user.getId());
        if (fresh != null) {
            request.getSession().setAttribute("loginUser", fresh);
            user = fresh;
        }
        request.setAttribute("user", user);
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null) {
            response.sendRedirect("login");
            return;
        }
        User fresh = new UserDao().findById(user.getId());
        if (fresh == null) {
            response.sendRedirect("login");
            return;
        }
        fresh.setRealName(request.getParameter("realName"));
        fresh.setPhone(request.getParameter("phone"));
        fresh.setEmail(request.getParameter("email"));
        if ("company".equals(fresh.getRole())) {
            fresh.setCompanyName(request.getParameter("companyName"));
            fresh.setCompanyIntro(request.getParameter("companyIntro"));
        } else {
            fresh.setSchool(request.getParameter("school"));
            fresh.setMajor(request.getParameter("major"));
            fresh.setSkills(request.getParameter("skills"));
            fresh.setIntro(request.getParameter("intro"));
        }
        UserDao dao = new UserDao();
        dao.updateProfile(fresh);
        // 职位表里存了公司名称快照，改名后同步更新本企业职位的公司名
        if ("company".equals(fresh.getRole())) {
            syncCompanyName(fresh);
        }
        request.getSession().setAttribute("loginUser", dao.findById(user.getId()));
        request.setAttribute("user", dao.findById(user.getId()));
        request.setAttribute("msg", "保存成功");
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    /** 企业改名后，把其已发布职位上的公司名称一并更新 */
    private void syncCompanyName(User company) {
        java.sql.Connection conn = null;
        java.sql.PreparedStatement ps = null;
        try {
            conn = com.recruit.util.DBUtil.getConnection();
            ps = conn.prepareStatement("update jobs set company_name=? where company_id=?");
            ps.setString(1, company.getCompanyName());
            ps.setInt(2, company.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            com.recruit.util.DBUtil.close(conn, ps);
        }
    }
}
