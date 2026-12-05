<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.recruit.model.Job" %>
<%
    List<Job> hotJobs = (List<Job>) request.getAttribute("hotJobs");
    Integer jobCount = (Integer) request.getAttribute("jobCount");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>在线招聘求职系统 - 首页</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="hero">
    <div class="hero-inner">
        <h1>找到一份好工作，从这里开始</h1>
        <p>平台现有 <%= jobCount == null ? 0 : jobCount %> 个在招职位，企业直招，投递进度随时可查</p>
        <form class="search-box" action="<%=ctx%>/jobs" method="get">
            <input type="text" name="keyword" placeholder="搜索职位或公司，如：Java、产品经理">
            <button type="submit">搜索</button>
        </form>
        <div class="hero-tags">
            热门搜索：
            <a href="<%=ctx%>/jobs?keyword=Java">Java开发</a>
            <a href="<%=ctx%>/jobs?keyword=前端">前端开发</a>
            <a href="<%=ctx%>/jobs?keyword=产品经理">产品经理</a>
            <a href="<%=ctx%>/jobs?category=运营">运营</a>
            <a href="<%=ctx%>/jobs?city=北京">北京</a>
            <a href="<%=ctx%>/jobs?city=深圳">深圳</a>
        </div>
    </div>
</div>

<div class="container">
    <div class="section-title">热门职位 <small>按投递热度排序</small></div>
    <% if (hotJobs == null || hotJobs.isEmpty()) { %>
    <div class="empty">暂时还没有职位，企业发布职位后会显示在这里。</div>
    <% } else { %>
    <div class="job-grid">
        <% for (Job job : hotJobs) { %>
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
                <span class="count"><%= job.getApplyCount() %> 人投递</span>
            </div>
        </a>
        <% } %>
    </div>
    <% } %>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
