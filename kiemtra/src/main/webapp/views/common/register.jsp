<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../common/layout.jsp" %>

<sitemesh:write property='title'>Đăng ký</sitemesh:write>

<sitemesh:write property='body'>
    <h1>Đăng ký tài khoản</h1>
    <form action="${pageContext.request.contextPath}/register" method="post" style="width:400px;">
        Username: <input name="username" required><br><br>
        Password: <input name="password" type="password" required><br><br>
        Họ tên: <input name="fullname" required><br><br>
        Email: <input name="email" type="email"><br><br>
        Phone: <input name="phone"><br><br>
        <button type="submit">Đăng ký</button>
    </form>
</sitemesh:write>