<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../common/layout.jsp" %>

<sitemesh:write property='title'>Chi tiết Video</sitemesh:write>

<sitemesh:write property='body'>
    <div style="background:white; padding:20px; border:1px solid #ddd; max-width:800px;">
        <img src="${video.poster}" width="100%" alt="Poster"><br><br>
        <h2>${video.title}</h2>
        <p><strong>Mã video:</strong> ${video.videold}</p>
        <p><strong>Danh mục:</strong> ${categoryName}</p>
        <p><strong>Lượt xem:</strong> ${video.views}</p>
        <p><strong>Share:</strong> (${shares}) | <strong>Like:</strong> (${likes})</p>
        <hr>
        <p><strong>Mô tả:</strong><br>${video.description}</p>
        <br>
        <a href="${pageContext.request.contextPath}/home">← Quay lại trang chủ</a>
    </div>
</sitemesh:write>