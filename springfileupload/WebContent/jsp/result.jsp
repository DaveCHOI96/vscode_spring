<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html>
<head>
  <meta charset="UTF-8">
  <title>업로드 결과</title>
</head>
<body>
  <h1>업로드 결과</h1>
  <a href="<c:url value='/upload'/>">돌아가기</a>
  <div class="grid">
    <c:forEach var="r" items="${results}">
      <div class="card">
        <p><strong>${r.originalName}</strong></p>
        <c:choose>
          <c:when test="${not empty r.thumbUrl}">
            <a href="${r.url}" target="_blank"><img src="${r.thumbUrl}" alt="thumb" style="max-width: 200px"></a>
          </c:when>
          <c:otherwise>
            <a href="${r.url}" target="_blank">${r.url}</a>
          </c:otherwise>
        </c:choose>
      </div>
    </c:forEach>
  </div>
</body>
</html>
