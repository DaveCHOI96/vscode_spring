<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html><head><title>Post Form</title></head><body>
<h1>${empty post.id ? '등록' : '수정'}</h1>
<form method="post" action="${pageContext.request.contextPath}/posts/create${empty post.id ? '' : '/' += post.id}">
  <label>제목</label><br/>
  <input type="text" name="title" value="${post.title}" size="60"/><br/><br/>
  <label>내용</label><br/>
  <textarea name="content" cols="80" rows="10">${post.content}</textarea><br/><br/>
  <button type="submit">저장</button>
</form>
<a href="${pageContext.request.contextPath}/posts">목록</a>
</body></html>
