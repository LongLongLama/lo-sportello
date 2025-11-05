<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@ page import="java.util.Arrays"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<%@include file="/jspf/header.jspf"%>
</head>
<body>

	<p>Studenti rimossi:</p>
	<%=Arrays.toString(request.getParameterValues("selected")) %>
	<%@include file="/jspf/footer.jspf"%>
</body>
</html>