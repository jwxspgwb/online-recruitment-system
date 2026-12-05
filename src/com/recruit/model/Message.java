package com.recruit.model;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 职位问答留言实体类，对应数据库中的 messages 表。
 * 求职者针对某个职位提问，企业回复后显示在同一条记录里；
 * reply 为空表示暂未回复。
 * jobTitle / companyName / companyId 仅用于问答页展示，不单独建表。
 */
public class Message implements Serializable {

    private int id;
    private int jobId;
    private int userId;
    private String userName;
    private String content;
    private String reply;
    private Timestamp createTime;
    private String jobTitle;
    private String companyName;
    private int companyId;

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

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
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

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }
}
