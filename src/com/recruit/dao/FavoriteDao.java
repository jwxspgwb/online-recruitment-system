package com.recruit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.recruit.model.Job;
import com.recruit.util.DBUtil;

/**
 * 收藏数据访问类：收藏/取消收藏（切换）、收藏列表。
 */
public class FavoriteDao {

    /** 是否已收藏 */
    public boolean isFavorite(int seekerId, int jobId) {
        String sql = "select count(*) from favorites where seeker_id=? and job_id=?";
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

    /** 切换收藏状态：已收藏则取消，未收藏则添加。返回切换后是否为已收藏 */
    public boolean toggle(int seekerId, int jobId) {
        if (isFavorite(seekerId, jobId)) {
            String sql = "delete from favorites where seeker_id=? and job_id=?";
            Connection conn = null;
            PreparedStatement ps = null;
            try {
                conn = DBUtil.getConnection();
                ps = conn.prepareStatement(sql);
                ps.setInt(1, seekerId);
                ps.setInt(2, jobId);
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                DBUtil.close(conn, ps);
            }
            return false;
        }
        String sql = "insert into favorites(seeker_id,job_id) values(?,?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, seekerId);
            ps.setInt(2, jobId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    /** 求职者的收藏职位列表 */
    public List<Job> findJobsBySeeker(int seekerId) {
        String sql = "select j.* from favorites f join jobs j on f.job_id=j.id "
                + "where f.seeker_id=? order by f.create_time desc";
        List<Job> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, seekerId);
            rs = ps.executeQuery();
            while (rs.next()) {
                Job j = new Job();
                j.setId(rs.getInt("id"));
                j.setCompanyId(rs.getInt("company_id"));
                j.setTitle(rs.getString("title"));
                j.setCompanyName(rs.getString("company_name"));
                j.setCity(rs.getString("city"));
                j.setSalaryMin(rs.getInt("salary_min"));
                j.setSalaryMax(rs.getInt("salary_max"));
                j.setCategory(rs.getString("category"));
                j.setJobType(rs.getString("job_type"));
                j.setDescription(rs.getString("description"));
                j.setRequirement(rs.getString("requirement"));
                j.setStatus(rs.getInt("status"));
                j.setCreateTime(rs.getTimestamp("create_time"));
                list.add(j);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }
}
