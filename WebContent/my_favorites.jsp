<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.recruit.model.Job" %>
<%
    List<Job> jobs = (List<Job>) request.getAttribute("jobs");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>我的收藏 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="container">
    <div class="section-title">我的收藏 <small>共 <%= jobs == null ? 0 : jobs.size() %> 个职位</small></div>
    <% if (jobs == null || jobs.isEmpty()) { %>
    <div class="empty">你还没有收藏过职位，在职位详情页点击「收藏职位」即可收藏。</div>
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
                <span class="tag"><%= job.getStatus() == 1 ? "招聘中" : "已下线" %></span>
            </div>
            <div class="job-company">
                <span><%= job.getCompanyName() %></span>
            </div>
        </a>
        <% } %>
    </div>
    <% } %>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
