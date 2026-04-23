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
		<form action="${pageContext.request.contextPath}/WikiServlet?action=createdarticle" method="post">
		<table>
		<tr>
			<td>
				<label for="Ptitle"><b>Title:</b></label>
			</td>
			<td>
				<input type="text" name="Ptitle" required>
			</td>
		<tr>
		<tr>
			<td>
				<label for="Pcategory"><b>Category:</b></label>
			</td>
			<td>
				<input type="number" name="Pcategory" required>
			</td>
		<tr>
		<tr>
			<td>
				<label for="Pcontent"><b>Content:</b></label>
			</td>
			<td>
				<textarea name="Pcontent" rows="10" cols="20" required>
				</textarea>
			</td>
		<tr>
		</table>
		<button type="submit">Submit</button>
	</form>
	</div>
</body>