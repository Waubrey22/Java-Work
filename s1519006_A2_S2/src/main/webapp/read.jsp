<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table>
	<tr>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action"><button type="button">HOME</button></a></td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=articles"><button type="button">ARTICLES</button></a></td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=categories"><button type="button">CATEGORIES</button></a> </td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=search"><button type="button">SEARCH</button></a> </td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=admin"><button type="button">ADMIN LOGIN</button></a> </td>
	</tr>
</table>
<table align="center">
			<tr align=left>
				<td><c:out value="${wiki.getPtitle()}" /></td>
			</tr>
			<tr>
				<td><c:out value="${wiki.getPcategory()}" /></td>
			</tr>
			<tr>
				<td><c:out value="${wiki.getPcontent()}" /></td>
			</tr>
			<tr>
				<td>Last Edited: <c:out value="${wiki.getPdate()}" /></td>
			</tr>
</table>
</body>
</html>