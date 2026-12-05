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
<title>收到的投递 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="container">
    <div class="section-title">收到的投递 <small>共 <%= list == null ? 0 : list.size() %> 条</small></div>
    <% if (list == null || list.isEmpty()) { %>
    <div class="empty">暂时还没有求职者投递你的职位。</div>
    <% } else { %>
    <div class="table-card">
        <table>
            <tr>
                <th>求职者</th><th>投递职位</th><th>联系方式</th><th>简历信息</th><th>投递时间</th><th>状态</th><th>处理</th>
            </tr>
            <% for (Application a : list) { %>
            <%
                String cls = "";
                if ("邀面试".equals(a.getStatus())) cls = "interview";
                else if ("已拒绝".equals(a.getStatus())) cls = "reject";
                else if ("已查看".equals(a.getStatus())) cls = "on";
            %>
            <tr>
                <td><strong><%= a.getSeekerName() %></strong></td>
                <td><a href="<%=ctx%>/jobDetail?id=<%=a.getJobId()%>"><%= a.getJobTitle() %></a></td>
                <td><%= a.getPhone() == null ? "" : a.getPhone() %><br><%= a.getEmail() == null ? "" : a.getEmail() %></td>
                <td><div class="resume-text"><%= a.getResume() == null ? "" : a.getResume() %></div></td>
                <td><%= a.getApplyTime() == null ? "" : a.getApplyTime().toString().substring(0, 16) %></td>
                <td><span class="status <%= cls %>"><%= a.getStatus() %></span></td>
                <td>
                    <form class="inline-form" action="<%=ctx%>/handleApplication" method="post">
                        <input type="hidden" name="id" value="<%= a.getId() %>">
                        <input type="hidden" name="status" value="已查看">
                        <button class="link-btn" type="submit">已查看</button>
                    </form> ·
                    <form class="inline-form" action="<%=ctx%>/handleApplication" method="post">
                        <input type="hidden" name="id" value="<%= a.getId() %>">
                        <input type="hidden" name="status" value="邀面试">
                        <button class="link-btn" type="submit">邀面试</button>
                    </form> ·
                    <form class="inline-form" action="<%=ctx%>/handleApplication" method="post"
                          onsubmit="return confirm('确定要拒绝这份投递吗？');">
                        <input type="hidden" name="id" value="<%= a.getId() %>">
                        <input type="hidden" name="status" value="已拒绝">
                        <button class="link-btn danger" type="submit">拒绝</button>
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
