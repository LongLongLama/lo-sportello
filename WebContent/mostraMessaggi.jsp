<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="ISO-8859-1">
		<meta http-equiv="refresh" content="2; url=<%=request.getParameter("location")%>">
		<title>Messaggio</title>
		
		
	</head>
	<body>
		
		<h3><%=request.getParameter("messaggio") %></h3>
	
	</body>
</html>