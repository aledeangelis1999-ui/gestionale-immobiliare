<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
	
	<form action="${pageContext.request.contextPath}/operatore/login" method="POST">
		<input type="text" name="username" placeholder="Username">
		<input type="password" name="password" placeholder="password">
		<input type="submit" value="Login">
	</form>
	<c:if test="${not empty param.error}">
		<p style="color:red;">Username o password non corretti</p>
	</c:if>
	<c:if test="${not empty param.logout}">
		<p style="color:green;">Logout effettuato con successo</p>
	</c:if>
</body>
</html>