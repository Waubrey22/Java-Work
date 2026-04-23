<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Wiki - Admin</title>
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
		<table>
		<tr align="center">
			<h2>All Wiki Articles</h2>
		</tr>
			<c:forEach var="wiki" items="${listWiki}">
				<tr align=left>
					<td>Title: <c:out value="${wiki.getPtitle()}" />
					<a href="${pageContext.request.contextPath}/WikiServlet?action=hide&id=<c:out value='${wiki.getPid()}' />">Toggle Hidden</a> |
					<a href="${pageContext.request.contextPath}/WikiServlet?action=editpage&id=<c:out value='${wiki.getPid()}' />">Edit</a> |
					<a href="${pageContext.request.contextPath}/WikiServlet?action=delete&id=<c:out value='${wiki.getPid()}' />">Delete</a></td>
				</tr>
				<tr>
					<td>Category: <c:out value="${wiki.getPcategory()}" /></td>
				</tr>
				<tr>
					<td><c:out value="${wiki.getPcontent()}" />
					<a href="${pageContext.request.contextPath}/WikiServlet?action=edit&id=<c:out value='${wiki.getPid()}' />">Read More</a></td>
				</tr>
				<tr>
					<td>Last Edited: <c:out value="${wiki.getPdate()}" /></td>
				</tr>
			</c:forEach>
		</table>
	</div>
</body>