<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Login</title>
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
	<form action="${pageContext.request.contextPath}/WikiServlet?action=login" method="post">
		<table>
		<tr>
			<td>
				<label for="uname"><b>Username:</b></label>
			</td>
			<td>
				<input type="text" placeholder="Enter Username" name="uname" required>
			</td>
		</tr>
		<tr>
			<td>
				<label for="psw"><b>Password:</b></label>
			</td>
			<td>
				<input type="password" placeholder="Enter Password" name="psw" required>
			</td>
		<tr>
		</table>
		<button type="submit">Login</button>
	</form>
</body>
</html>