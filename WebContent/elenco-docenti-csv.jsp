<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.*"%>
<%@ page import="backend.classes.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="backend.DBservice.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Elenco docenti</title>
<%@ include file="./jspf/header.jspf"%>

<%
	IUtilService dbS = DBServiceFactory.getUtilService();
	ArrayList<Professor> professori = dbS.getAllProfessori();
	
%>
<script>
	
	
	function exportSelected(){
		var link = "./EsportaProfessoriServlet?";
		var checkboxes = document.querySelectorAll('input[type=checkbox]:checked');
		
		for (var i = 0; i < checkboxes.length; i++) {
			  link += "id=" + checkboxes[i].value + "&";
			}
		link = link.slice(0, -1);
		location.href= link;
	}
</script>
</head>
<body>
	
	<%@include file="menubar.jsp"%>
	
	<%
		if (professori != null) {
	%>
	<div class="container-fluid table-responsive" style="padding-bottom: 30px;">
		<table class="table">
			<thead>
				<tr>
					
					<th scope="col" style="text-align: center;">Seleziona</th>
					
					<th scope="col">Matricola</th>
					<th scope="col">Cognome</th>
					<th scope="col">Nome</th>
					<th scope="col">Materie</th>
					
				</tr>
			</thead>
			<tbody>
				<%
					for (Professor p : professori) {
				%>
				<tr>
					
					<td style="text-align: center;"><input type="checkbox" value=<%=p.getCodeProfessor()%>></td>
					
					<td><%=p.getCodeProfessor()%></td>
					<td><%=p.getSurname()%></td>
					<td><%=p.getName()%></td>
					<td>
						<%for(Subject s: p.getSubjects()) {%>
							<%=s.getName() + " " %>
						<%} %>
					</td>
					
				</tr>
				<%
					}
				%>

			</tbody>
		</table>
	</div>
	<%
		}%>
	

	
	<div class="fixed-bottom"
		style="align-content: right; background-color: white; padding: 10px; display: flex; justify-content: flex-end">
		<button onclick="exportSelected()"
			class="btn btn-primary">Esporta selezionati</button>
	</div>
	
	

	<%@ include file="./jspf/footer.jspf"%>
	<!-- 		<div class="modal" tabindex="-1" role="dialog" id="iscrizioneCorso">
	  <div class="modal-dialog">
	    <div class="modal-content">
	      <div class="modal-header">
	        <h5 class="modal-title">Iscrizione corso</h5>
	        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
	          <span aria-hidden="true">&times;</span>
	        </button>
	      </div>
	      <div class="modal-body">
	        <form action="RegistraStudenteCorso" method="post">
			  <div class="form-group" id="corsoID" style="display:none;">
			    
			  </div>
			  <div class="form-group row">
				<label for="stato" class="col-sm-2 col-form-label">Stato</label>
				<div class="form-check">
					<input class="form-check form-check-inline" type="radio" name="stato" id="radioAttivo" value="attivo" checked="checked">
					<label class="form-check-label" for="inlineRadio1">Attivo</label>
				
					<input class="form-check form-check-inline" type="radio" name="stato" id="radioDisattivo" value="disattivo">
					<label class="form-check-label" for="inlineRadio2">Disattivo</label>
				</div>
					
			  </div>
			  <div class="form-group">
			    <label for="argomenti">Argomenti</label>
			    <input type="text" class="form-control" id="argomenti" name="argomenti" required>
			  </div>
			  
			  <input type="text" class="form-control" id="link" name="link" value="risultatiRicerca.jsp" style="display:none;">
			  <button type="submit" class="btn btn-primary">Registrati</button>
			</form>
	      </div>
	      <div class="modal-footer">
	        <button type="button" class="btn btn-secondary" data-dismiss="modal">Chiudi</button>
	      </div>
	    </div>
	  </div>
	</div>
	
	<script>
	
	function popolaModale(id) {
		document.getElementById("corsoID").innerHTML = 
			'<label for="idCorso">ID corso</label>' + 
		    '<input type="text" class="form-control" id="idCorso" name="corsoID" value="' +id +'" readonly>';
		
	
	}
	
	function createIscrizione(id) {
		popolaModale(id);
		$('#iscrizioneCorso').modal('show');
	}
	</script> -->
	<jsp:include page="crea-iscrizione-modal.jsp">
		<jsp:param value="risultatiRicerca.jsp" name="currentLoc" />
	</jsp:include>
	
</body>
</html>