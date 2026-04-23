<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Term Search</title>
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
	<div align="center">
			<form action="${pageContext.request.contextPath}/WikiServlet?action=searched" method="post">
		<table>
			<tr>
				<th>Term to search:</th>
				<td><input type="text" name="term" size="45" required
					value="<c:out value='${employee.getEname()}' />" /></td>
			</tr>
			<tr>
				<td align="center"><button type="submit">Search</button></td>
			</tr>
		</table>
	</div>
</body>
</html>