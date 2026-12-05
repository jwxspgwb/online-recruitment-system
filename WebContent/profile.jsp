<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.recruit.model.User" %>
<%
    User user = (User) request.getAttribute("user");
    String ctx = request.getContextPath();
    String msg = (String) request.getAttribute("msg");
    boolean isCompany = "company".equals(user.getRole());
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>个人中心 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="form-card wide">
    <h2>个人中心</h2>
    <div class="sub">账号：<%= user.getUsername() %>（<%= isCompany ? "企业用户" : "求职者" %>）</div>
    <% if (msg != null) { %>
    <div class="msg"><%= msg %></div>
    <% } %>
    <form action="<%=ctx%>/profile" method="post">
        <div class="form-row">
            <div class="form-item">
                <label>姓名</label>
                <input type="text" name="realName" value="<%= user.getRealName() == null ? "" : user.getRealName() %>">
            </div>
            <div class="form-item">
                <label>手机号</label>
                <input type="text" name="phone" value="<%= user.getPhone() == null ? "" : user.getPhone() %>">
            </div>
        </div>
        <div class="form-item">
            <label>邮箱</label>
            <input type="email" name="email" value="<%= user.getEmail() == null ? "" : user.getEmail() %>">
        </div>
        <% if (isCompany) { %>
        <div class="form-item">
            <label>公司名称</label>
            <input type="text" name="companyName" value="<%= user.getCompanyName() == null ? "" : user.getCompanyName() %>">
        </div>
        <div class="form-item">
            <label>公司介绍</label>
            <textarea name="companyIntro" rows="4" placeholder="公司规模、主营业务、福利等"><%= user.getCompanyIntro() == null ? "" : user.getCompanyIntro() %></textarea>
        </div>
        <% } else { %>
        <div class="form-row">
            <div class="form-item">
                <label>学校</label>
                <input type="text" name="school" value="<%= user.getSchool() == null ? "" : user.getSchool() %>" placeholder="如：天津理工大学中环信息学院">
            </div>
            <div class="form-item">
                <label>专业</label>
                <input type="text" name="major" value="<%= user.getMajor() == null ? "" : user.getMajor() %>" placeholder="如：计算机科学与技术">
            </div>
        </div>
        <div class="form-item">
            <label>技能特长</label>
            <input type="text" name="skills" value="<%= user.getSkills() == null ? "" : user.getSkills() %>" placeholder="如：Java、MySQL、HTML/CSS">
        </div>
        <div class="form-item">
            <label>自我介绍</label>
            <textarea name="intro" rows="4" placeholder="投递时这部分内容会随简历一起发送给企业"><%= user.getIntro() == null ? "" : user.getIntro() %></textarea>
        </div>
        <% } %>
        <button class="btn" type="submit">保 存</button>
    </form>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
