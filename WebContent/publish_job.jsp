<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String ctx = request.getContextPath();
    String msg = (String) request.getAttribute("msg");
    String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "天津", "成都", "武汉"};
    String[] categories = {"技术", "产品", "设计", "运营", "市场", "销售", "行政", "财务"};
    String[] types = {"全职", "兼职", "实习"};
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>发布职位 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="form-card wide">
    <h2>发布职位</h2>
    <div class="sub">填写职位信息，发布后求职者即可搜索并投递</div>
    <% if (msg != null) { %>
    <div class="msg"><%= msg %></div>
    <% } %>
    <form action="<%=ctx%>/publishJob" method="post">
        <div class="form-item">
            <label>职位名称</label>
            <input type="text" name="title" required placeholder="如：Java开发工程师">
        </div>
        <div class="form-row">
            <div class="form-item">
                <label>工作城市</label>
                <select name="city">
                    <% for (String c : cities) { %>
                    <option value="<%=c%>"><%=c%></option>
                    <% } %>
                </select>
            </div>
            <div class="form-item">
                <label>职位类别</label>
                <select name="category">
                    <% for (String c : categories) { %>
                    <option value="<%=c%>"><%=c%></option>
                    <% } %>
                </select>
            </div>
            <div class="form-item">
                <label>工作性质</label>
                <select name="jobType">
                    <% for (String t : types) { %>
                    <option value="<%=t%>"><%=t%></option>
                    <% } %>
                </select>
            </div>
        </div>
        <div class="form-row">
            <div class="form-item">
                <label>最低月薪（元）</label>
                <input type="text" name="salaryMin" required placeholder="如：8000">
            </div>
            <div class="form-item">
                <label>最高月薪（元）</label>
                <input type="text" name="salaryMax" required placeholder="如：12000">
            </div>
        </div>
        <div class="form-item">
            <label>职位描述</label>
            <textarea name="description" rows="5" required placeholder="工作职责、工作内容等"></textarea>
        </div>
        <div class="form-item">
            <label>任职要求</label>
            <textarea name="requirement" rows="5" required placeholder="学历、技能、经验等要求"></textarea>
        </div>
        <button class="btn" type="submit">发 布</button>
    </form>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
