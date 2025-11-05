<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import ="backend.DBservice.*" %>
<%@ page import ="backend.classes.*" %>
<%@ page import ="backend.beam.*" %>
<%@ page errorPage = "Error.jsp" %>
<!DOCTYPE html>
<html>
<link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css" integrity="sha384-Vkoo8x4CGsO3+Hhxv8T/Q5PaXtkKtu6ug5TOeNV6gBiFeWPGFN9MuhOf23Q9Ifjh" crossorigin="anonymous">
<head>
<meta charset="ISO-8859-1">
<title>Login Studente</title>
<%@include file="./jspf/header.jspf"%>

 <style>
          @import url("./css/LoginTheme.css");
      </style>
</head>
<body>

<div class="wrapper fadeInDown">
  <div id="formContent">
    <!-- Tabs Titles -->
    <h2 class="active"> Pagina di accesso </h2>

    <!-- Icon -->
    <div class="fadeIn first">
   	  <img src="./Images/foto.jpg" id="icon" alt="User Icon" />
    </div>

    <!-- Login Form -->
    <form action ="StudentServlet" method ="post" >
      <%
      if(request.getParameter("link") != null) { %>
   	  	<input type="text" id="link" style="display:none"  value=<%=request.getParameter("link") %> name="link">
   	  <%} %>
      <input type="text" id="login" class="fadeIn second" name="nrBadge" placeholder="Utente Quaderno Elettronico">
      <input type="submit" class="fadeIn fourth" value="Accedi">
    </form>
    
    
  </div>
  <%if(request.getParameter("error") != null) {
    	if(request.getParameter("error").equals("1")) {%>
    		<div class="alert alert-danger" style="width: 20%; text-align:center;"role="alert">
			  Login errato!
			</div>
    	<%} %>
   <%} else {%>
	    <br/>
	    <br/>
   	<%} %>
    <a href="./">Torna alla Home</a>
  
</div>

<jsp:include page="final-footer.jsp"></jsp:include>
</body>
<%@include file="./jspf/footer.jspf"%>
<script src="https://code.jquery.com/jquery-3.4.1.slim.min.js" integrity="sha384-J6qa4849blE2+poT4WnyKhv5vZF5SrPo0iEjwBvKU7imGFAV0wwj1yYfoRSJoZ+n" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.0/dist/umd/popper.min.js" integrity="sha384-Q6E9RHvbIyZFJoft+2mJbHaEWldlvI9IOYy5n3zV9zzTtmI3UksdQRVvoxMfooAo" crossorigin="anonymous"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/js/bootstrap.min.js" integrity="sha384-wfSDF2E50Y2D1uUdj0O3uMBJnjuUD4Ih7YwaYd1iqfktj0Uod8GCExl3Og8ifwB6" crossorigin="anonymous"></script>
</html>