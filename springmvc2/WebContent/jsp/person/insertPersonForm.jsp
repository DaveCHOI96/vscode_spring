<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="actionText" value="${isEdit=='Y' ? 'updatePersonProc' : 'insertPersonProc'}" />
<c:set var="btnText" value="${isEdit=='Y' ? '수정' : '등록'}" />
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>insertPersonForm</title>
</head>
<body>
<form action="/person/${actionText}.do" method="post">
<table>
	<tbody>
		<tr>
			<th>번호</th>
				<td>
				<c:if test="${isEdit=='Y'}">
					<input type="hidden" name="pid" value="${person.pid}" />
					${person.pid}
				</c:if>
				<c:if test="${isEdit!='Y'}">
					<input type="text" name="pid" value="${person.pid}" />
				</c:if>
				</td>
			</tr>
		<tr><th>이름</th><td><input type="text" name="name" value="${person.name}" /></td></tr>
		<tr><th>나이</th><td><input type="text" name="age" value="${person.age}" /></td></tr>
	</tbody>
</table>
<p>
	<input type="button" value="목록" onclick="location.href='/person/listPerson.do';" />&nbsp;
	<button>${btnText}</button>
</p>
</form>
</body>
</html>