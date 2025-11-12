<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>학생-과목 수강(속성있는 다대다)</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
  <h1 class="mb-4">학생-과목 수강 (Enrollment) 데모</h1>

  <div class="row g-4">
    <div class="col-md-4">
      <div class="card shadow-sm">
        <div class="card-header">학생 등록</div>
        <div class="card-body">
          <form method="post" action="${pageContext.request.contextPath}/students/add" class="row g-2">
            <div class="col-12">
              <input class="form-control" type="text" name="name" placeholder="학생 이름" required>
            </div>
            <div class="col-12">
              <button class="btn btn-primary w-100" type="submit">등록</button>
            </div>
          </form>
        </div>
      </div>
    </div>

    <div class="col-md-4">
      <div class="card shadow-sm">
        <div class="card-header">과목 등록</div>
        <div class="card-body">
          <form method="post" action="${pageContext.request.contextPath}/subjects/add" class="row g-2">
            <div class="col-12">
              <input class="form-control" type="text" name="title" placeholder="과목명" required>
            </div>
            <div class="col-12">
              <button class="btn btn-success w-100" type="submit">등록</button>
            </div>
          </form>
        </div>
      </div>
    </div>

    <div class="col-md-4">
      <div class="card shadow-sm">
        <div class="card-header">수강 신청 (Enrollment)</div>
        <div class="card-body">
          <form method="post" action="${pageContext.request.contextPath}/enroll" class="row g-2">
            <div class="col-12">
              <label class="form-label">학생</label>
              <select class="form-select" name="studentId" required>
                <c:forEach var="s" items="${students}">
                  <option value="${s.id}">${s.name} (ID: ${s.id})</option>
                </c:forEach>
              </select>
            </div>
            <div class="col-12">
              <label class="form-label">과목</label>
              <select class="form-select" name="subjectId" required>
                <c:forEach var="sub" items="${subjects}">
                  <option value="${sub.id}">${sub.title} (ID: ${sub.id})</option>
                </c:forEach>
              </select>
            </div>
            <div class="col-6">
              <label class="form-label">수강일(YYYY-MM-DD)</label>
              <input class="form-control" type="text" name="enrolledDate" placeholder="2025-09-17" required>
            </div>
            <div class="col-12">
              <button class="btn btn-warning w-100" type="submit">신청</button>
            </div>
          </form>
        </div>
      </div>
    </div>
  </div>

  <div class="row g-4 mt-1">
    <div class="col-md-6">
      <div class="card shadow-sm">
        <div class="card-header">학생 목록</div>
        <div class="card-body p-0">
          <table class="table table-striped mb-0">
            <thead class="table-light">
              <tr><th>ID</th><th>이름</th><th>수강수</th></tr>
            </thead>
            <tbody>
            <c:forEach var="s" items="${students}">
              <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>
                <td>${fn:length(s.enrollments)}</td>
              </tr>
            </c:forEach>
            </tbody>
          </table>
        </div>
      </div>
    </div>

    <div class="col-md-6">
      <div class="card shadow-sm">
        <div class="card-header">과목 목록</div>
        <div class="card-body p-0">
          <table class="table table-striped mb-0">
            <thead class="table-light">
              <tr><th>ID</th><th>과목명</th><th>수강생 수</th></tr>
            </thead>
            <tbody>
            <c:forEach var="sub" items="${subjects}">
              <tr>
                <td>${sub.id}</td>
                <td>${sub.title}</td>
                <td>${fn:length(sub.enrollments)}</td>
              </tr>
            </c:forEach>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>

  <div class="row g-4 mt-1">
    <div class="col-12">
      <div class="card shadow-sm">
        <div class="card-header">수강신청 내역</div>
        <div class="card-body p-0">
          <table class="table table-hover mb-0">
            <thead class="table-light">
              <tr><th>ID</th><th>학생</th><th>과목</th><th>수강일</th></tr>
            </thead>
            <tbody>
            <c:forEach var="e" items="${enrollments}">
              <tr>
                <td>${e.id}</td>
                <td>${e.student.name} (#${e.student.id})</td>
                <td>${e.subject.title} (#${e.subject.id})</td>
                <td>${e.enrolledDate}</td>
              </tr>
            </c:forEach>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
