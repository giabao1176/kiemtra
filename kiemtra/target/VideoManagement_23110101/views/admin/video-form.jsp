<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../common/layout.jsp" %>

<sitemesh:write property='title'>${video == null ? 'Thêm Video' : 'Sửa Video'}</sitemesh:write>

<sitemesh:write property='body'>
    <h1>${video == null ? 'Thêm Video mới' : 'Sửa Video'}</h1>
    <form action="${pageContext.request.contextPath}/admin/videos" method="post">
        Videold: <input name="videold" value="${video.videold}" required><br><br>
        Tiêu đề: <input name="title" value="${video.title}" required><br><br>
        Poster URL: <input name="poster" value="${video.poster}" required><br><br>
        Lượt xem: <input name="views" type="number" value="${video.views != null ? video.views : 0}"><br><br>
        Mô tả:<br>
        <textarea name="description" rows="5">${video.description}</textarea><br><br>
        Active: <input type="checkbox" name="active" ${video.active ? 'checked' : ''}><br><br>
        CategoryId: <input name="categoryId" type="number" value="${video.categoryId}" required><br><br>
        <button type="submit">Lưu Video</button>
    </form>
</sitemesh:write>