	<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Contact-Form</title>
</head>
<body>
	<form action="processform" method="post">
		
		<label>Name:</label>
		<input type ="text" name ="name" placeholder="Enter Your name">
		
		<label>Email:</label>
		<input type = "email" name ="email" placeholder="Enter Your Email">
		
		<label>Password: </label>
		<input type= "password" name="password" placeholder="Enter Password" >
		
		<button type="submit">Submit</button>
	</form>
</body>
</html>