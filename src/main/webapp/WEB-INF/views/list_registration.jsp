<%@page import="java.sql.ResultSet"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>List Registration</h2>
	<table>
		<tr>
			<th>id</th>


			<th>name</th>

			<th>email</th>

			<th>mobile</th>
			<th>delete</th>
			<th>update</th>
		</tr>
		<%
		ResultSet result = (ResultSet) request.getAttribute("result");
		while (result.next()) {
		%>
		<tr>
			<td><%=result.getString(1)%></td>


			<td><%=result.getString(2)%></td>

			<td><%=result.getString(3)%></td>

			<td><%=result.getString(4)%></td>
			<td><a href="delete?email=<%=result.getString(3)%>">
					Delete </a></td>

			<td><a
				href="update?email=<%=result.getString(3)%>&mobile=<%=result.getString(4)%>">
					Update </a>
		</tr>

		<%
		}
		%>
	</table>
</body>
</html>