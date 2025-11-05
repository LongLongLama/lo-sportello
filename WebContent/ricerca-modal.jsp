<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
	
<%@ page import="backend.DBservice.*"%>

<% DBServiceFactory database = new DBServiceFactory(); %>

<br>
Materia
<select class="form-control form-control-sm" id="materia" name="materia">
	<option value="">Tutte le materie</option>
	<%
							for (int conta = 0; conta < database.getUtilService().getAllMaterie().size(); conta++) {
						%>

	<option
		value=<%=database.getUtilService().getAllMaterie().get(conta).getName()%>><%=database.getUtilService().getAllMaterie().get(conta).getName()%></option>
	<%
							}
						%>
</select>
<br>
Target
<select class="form-control form-control-sm" id="target" name="target">
	<option value="">Tutti i target</option>
	<%
							for (int conta = 0; conta < database.getUtilService().getArrayTarget().size(); conta++) {
						%>

	<option
		value=<%=database.getUtilService().getArrayTarget().get(conta).getName()%>><%=database.getUtilService().getArrayTarget().get(conta).getName()%></option>
	<%
							}
						%>
</select>
<br>
Professore
<select class="form-control form-control-sm" id="professore"
	name="professore">
	<option value="">Tutti i professori</option>
	<%
							//metto nome e cognome
							for (int conta = 0; conta < database.getUtilService().getAllProfessori().size(); conta++) {
						%>

	<option
		value=<%=database.getUtilService().getAllProfessori().get(conta).getSurname() + "_"
						+ database.getUtilService().getAllProfessori().get(conta).getName()%>><%=database.getUtilService().getAllProfessori().get(conta).getSurname() + " "
						+ database.getUtilService().getAllProfessori().get(conta).getName()%></option>
	<%
							}
						%>
</select>

<div id="pickerContainer" style="visibility: visible;">
	<br>
	<div class="input-group mx-1">
		<div class="input-group-prepend">
			<span class="input-group-text" id="inputGroup-sizing-sm">Intervallo
				selezionato</span>
		</div>
		<input type="text" class="form-control" id="datePicker"
			aria-describedby="inputGroup-sizing-sm" name="datePicker">
	</div>

</div>
<%if(request.getParameter("csvExport") != null) {
	if(request.getParameter("csvExport").equals("true")){%>
<input type="text" name="csvExport" value="true" style="display: none;">
<%}
} %>
