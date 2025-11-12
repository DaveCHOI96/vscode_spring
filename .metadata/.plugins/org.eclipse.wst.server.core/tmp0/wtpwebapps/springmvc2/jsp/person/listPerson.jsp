<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>    
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>listPerson</title>
</head>
<body>
<table>
	<thead>
		<tr>
			<th>번호</th>
			<th>이름</th>
			<th>나이</th>
		</tr>
	</thead>
	<tbody>
		<c:if test="${not empty personList}">
			<c:forEach var="person" items="${personList}">
				<tr>
					<td>${person.pid}</td>
					<td><a href="/person/getPerson.do?pid=${person.pid}">${person.name}</a></td>
					<td>${person.age}</td>
				</tr>
			</c:forEach>
		</c:if>
		<c:if test="${empty personList}">
			<tr><td colspan="3">데이터가 없습니다!</td></tr>
		</c:if>
	</tbody>
</table>
<p><input type="button" value="등록" onclick="location.href='/person/insertPersonForm.do';" /></p>
</body>
</html>







