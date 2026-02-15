<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page isELIgnored ="false"  %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>about-Page</title>
</head>
<body>
	<h1>About-Page</h1>
	<h3>This is about page </h3>
	
	<%-- <%
		String name = (String) request.getAttribute("name");
		Integer id = (Integer) request.getAttribute("id");
	%> --%>
	
	<%-- <h2>Hello <<%= name%></h2>
	
	<h3>ID is <%= id  %></h3>  --%>
	
	
	<h2>Helllo : ${name }</h2>	
	<h2> ID is : ${id }</h2>
	
	<h2> Numbers are : ${number }</h2>
	 
	 <c:forEach var="item" items="${number }">
		<h2>${item }</h2>
	</c:forEach>
	
	
</body>
</html>