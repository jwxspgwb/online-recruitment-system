<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.recruit.model.Job" %>
<%@ page import="com.recruit.model.User" %>
<%
    Job job = (Job) request.getAttribute("job");
    Boolean hasApplied = (Boolean) request.getAttribute("hasApplied");
    Boolean isFavorite = (Boolean) request.getAttribute("isFavorite");
    User me = (User) session.getAttribute("loginUser");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title><%= job.getTitle() %> - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="container">
    <div class="detail-card">
        <h1><%= job.getTitle() %></h1>
        <span class="salary"><%= job.getSalaryText() %></span>
        <div class="detail-meta">
            <span class="tag"><%= job.getCity() %></span>
            <span class="tag"><%= job.getCategory() %></span>
            <span class="tag"><%= job.getJobType() %></span>
            <span class="tag"><%= job.getStatus() == 1 ? "招聘中" : "已下线" %></span>
            <span style="margin-left:8px;"><%= job.getCreateTime() == null ? "" : job.getCreateTime().toString().substring(0, 10) %> 发布</span>
        </div>
        <div style="color:#555;">
            招聘企业：<strong><%= job.getCompanyName() %></strong>
        </div>

        <h3>职位描述</h3>
        <div class="text"><%= job.getDescription() == null ? "" : job.getDescription() %></div>

        <h3>任职要求</h3>
        <div class="text"><%= job.getRequirement() == null ? "" : job.getRequirement() %></div>

        <div class="detail-actions">
            <% if (me == null) { %>
            <a class="btn" href="<%=ctx%>/login">登录后投递</a>
            <span style="color:#999;">求职者登录后可以投递和收藏该职位</span>
            <% } else if ("seeker".equals(me.getRole())) { %>
                <% if (job.getStatus() != 1) { %>
                <span class="tip-ok" style="color:#999;">该职位已下线，无法投递</span>
                <% } else if (hasApplied != null && hasApplied) { %>
                <span class="tip-ok">✓ 你已投递该职位，可在「我的投递」中查看进度</span>
                <% } else { %>
                <form action="<%=ctx%>/apply" method="post" style="display:inline;">
                    <input type="hidden" name="jobId" value="<%= job.getId() %>">
                    <button class="btn" type="submit">立即投递</button>
                </form>
                <% } %>
                <form action="<%=ctx%>/favorite" method="post" style="display:inline;">
                    <input type="hidden" name="jobId" value="<%= job.getId() %>">
                    <button class="btn btn-gray" type="submit"><%= (isFavorite != null && isFavorite) ? "★ 已收藏" : "☆ 收藏职位" %></button>
                </form>
            <% } else { %>
            <span style="color:#999;">企业账号不能投递职位，可在「职位管理」中管理自己发布的职位</span>
            <% } %>
        </div>
    </div>
    <a href="<%=ctx%>/jobs">← 返回职位列表</a>
    <span style="margin-left:12px;"><a href="<%=ctx%>/qa?jobId=<%= job.getId() %>">去问答页看看大家问了什么 →</a></span>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
