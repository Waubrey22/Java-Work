<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Wiki - Searched Term Found</title>
</head>
<table>
	<tr>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action"><button type="button">HOME</button></a></td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=articles"><button type="button">ARTICLES</button></a></td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=categories"><button type="button">CATEGORIES</button></a> </td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=search"><button type="button">SEARCH</button></a> </td>
		<td><a href="${pageContext.request.contextPath}/WikiServlet?action=admin"><button type="button">ADMIN LOGIN</button></a> </td>
	</tr>
</table>
<body style="font-family: arial, serif;">
	<div align="center">
		<table>
		<tr align="center">
			<h2>Recent Wiki Articles</h2>
		</tr>
			<c:forEach var="wiki" items="${listWiki}">
				<tr align=left>
					<td>Title: <c:out value="${wiki.getPtitle()}" /></td>
				</tr>
				<tr>
					<td>Category: <c:out value="${wiki.getPcategory()}" /></td>
				</tr>
				<tr>
					<td><c:out value="${wiki.getPcontent()}" />
					<a href="${pageContext.request.contextPath}/WikiServlet?action=read&id=<c:out value='${wiki.getPid()}' />">Read More</a></td>
				</tr>
				<tr>
					<td>Last Edited: <c:out value="${wiki.getPdate()}" /></td>
				</tr>
			</c:forEach>
		</table>
	</div>
</body>