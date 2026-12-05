<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.recruit.model.Job" %>
<%@ page import="com.recruit.model.Message" %>
<%@ page import="com.recruit.model.User" %>
<%
    List<Message> messages = (List<Message>) request.getAttribute("messages");
    List<Job> jobs = (List<Job>) request.getAttribute("jobs");
    Integer jobId = (Integer) request.getAttribute("jobId");
    User me = (User) session.getAttribute("loginUser");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>职位问答 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="container">
    <div class="section-title">职位问答 <small>针对职位提问，企业回复后显示在这里；共 <%= messages == null ? 0 : messages.size() %> 条留言</small></div>

    <div class="filter-bar">
        <form action="<%=ctx%>/qa" method="get">
            <select name="jobId" onchange="this.form.submit()">
                <option value="0">全部职位</option>
                <% if (jobs != null) { for (Job j : jobs) { %>
                <option value="<%=j.getId()%>" <%= (jobId != null && jobId == j.getId()) ? "selected" : "" %>><%= j.getTitle() %>（<%= j.getCompanyName() %>）</option>
                <% } } %>
            </select>
            <noscript><button class="btn btn-small" type="submit">筛选</button></noscript>
        </form>
    </div>

    <% if (messages == null || messages.isEmpty()) { %>
    <div class="empty">这个职位下还没有人提问，登录后可以第一个提问。</div>
    <% } else { %>
        <% for (Message m : messages) { %>
        <div class="detail-card">
            <div class="detail-meta">
                <a href="<%=ctx%>/jobDetail?id=<%=m.getJobId()%>"><%= m.getJobTitle() %></a>
                <span style="margin-left:8px;"><%= m.getCompanyName() %></span>
                <span style="margin-left:8px;"><%= m.getCreateTime() == null ? "" : m.getCreateTime().toString().substring(0, 16) %></span>
            </div>
            <div><strong><%= m.getUserName() %></strong> 问：</div>
            <div class="text"><%= m.getContent() %></div>
            <% if (m.getReply() != null && !m.getReply().isEmpty()) { %>
            <h3>企业回复</h3>
            <div class="text"><%= m.getReply() %></div>
            <% } else if (me != null && "company".equals(me.getRole()) && me.getId() == m.getCompanyId()) { %>
            <form action="<%=ctx%>/qa" method="post" style="margin-top:16px;">
                <input type="hidden" name="action" value="reply">
                <input type="hidden" name="messageId" value="<%=m.getId()%>">
                <div class="form-item">
                    <label>回复这条提问</label>
                    <textarea name="reply" rows="2" placeholder="写下你的回复"></textarea>
                </div>
                <button class="btn btn-small" type="submit">提交回复</button>
            </form>
            <% } else { %>
            <div style="color:#999; margin-top:12px;">暂未回复</div>
            <% } %>
        </div>
        <% } %>
    <% } %>

    <% if (me == null) { %>
    <div class="empty">登录后可以针对职位提问，<a href="<%=ctx%>/login">去登录</a></div>
    <% } else { %>
    <div class="form-card wide">
        <h2>我要提问</h2>
        <div class="sub">选择一个职位，把你想了解的写下来，企业回复后会显示在上方。</div>
        <form action="<%=ctx%>/qa" method="post">
            <input type="hidden" name="action" value="ask">
            <div class="form-item">
                <label>提问的职位</label>
                <select name="jobId">
                    <% if (jobs != null) { for (Job j : jobs) { %>
                    <option value="<%=j.getId()%>" <%= (jobId != null && jobId == j.getId()) ? "selected" : "" %>><%= j.getTitle() %>（<%= j.getCompanyName() %>）</option>
                    <% } } %>
                </select>
            </div>
            <div class="form-item">
                <label>你的问题</label>
                <textarea name="content" rows="3" placeholder="例如：这个岗位接受应届生吗？"></textarea>
            </div>
            <button class="btn" type="submit">提交提问</button>
        </form>
    </div>
    <% } %>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
