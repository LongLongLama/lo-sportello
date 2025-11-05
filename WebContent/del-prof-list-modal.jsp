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
	%>
	<tr>
		<th scope="row" style="text-align: right;">
			<div class="form-check form-check-inline">
				<input class="form-check-input" type="checkbox"
					id=inlineCheckbox<%=p.getCodeProfessor()%> name="selected" value=<%=p.getCodeProfessor()%>>
			</div>
		</th>
		<th scope="row"><%=p.getSurname() + " " + p.getName()%></th>
	</tr>
	<%
		}
	%>
</table>