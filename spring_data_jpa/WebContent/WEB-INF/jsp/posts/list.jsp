<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html><head><title>Posts</title></head><body>
<h1>Posts</h1>
<form method="get">
  <input type="text" name="keyword" value="${ketword}" placeholder="검색(제목)">
  <button type="submit">검색</button>
</form>
<a href="${pageContext.request.contextPath}/posts/createForm">새 글</a>
<table border="1" cellpadding="6">
  <tr><th>ID</th><th>Title</th><th>Created</th></tr>
  <c:forEach var="post" items="${posts.content}">
    <tr>
      <td>${post.id}</td>
      <td><a href="${pageContext.request.contextPath}/posts/${post.id}">${post.title}</a></td>
      <td>${post.createdAt}</td>
    </tr>
  </c:forEach>
</table>

<div>
  <c:if test="${!posts.first}">
    <a href="?keyword=${keyword}&page=${posts.number - 1}&size=${posts.size}">이전</a>
  </c:if>
  페이지 ${posts.number + 1} / ${posts.totalPages}
  <c:if test="${!posts.last}">
    <a href="?keyword=${keyword}&page=${posts.number + 1}&size=${posts.size}">다음</a>
  </c:if>
</div>
</body></html>
