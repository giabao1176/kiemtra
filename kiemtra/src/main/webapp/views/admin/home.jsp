<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../common/layout.jsp" %>

<sitemesh:write property='title'>Trang quản trị</sitemesh:write>

<sitemesh:write property='body'>
    <h1>TRANG QUẢN TRỊ</h1>
    <p><a href="${pageContext.request.contextPath}/admin/videos">→ Quản lý Videos (CRUD)</a></p>
    <p><a href="${pageContext.request.contextPath}/home">← Về trang người dùng</a></p>
</sitemesh:write>