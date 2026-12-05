package com.recruit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.recruit.model.User;
import com.recruit.util.DBUtil;

/**
 * 用户数据访问类：注册、登录校验、按 id 查询、更新个人资料。
 */
public class UserDao {

    /** 把结果集当前行封装成 User 对象 */
    private User wrap(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password"));
        u.setRole(rs.getString("role"));
        u.setRealName(rs.getString("real_name"));
        u.setPhone(rs.getString("phone"));
        u.setEmail(rs.getString("email"));
        u.setCompanyName(rs.getString("company_name"));
        u.setCompanyIntro(rs.getString("company_intro"));
        u.setSchool(rs.getString("school"));
        u.setMajor(rs.getString("major"));
        u.setSkills(rs.getString("skills"));
        u.setIntro(rs.getString("intro"));
        u.setCreateTime(rs.getTimestamp("create_time"));
        return u;
    }

    /** 注册新用户，成功返回 true */
    public boolean addUser(User u) {
        String sql = "insert into users(username,password,role,real_name,phone,email,company_name,company_intro)"
                + " values(?,?,?,?,?,?,?,?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getRole());
            ps.setString(4, u.getRealName());
            ps.setString(5, u.getPhone());
            ps.setString(6, u.getEmail());
            ps.setString(7, u.getCompanyName());
            ps.setString(8, u.getCompanyIntro());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    /** 按用户名查询（注册时查重、登录时校验都用它） */
    public User findByUsername(String username) {
        String sql = "select * from users where username=?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            if (rs.next()) {
                return wrap(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return null;
    }

    /** 按 id 查询用户 */
    public User findById(int id) {
        String sql = "select * from users where id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return wrap(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return null;
    }

    /** 更新个人资料（基本信息、企业信息或简历信息） */
    public boolean updateProfile(User u) {
        String sql = "update users set real_name=?,phone=?,email=?,company_name=?,company_intro=?,"
                + "school=?,major=?,skills=?,intro=? where id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getRealName());
            ps.setString(2, u.getPhone());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getCompanyName());
            ps.setString(5, u.getCompanyIntro());
            ps.setString(6, u.getSchool());
            ps.setString(7, u.getMajor());
            ps.setString(8, u.getSkills());
            ps.setString(9, u.getIntro());
            ps.setInt(10, u.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps);
        }
    }
}
