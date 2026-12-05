package com.recruit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.recruit.model.Application;
import com.recruit.util.DBUtil;

/**
 * 投递记录数据访问类：投递、查重、双方列表查询、处理状态更新。
 */
public class ApplicationDao {

    private Application wrap(ResultSet rs) throws SQLException {
        Application a = new Application();
        a.setId(rs.getInt("id"));
        a.setJobId(rs.getInt("job_id"));
        a.setSeekerId(rs.getInt("seeker_id"));
        a.setJobTitle(rs.getString("job_title"));
        a.setCompanyName(rs.getString("company_name"));
        a.setSeekerName(rs.getString("seeker_name"));
        a.setPhone(rs.getString("phone"));
        a.setEmail(rs.getString("email"));
        a.setResume(rs.getString("resume"));
        a.setStatus(rs.getString("status"));
        a.setApplyTime(rs.getTimestamp("apply_time"));
        return a;
    }

    /** 新增一条投递记录，初始状态为“待处理” */
    public boolean addApplication(Application a) {
        String sql = "insert into applications(job_id,seeker_id,job_title,company_name,seeker_name,phone,email,resume,status)"
                + " values(?,?,?,?,?,?,?,?, '待处理')";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, a.getJobId());
            ps.setInt(2, a.getSeekerId());
            ps.setString(3, a.getJobTitle());
            ps.setString(4, a.getCompanyName());
            ps.setString(5, a.getSeekerName());
            ps.setString(6, a.getPhone());
            ps.setString(7, a.getEmail());
            ps.setString(8, a.getResume());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    /** 判断某个求职者是否已经投递过某个职位，防止重复投递 */
    public boolean hasApplied(int seekerId, int jobId) {
        String sql = "select count(*) from applications where seeker_id=? and job_id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, seekerId);
            ps.setInt(2, jobId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return false;
    }

    /** 求职者查看自己的全部投递记录 */
    public List<Application> findBySeeker(int seekerId) {
        String sql = "select * from applications where seeker_id=? order by apply_time desc";
        List<Application> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, seekerId);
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

    /** 企业查看某个职位收到的全部投递 */
    public List<Application> findByJob(int jobId) {
        String sql = "select * from applications where job_id=? order by apply_time desc";
        List<Application> list = new ArrayList<>();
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

    /** 企业查看自己所有职位收到的全部投递 */
    public List<Application> findByCompany(int companyId) {
        String sql = "select a.* from applications a join jobs j on a.job_id=j.id "
                + "where j.company_id=? order by a.apply_time desc";
        List<Application> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, companyId);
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

    /** 企业处理投递：更新状态（已查看/邀面试/已拒绝），且只能处理投给自己职位的记录 */
    public boolean updateStatus(int applicationId, int companyId, String status) {
        String sql = "update applications a join jobs j on a.job_id=j.id set a.status=? "
                + "where a.id=? and j.company_id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, applicationId);
            ps.setInt(3, companyId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps);
        }
    }
}
