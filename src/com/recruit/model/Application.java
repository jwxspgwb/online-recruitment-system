package com.recruit.model;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 投递记录实体类，对应数据库中的 applications 表。
 * 投递时把职位名称、公司名称和求职者联系方式做快照保存，
 * 方便双方在个人中心直接查看，不必每次多表联查。
 * status 取值：待处理、已查看、邀面试、已拒绝。
 */
public class Application implements Serializable {

    private int id;
    private int jobId;
    private int seekerId;
    private String jobTitle;
    private String companyName;
    private String seekerName;
    private String phone;
    private String email;
    private String resume;
    private String status;
    private Timestamp applyTime;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public int getSeekerId() {
        return seekerId;
    }

    public void setSeekerId(int seekerId) {
        this.seekerId = seekerId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getSeekerName() {
        return seekerName;
    }

    public void setSeekerName(String seekerName) {
        this.seekerName = seekerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getResume() {
        return resume;
    }

    public void setResume(String resume) {
        this.resume = resume;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getApplyTime() {
        return applyTime;
    }

    public void setApplyTime(Timestamp applyTime) {
        this.applyTime = applyTime;
    }
}
