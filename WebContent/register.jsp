<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String ctx = request.getContextPath();
    String msg = (String) request.getAttribute("msg");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>注册 - 在线招聘求职系统</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
<script>
function pickRole(role) {
    document.getElementById('roleSeeker').className = role === 'seeker' ? 'checked' : '';
    document.getElementById('roleCompany').className = role === 'company' ? 'checked' : '';
    document.getElementById('companyItem').style.display = role === 'company' ? 'block' : 'none';
}
</script>
</head>
<body>
<%@ include file="include_header.jsp" %>

<div class="form-card">
    <h2>注册账号</h2>
    <div class="sub">求职者找工作，企业招人才</div>
    <% if (msg != null) { %>
    <div class="msg"><%= msg %></div>
    <% } %>
    <form action="<%=ctx%>/register" method="post">
        <div class="role-pick">
            <label id="roleSeeker" class="checked">
                <input type="radio" name="role" value="seeker" checked onclick="pickRole('seeker')">我是求职者
            </label>
            <label id="roleCompany">
                <input type="radio" name="role" value="company" onclick="pickRole('company')">我是企业
            </label>
        </div>
        <div class="form-item">
            <label>用户名</label>
            <input type="text" name="username" required placeholder="登录时使用，建议用英文或数字">
        </div>
        <div class="form-row">
            <div class="form-item">
                <label>密码</label>
                <input type="password" name="password" required placeholder="请输入密码">
            </div>
            <div class="form-item">
                <label>确认密码</label>
                <input type="password" name="password2" required placeholder="再次输入密码">
            </div>
        </div>
        <div class="form-row">
            <div class="form-item">
                <label>姓名</label>
                <input type="text" name="realName" placeholder="真实姓名">
            </div>
            <div class="form-item">
                <label>手机号</label>
                <input type="text" name="phone" placeholder="手机号码">
            </div>
        </div>
        <div class="form-item">
            <label>邮箱</label>
            <input type="email" name="email" placeholder="电子邮箱">
        </div>
        <div class="form-item" id="companyItem" style="display:none;">
            <label>公司名称（企业用户必填）</label>
            <input type="text" name="companyName" placeholder="如：星辰科技有限公司">
        </div>
        <button class="btn" type="submit">注 册</button>
    </form>
    <div class="form-foot">已有账号？<a href="<%=ctx%>/login">直接登录</a></div>
</div>

<%@ include file="include_footer.jsp" %>
</body>
</html>
