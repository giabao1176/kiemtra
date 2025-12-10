<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><sitemesh:write property='title'>Video Management</sitemesh:write></title>
    <style>
        body {font-family: Arial, sans-serif; margin:0; background:#f4f4f4;}
        header {background:#2c3e50; color:white; padding:15px; text-align:center;}
        nav a {color:white; margin:0 15px; text-decoration:none; font-weight:bold;}
        nav a:hover {text-decoration:underline;}
        main {padding:30px; min-height:70vh;}
        footer {background:#2c3e50; color:white; text-align:center; padding:15px; position:fixed; bottom:0; width:100%;}
        table {width:100%; border-collapse:collapse; margin:20px 0;}
        table, th, td {border:1px solid #ccc;}
        th, td {padding:10px; text-align:left;}
        input, textarea {width:100%; padding:8px; margin:5px 0;}
        button {padding:10px 20px; background:#27ae60; color:white; border:none; cursor:pointer;}
    </style>
</head>
<body>
    <header>
        <nav>
            <a href="${pageContext.request.contextPath}/home">Trang Chủ</a>
            <a href="${pageContext.request.contextPath}/videos/by-category">Sản phẩm</a>
            <c:choose>
                <c:when test="${empty sessionScope.user}">
                    <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
                </c:when>
                <c:otherwise>
                    <span>Xin chào, ${sessionScope.user.fullname}</span>
                    <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
                    <c:if test="${sessionScope.user.admin}">
                        <a href="${pageContext.request.contextPath}/admin">Trang quản trị</a>
                    </c:if>
                </c:otherwise>
            </c:choose>
        </nav>
    </header>

    <main>
        <sitemesh:write property='body'/>
    </main>

    <footer>
        Họ tên: Dang Gia Huy - MSSV: 23110101 - Mã đề: QT_01
    </footer>
</body>
</html>