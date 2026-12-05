<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String ctx = request.getContextPath();
    String msg = (String) request.getAttribute("msg");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>登录 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="form-card">
    <h2>欢迎回来</h2>
    <div class="sub">登录在线招聘求职系统</div>
    <% if (msg != null) { %>
    <div class="msg"><%= msg %></div>
    <% } %>
    <form action="<%=ctx%>/login" method="post">
        <div class="form-item">
            <label>用户名</label>
            <input type="text" name="username" required placeholder="请输入用户名">
        </div>
        <div class="form-item">
            <label>密码</label>
            <input type="password" name="password" required placeholder="请输入密码">
        </div>
        <button class="btn" type="submit">登 录</button>
    </form>
    <div class="form-foot">还没有账号？<a href="<%=ctx%>/register">立即注册</a></div>
    <div class="form-foot" style="margin-top:6px;">演示账号：求职者 zhangsan / 123456，企业 xingchen_hr / 123456</div>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
