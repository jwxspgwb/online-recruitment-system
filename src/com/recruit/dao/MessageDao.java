package com.recruit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.recruit.model.Message;
import com.recruit.util.DBUtil;

/**
 * 职位问答留言数据访问类：按职位查留言、新增提问、企业回复。
 * 列表查询联查 jobs 表，顺带带出职位名称、公司名称和发布企业 id，
 * 问答页据此判断当前企业账号能不能回复该条留言。
 */
public class MessageDao {

    private Message wrap(ResultSet rs) throws SQLException {
        Message m = new Message();
        m.setId(rs.getInt("id"));
        m.setJobId(rs.getInt("job_id"));
        m.setUserId(rs.getInt("user_id"));
        m.setUserName(rs.getString("user_name"));
        m.setContent(rs.getString("content"));
        m.setReply(rs.getString("reply"));
        m.setCreateTime(rs.getTimestamp("create_time"));
        m.setJobTitle(rs.getString("job_title"));
        m.setCompanyName(rs.getString("company_name"));
        m.setCompanyId(rs.getInt("company_id"));
        return m;
    }

    /** 全部留言，按提问时间倒序 */
    public List<Message> findAll() {
        String sql = "select m.*, j.title as job_title, j.company_name, j.company_id "
                + "from messages m join jobs j on m.job_id=j.id "
                + "order by m.create_time desc, m.id desc";
        List<Message> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(wrap(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    /** 某个职位的留言，按提问时间倒序 */
    public List<Message> findByJob(int jobId) {
        String sql = "select m.*, j.title as job_title, j.company_name, j.company_id "
                + "from messages m join jobs j on m.job_id=j.id "
                + "where m.job_id=? order by m.create_time desc, m.id desc";
        List<Message> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, jobId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(wrap(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    /** 新增一条提问 */
    public boolean addMessage(Message m) {
        String sql = "insert into messages(job_id,user_id,user_name,content) values(?,?,?,?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, m.getJobId());
            ps.setInt(2, m.getUserId());
            ps.setString(3, m.getUserName());
            ps.setString(4, m.getContent());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    /** 企业回复某条留言（只能回复自己发布的职位的留言，归属校验在 Servlet 里做） */
    public boolean updateReply(int id, String reply) {
        String sql = "update messages set reply=? where id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, reply);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    /** 按 id 查一条留言（回复前校验职位归属用） */
    public Message findById(int id) {
        String sql = "select m.*, j.title as job_title, j.company_name, j.company_id "
                + "from messages m join jobs j on m.job_id=j.id where m.id=?";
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
}
