<%@page import="java.time.LocalDateTime"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>This is Help Controller page </h2>


	<%
		String name = (String) request.getAttribute("name");
		
		Integer id = (Integer) request.getAttribute("id");
		
		LocalDateTime time = (LocalDateTime) request.getAttribute("time");
		
	
	%>
	<h2>Name is <%=name %></h2>
	<h3>ID is <%=id %></h3>
	<h2>Date And Time is <%=time %></h2>
</body>
</html>