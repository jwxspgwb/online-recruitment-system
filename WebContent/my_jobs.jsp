<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.recruit.model.Job" %>
<%
    List<Job> myJobs = (List<Job>) request.getAttribute("myJobs");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>职位管理 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="container">
    <div class="section-title">职位管理
        <small>共 <%= myJobs == null ? 0 : myJobs.size() %> 个职位</small>
        <a class="btn btn-small" style="margin-left:auto;" href="<%=ctx%>/publishJob">+ 发布新职位</a>
    </div>
    <% if (myJobs == null || myJobs.isEmpty()) { %>
    <div class="empty">你还没有发布过职位，点击右上角「发布新职位」开始招聘。</div>
    <% } else { %>
    <div class="table-card">
        <table>
            <tr>
                <th>职位名称</th><th>城市</th><th>类别</th><th>薪资</th>
                <th>状态</th><th>投递数</th><th>发布时间</th><th>操作</th>
            </tr>
            <% for (Job job : myJobs) { %>
            <tr>
                <td><a href="<%=ctx%>/jobDetail?id=<%=job.getId()%>"><strong><%= job.getTitle() %></strong></a></td>
                <td><%= job.getCity() %></td>
                <td><%= job.getCategory() %></td>
                <td><span class="salary" style="font-size:14px;"><%= job.getSalaryText() %></span></td>
                <td><span class="status <%= job.getStatus() == 1 ? "on" : "off" %>"><%= job.getStatus() == 1 ? "招聘中" : "已下线" %></span></td>
                <td><%= job.getApplyCount() %></td>
                <td><%= job.getCreateTime() == null ? "" : job.getCreateTime().toString().substring(0, 10) %></td>
                <td>
                    <a href="<%=ctx%>/editJob?id=<%=job.getId()%>">修改</a> ·
                    <a href="<%=ctx%>/received?jobId=<%=job.getId()%>">投递名单</a> ·
                    <form class="inline-form" action="<%=ctx%>/deleteJob" method="post"
                          onsubmit="return confirm('确定要删除职位《<%= job.getTitle() %>》吗？相关的投递记录也会一并删除。');">
                        <input type="hidden" name="id" value="<%= job.getId() %>">
                        <button class="link-btn danger" type="submit">删除</button>
                    </form>
                </td>
            </tr>
            <% } %>
        </table>
    </div>
    <% } %>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
