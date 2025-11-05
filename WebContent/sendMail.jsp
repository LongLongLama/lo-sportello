<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.Arrays" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<%@include file="/jspf/header.jspf"%>
</head>
<body>
<p>Email sent to:<br>
<%
if(request.getParameter("selected")==null){
	out.write("Everybodhi");
}else{
	out.write(Arrays.toString(request.getParameterValues("selected")));
}

%>
<p>Object: <br>
<%=request.getParameter("mailObject")%>
<p>Body: <br>
<%=request.getParameter("mailBody")%>

<%@include file="/jspf/footer.jspf"%>
</body>
</html>