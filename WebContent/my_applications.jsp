<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.recruit.model.Application" %>
<%
    List<Application> list = (List<Application>) request.getAttribute("applications");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>我的投递 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="container">
    <div class="section-title">我的投递 <small>共 <%= list == null ? 0 : list.size() %> 条</small></div>
    <% if (list == null || list.isEmpty()) { %>
    <div class="empty">你还没有投递过职位，去<a href="<%=ctx%>/jobs" style="color:#00a89f;">职位列表</a>看看机会吧。</div>
    <% } else { %>
    <div class="table-card">
        <table>
            <tr>
                <th>职位名称</th><th>公司</th><th>投递时间</th><th>当前状态</th><th>操作</th>
            </tr>
            <% for (Application a : list) { %>
            <%
                String cls = "";
                if ("邀面试".equals(a.getStatus())) cls = "interview";
                else if ("已拒绝".equals(a.getStatus())) cls = "reject";
                else if ("已查看".equals(a.getStatus())) cls = "on";
            %>
            <tr>
                <td><strong><%= a.getJobTitle() %></strong></td>
                <td><%= a.getCompanyName() %></td>
                <td><%= a.getApplyTime() == null ? "" : a.getApplyTime().toString().substring(0, 16) %></td>
                <td><span class="status <%= cls %>"><%= a.getStatus() %></span></td>
                <td><a href="<%=ctx%>/jobDetail?id=<%=a.getJobId()%>">查看职位</a></td>
            </tr>
            <% } %>
        </table>
    </div>
    <% } %>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
