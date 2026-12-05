<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.recruit.model.User" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
%>
<div class="header">
    <div class="header-inner">
        <a class="logo" href="<%=request.getContextPath()%>/home">在线<span>招聘</span></a>
        <div class="nav">
            <a href="<%=request.getContextPath()%>/home">首页</a>
            <a href="<%=request.getContextPath()%>/jobs">找工作</a>
            <a href="<%=request.getContextPath()%>/qa">问答</a>
            <% if (loginUser != null && "seeker".equals(loginUser.getRole())) { %>
            <a href="<%=request.getContextPath()%>/myApplications">我的投递</a>
            <a href="<%=request.getContextPath()%>/myFavorites">我的收藏</a>
            <% } %>
            <% if (loginUser != null && "company".equals(loginUser.getRole())) { %>
            <a href="<%=request.getContextPath()%>/myJobs">职位管理</a>
            <a href="<%=request.getContextPath()%>/received">收到的投递</a>
            <% } %>
        </div>
        <div class="header-right">
            <% if (loginUser == null) { %>
            <a href="<%=request.getContextPath()%>/login">登录</a>
            <a class="btn-nav" href="<%=request.getContextPath()%>/register">注册</a>
            <% } else { %>
            <span>你好，<%= loginUser.getRealName() != null && !loginUser.getRealName().isEmpty() ? loginUser.getRealName() : loginUser.getUsername() %></span>
            <a href="<%=request.getContextPath()%>/profile">个人中心</a>
            <% if ("company".equals(loginUser.getRole())) { %>
            <a class="btn-nav" href="<%=request.getContextPath()%>/publishJob">发布职位</a>
            <% } %>
            <a href="<%=request.getContextPath()%>/logout">退出</a>
            <% } %>
        </div>
    </div>
</div>
