<%@page import="org.springframework.web.servlet.ModelAndView"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home-Page</title>
</head>
<body>
	<h1>Home Page</h1>
	<h3>This is Home Page</h3>

	<%
	String name = (String) request.getAttribute("name");

	Integer id = (Integer) request.getAttribute("id");

	List<String> friends = (List<String>) request.getAttribute("f");
	%>
	<h2>
		Welcome
		<%=name%>
	</h2>

	<h2>
		Id is
		<%=id%></h2> 

	<%
	for (String s : friends) {
	%>

	<h1>
		<%=s%>
	</h1>

	<%
	}
	%>

	<h3>Called By home controller</h3>

</body>
</html>