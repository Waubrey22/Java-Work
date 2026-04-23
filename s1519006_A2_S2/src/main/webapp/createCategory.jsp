<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Wiki - Edit</title>
</head>
<table>
	<tr>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=adminhome"><button type="button">ADMIN HOME</button></a> </td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=carticle"><button type="button">CREATE ARTICLE</button></a></td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=ccategory"><button type="button">CREATE CATEGORY</button></a> </td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action"><button type="button">LOG OUT</button></a> </td>
	</tr>
</table>
<body style="font-family: arial, serif;">
	<div align="center">
		<form action="${pageContext.request.contextPath}/WikiServlet?action=createdcategory" method="post">
		<table>
		<tr>
			<td>
				<label for="CName"><b>Category Name:</b></label>
			</td>
			<td>
				<input type="text" name="CName" required>
			</td>
		<tr>
		</table>
		<button type="submit">Submit</button>
	</form>
	</div>
</body>