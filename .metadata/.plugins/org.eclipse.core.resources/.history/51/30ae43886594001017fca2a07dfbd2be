<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>과목 목록</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
  <h1 class="mb-3">과목 목록</h1>
  <table class="table table-striped">
    <thead><tr><th>ID</th><th>과목명</th></tr></thead>
    <tbody>
    <c:forEach var="sub" items="${subjects}">
      <tr><td>${sub.id}</td><td>${sub.title}</td></tr>
    </c:forEach>
    </tbody>
  </table>
  <p><a class="btn btn-secondary" href="${pageContext.request.contextPath}/">홈으로</a></p>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
