<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Register here...</h2>
	<form action="save" method="post">
		<pre>
name:<input type="text" name="name">
email:<input type="text" name="email">
mobile:<input type="text" name="mobile">
<input type="submit" value="save">
</pre>
	</form>
	<%
	if (request.getAttribute("msg") != null) {
		out.println(request.getAttribute("msg"));
	}
	%>
</body>
</html>