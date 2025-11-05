<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.classes.*"%>
<%@ page import="java.util.*"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<table class="table table-striped table-borderless">
	<%
		IUtilService dbS = DBServiceFactory.getUtilService();
		ArrayList<Professor> profs = dbS.getAllProfessori();
	
		for (Professor p : profs) {
			out.print("<tr>" + "<th scope=\"row\"><a href=\"./ProfessoreHome.jsp?id=" + p.getCodeProfessor()
			+ "\"> " + p.getSurname() + " " + p.getName() + " (" + p.getCodeProfessor() + ")" + "</a></th></tr>");
		}
	%>
</table>