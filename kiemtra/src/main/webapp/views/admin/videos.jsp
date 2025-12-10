<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../common/layout.jsp" %>

<sitemesh:write property='title'>Quản lý Video</sitemesh:write>

<sitemesh:write property='body'>
    <h1>Quản lý Video (Trang ${currentPage})</h1>
    <a href="${pageContext.request.contextPath}/admin/videos?action=edit"><button>Thêm Video mới</button></a>
    <table>
        <tr style="background:#2c3e50;color:white;">
            <th>VideoId</th><th>Tiêu đề</th><th>Poster</th><th>Lượt xem</th><th>Thao tác</th>
        </tr>
        <c:forEach var="v" items="${videos}">
            <tr>
                <td>${v.videoId}</td> 
                <td>${v.title}</td>
                <td><img src="${v.poster}" width="120"></td>
                <td>${v.views}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/admin/videos?action=edit&videoId=${v.videoId}">Sửa</a> |
                    <a href="${pageContext.request.contextPath}/admin/videos?action=delete&videoId=${v.videoId}"
                       onclick="return confirm('Xóa video ${v.videoId}?')">Xóa</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <div>
        <c:forEach begin="1" end="${totalPages}" var="i">
            <a href="${pageContext.request.contextPath}/admin/videos?page=${i}" style="margin:5px;padding:8px;background:${i == currentPage ? '#27ae60' : '#ddd'};color:white;">
                ${i}
            </a>
        </c:forEach>
    </div>
</sitemesh:write>