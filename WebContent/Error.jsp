<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
</head>
<body>
<%@ page isErrorPage = "true" %>
<div class="message">
Siamo spiacenti, si è verificato un errore
durante l'esecuzione:<br /><br />
<%= exception.getMessage()%>
</div>
</body>
</html>
