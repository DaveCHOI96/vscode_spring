<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>getPerson</title>
</head>
<body>
<table>
	<tbody>
		<tr><th>번호</th><td>${person.pid}</td></tr>
		<tr><th>이름</th><td>${person.name}</td></tr>
		<tr><th>나이</th><td>${person.age}</td></tr>
	</tbody>
</table>
<p>
	<input type="button" value="삭제" onclick="location.href='/person/deletePersonProc.do?pid=${person.pid}';" />&nbsp;
	<input type="button" value="수정" onclick="location.href='/person/insertPersonForm.do?isEdit=Y&pid=${person.pid}';" />
</p>
</body>
</html>








