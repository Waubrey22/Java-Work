<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Categories</title>
</head>
<body>
<table>
	<tr>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=adminhome"><button type="button">ADMIN HOME</button></a> </td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=carticle"><button type="button">CREATE ARTICLE</button></a></td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=ccategory"><button type="button">CREATE CATEGORY</button></a> </td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action"><button type="button">LOG OUT</button></a> </td>
	</tr>
</table>
<table align="center">
	<tr>
		<th>
			Category List
		</th>
	</tr>		
	<c:forEach var="cat" items="${listCat}">
		<tr align=left>
			<td><c:out value="${cat}"/></td>
			<td></td>
		</tr>
	</c:forEach>
</table>
</body>
</html>