<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../common/layout.jsp" %>

<sitemesh:write property='title'>Video theo ${categoryName}</sitemesh:write>

<sitemesh:write property='body'>
    <h1>${categoryName} (${videoCount} Video)</h1>
    
    <div style="display:flex; flex-wrap:wrap; gap:20px;">
        <c:forEach var="video" items="${videos}">
            <div style="background:white; width:300px; border:1px solid #ddd; padding:10px;">
                <img src="${video.poster}" width="100%" alt="Poster">
                <h3>${video.title}</h3>
                
                <p><strong>Mã:</strong> ${video.videoId}</p>
                
                <p><strong>Lượt xem:</strong> ${video.views}</p>
                
                <p>Share(${requestScope['shares_' += video.videoId]}) | Like(${requestScope['likes_' += video.videoId]})</p>
                
                <a href="${pageContext.request.contextPath}/video/detail?videoId=${video.videoId}">Xem chi tiết →</a>
            </div>
        </c:forEach>
    </div>
</sitemesh:write>