<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.recruit.model.Job" %>
<%
    Job job = (Job) request.getAttribute("job");
    String ctx = request.getContextPath();
    String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "天津", "成都", "武汉"};
    String[] categories = {"技术", "产品", "设计", "运营", "市场", "销售", "行政", "财务"};
    String[] types = {"全职", "兼职", "实习"};
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>修改职位 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="form-card wide">
    <h2>修改职位</h2>
    <div class="sub"><%= job.getCompanyName() %></div>
    <form action="<%=ctx%>/editJob" method="post">
        <input type="hidden" name="id" value="<%= job.getId() %>">
        <div class="form-item">
            <label>职位名称</label>
            <input type="text" name="title" required value="<%= job.getTitle() %>">
        </div>
        <div class="form-row">
            <div class="form-item">
                <label>工作城市</label>
                <select name="city">
                    <% for (String c : cities) { %>
                    <option value="<%=c%>" <%= c.equals(job.getCity()) ? "selected" : "" %>><%=c%></option>
                    <% } %>
                </select>
            </div>
            <div class="form-item">
                <label>职位类别</label>
                <select name="category">
                    <% for (String c : categories) { %>
                    <option value="<%=c%>" <%= c.equals(job.getCategory()) ? "selected" : "" %>><%=c%></option>
                    <% } %>
                </select>
            </div>
            <div class="form-item">
                <label>工作性质</label>
                <select name="jobType">
                    <% for (String t : types) { %>
                    <option value="<%=t%>" <%= t.equals(job.getJobType()) ? "selected" : "" %>><%=t%></option>
                    <% } %>
                </select>
            </div>
        </div>
        <div class="form-row">
            <div class="form-item">
                <label>最低月薪（元）</label>
                <input type="text" name="salaryMin" required value="<%= job.getSalaryMin() %>">
            </div>
            <div class="form-item">
                <label>最高月薪（元）</label>
                <input type="text" name="salaryMax" required value="<%= job.getSalaryMax() %>">
            </div>
            <div class="form-item">
                <label>职位状态</label>
                <select name="status">
                    <option value="1" <%= job.getStatus() == 1 ? "selected" : "" %>>招聘中</option>
                    <option value="0" <%= job.getStatus() == 0 ? "selected" : "" %>>已下线</option>
                </select>
            </div>
        </div>
        <div class="form-item">
            <label>职位描述</label>
            <textarea name="description" rows="5" required><%= job.getDescription() == null ? "" : job.getDescription() %></textarea>
        </div>
        <div class="form-item">
            <label>任职要求</label>
            <textarea name="requirement" rows="5" required><%= job.getRequirement() == null ? "" : job.getRequirement() %></textarea>
        </div>
        <button class="btn" type="submit">保 存</button>
    </form>
    <div class="form-foot"><a href="<%=ctx%>/myJobs">返回职位管理</a></div>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
