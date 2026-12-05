package com.recruit.model;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 职位实体类，对应数据库中的 jobs 表。
 * status：1 表示招聘中，0 表示已下线。
 */
public class Job implements Serializable {

    private int id;
    private int companyId;
    private String title;
    private String companyName;
    private String city;
    private int salaryMin;
    private int salaryMax;
    private String category;
    private String jobType;
    private String description;
    private String requirement;
    private int status;
    private Timestamp createTime;
    /** 投递人数（列表统计用，不对应表字段） */
    private int applyCount;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getSalaryMin() {
        return salaryMin;
    }

    public void setSalaryMin(int salaryMin) {
        this.salaryMin = salaryMin;
    }

    public int getSalaryMax() {
        return salaryMax;
    }

    public void setSalaryMax(int salaryMax) {
        this.salaryMax = salaryMax;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRequirement() {
        return requirement;
    }

    public void setRequirement(String requirement) {
        this.requirement = requirement;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    /** 薪资展示文本，如 8000~12000 显示为 8K-12K */
    public String getSalaryText() {
        if (salaryMin >= 1000 && salaryMax >= 1000) {
            return (salaryMin / 1000) + "K-" + (salaryMax / 1000) + "K";
        }
        return salaryMin + "-" + salaryMax + "元/月";
    }

    public int getApplyCount() {
        return applyCount;
    }

    public void setApplyCount(int applyCount) {
        this.applyCount = applyCount;
    }
}
