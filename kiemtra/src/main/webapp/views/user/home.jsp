<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../common/layout.jsp" %>

<sitemesh:write property='title'>Trang Chủ</sitemesh:write>

<sitemesh:write property='body'>
    <h1 style="color:#2c3e50;">CHÀO MỪNG ĐẾN HỆ THỐNG QUẢN LÝ VIDEO</h1>
    <h2>Danh sách danh mục</h2>
    <c:forEach var="cat" items="${categories}">
        <div style="display:inline-block; margin:15px; padding:15px; background:white; border:1px solid #ddd; width:250px;">
            <h3>${cat.categoryname}</h3>
            <a href="${pageContext.request.contextPath}/videos/by-category?categoryId=${cat.categoryId}">
                Xem video →
            </a>
        </div>
    </c:forEach>
</sitemesh:write>