<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.recruit.model.Job" %>
<%
    List<Job> jobs = (List<Job>) request.getAttribute("jobs");
    String keyword = (String) request.getAttribute("keyword");
    String city = (String) request.getAttribute("city");
    String category = (String) request.getAttribute("category");
    String ctx = request.getContextPath();
    String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "天津", "成都", "武汉"};
    String[] categories = {"技术", "产品", "设计", "运营", "市场", "销售", "行政", "财务"};
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>找工作 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="container">
    <form class="filter-bar" action="<%=ctx%>/jobs" method="get">
        <input type="text" name="keyword" value="<%= keyword == null ? "" : keyword %>" placeholder="职位名称 / 公司名称">
        <select name="city">
            <option value="">全部城市</option>
            <% for (String c : cities) { %>
            <option value="<%=c%>" <%= c.equals(city) ? "selected" : "" %>><%=c%></option>
            <% } %>
        </select>
        <select name="category">
            <option value="">全部类别</option>
            <% for (String c : categories) { %>
            <option value="<%=c%>" <%= c.equals(category) ? "selected" : "" %>><%=c%></option>
            <% } %>
        </select>
        <button class="btn" type="submit">查询</button>
        <a href="<%=ctx%>/jobs">重置条件</a>
    </form>

    <div class="section-title">职位列表 <small>共 <%= jobs == null ? 0 : jobs.size() %> 个在招职位</small></div>

    <% if (jobs == null || jobs.isEmpty()) { %>
    <div class="empty">没有符合条件的职位，换个关键词或城市试试。</div>
    <% } else { %>
    <div class="job-grid">
        <% for (Job job : jobs) { %>
        <a class="job-card" href="<%=ctx%>/jobDetail?id=<%=job.getId()%>">
            <div class="job-card-top">
                <span class="job-title"><%= job.getTitle() %></span>
                <span class="salary"><%= job.getSalaryText() %></span>
            </div>
            <div class="job-meta">
                <span class="tag"><%= job.getCity() %></span>
                <span class="tag"><%= job.getCategory() %></span>
                <span class="tag"><%= job.getJobType() %></span>
            </div>
            <div class="job-company">
                <span><%= job.getCompanyName() %></span>
                <span><%= job.getCreateTime() == null ? "" : job.getCreateTime().toString().substring(0, 10) %> 发布</span>
            </div>
        </a>
        <% } %>
    </div>
    <% } %>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
