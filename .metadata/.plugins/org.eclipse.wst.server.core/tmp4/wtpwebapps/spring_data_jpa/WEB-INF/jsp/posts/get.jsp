<%@ page contentType="text/html; charset=UTF-8" %>
<html><head><title>Post Detail</title></head><body>
<h1>${post.title}</h1>
<div><pre style="white-space:pre-wrap">${post.content}</pre></div>
<p>작성: ${post.createdAt} / 수정: ${post.updatedAt}</p>
<a href="${pageContext.request.contextPath}/posts/${post.id}/update">수정</a>
<form method="post" action="${pageContext.request.contextPath}/posts/${post.id}/delete" style="display:inline">
  <button type="submit" onclick="return confirm('삭제할까요?')">삭제</button>
</form>
<a href="${pageContext.request.contextPath}/posts">목록</a>
</body></html>
