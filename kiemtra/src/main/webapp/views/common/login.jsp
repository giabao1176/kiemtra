<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../common/layout.jsp" %>

<sitemesh:write property='title'>Đăng nhập</sitemesh:write>

<sitemesh:write property='body'>
    <h1>Đăng nhập hệ thống</h1>
    <form action="${pageContext.request.contextPath}/login" method="post" style="width:400px;">
        Username: <input name="username" required><br><br>
        Password: <input name="password" type="password" required><br><br>
        <button type="submit">Đăng nhập</button>
        <p style="color:red;">${error}</p>
    </form>
    <p>Chưa có tài khoản? <a href="${pageContext.request.contextPath}/register">Đăng ký ngay</a></p>
</sitemesh:write>