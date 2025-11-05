<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.*"%>
<%@ page import="backend.classes.*"%>
<%@ page import="backend.utils.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Risultati ricerca</title>
<%@ include file="./jspf/header.jspf"%>

<%
	ArrayList<SchoolDesk> sportelli = (ArrayList<SchoolDesk>) request.getSession().getAttribute("Sportelli");
	Student stud = (Student)session.getAttribute("nrBadge");
	boolean admin = false;
	boolean csvExport = false;
	if (session.getAttribute("csvExport") != null) {
		csvExport = true;
		session.removeAttribute("csvExport");
	}
	if (session.getAttribute("Admin") != null) {
		admin = true;
	}
%>
<script>
	function deleteSelected(){
		var link = "./EliminaSportelloServlet?";
		var checkboxes = document.querySelectorAll('input[type=checkbox]:checked');
		
		for (var i = 0; i < checkboxes.length; i++) {
			  link += "id=" + checkboxes[i].value + "&";
			}
		link = link.slice(0, -1);
		location.href= link;
	}
	
	function exportSelected(){
		var link = "./EsportaSportelliServlet?";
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
	<%
		if (admin) {
	%>
	<%@include file="menubar.jsp"%>
	<%
		} else {
	%>
	<%@include file="navbar-home.jsp"%>
	<%
		}
	%>
	<%--<%@include file="HomePage.jsp"%> --%>


	<%
		if (sportelli != null) {
	%>
	<div class="container-fluid table-responsive" style="padding-bottom: 125px;">
		<table class="table">
			<thead>
				<tr>
					<%
						if (admin) {
					%>
					<th scope="col" style="text-align: center;">Seleziona</th>
					<%
						}
					%>
					<th scope="col">Materia</th>
					<th scope="col">Target</th>
					<th scope="col">Data</th>
					<th scope="col">Professore</th>
					<%
						if (admin && !csvExport) {
					%>
					<th scope="col">Modifica</th>
					<%
						} else if(!csvExport) {
					%>
					<th scope="col">Link per iscriverti</th>
					<%
						}
					%>
				</tr>
			</thead>
			<tbody>
				<%
					for (SchoolDesk sd : sportelli) {
				%>
				<tr>
					<%
						if (admin) {
					%>
					<td style="text-align: center;"><input type="checkbox" value=<%=sd.getId()%>></td>
					<%
						}
					%>
					<td>
						<%
							for (int i = 0; i < sd.getProfessor().getSubjects().size(); i++) {
						%> <%=sd.getProfessor().getSubjects().get(i).getName() + " "%> <%
 	}
 %>
					</td>
					<td><%=sd.getTarget().getName()%></td>
					<td><%=Utils.getStringFromDate3(sd.getStartdate().getTime())%></td>
					<td><%=sd.getProfessor().getSurname() + " " + sd.getProfessor().getName()%></td>
					<%
						if (admin && !csvExport) {
					%>
					<td><button
							onclick="window.open('inserimentoCorso.jsp?id=<%=sd.getId()%>', '_blank'); return false;"
							type="button" class="btn btn-outline-primary" target>Modifica</button></td>
					<%
						} else if(!csvExport) {
					%>
					<td>
					<%if(stud != null) {
						if(sd.getStudents().contains(stud)) {%>
					<button type="button" class="btn btn-outline-primary" disabled>
					  Gi&agrave; iscritto
					</button>
					<%	} else { %>
						<button onclick="createIscrizione(<%=sd.getId()%>)"
							type="button" class="btn btn-primary">Iscriviti</button>
					<%	}
					} else { %>
						<button onclick="createIscrizione(<%=sd.getId()%>)"
							type="button" class="btn btn-primary">Iscriviti</button>
					<%} %>
					</td>
					<%
					}
					%>
				</tr>
				<%
					}
				%>

			</tbody>
		</table>
	</div>
	<%
		} else {
	%>
	<div class="alert alert-danger" role="alert">Errore nella ricerca
	</div>
	<%
		}
	%>

	<%
		if (admin) {
			if(csvExport) {
	%>
	
	<div class="fixed-bottom"
		style="align-content: right; background-color: white; padding: 10px; display: flex; justify-content: flex-end">
		<button onclick="exportSelected()"
			class="btn btn-primary">Esporta selezionati</button>
	</div>
	
	<%
			} else {
	%>
	<div class="fixed-bottom"
		style="align-content: right; background-color: white; padding: 10px; display: flex; justify-content: flex-end">
		<button data-toggle="modal" data-target="#removeCoursesModal"
			class="btn btn-primary">Elimina selezionati</button>
	</div>
	
	<!-- Modal remove courses -->
	<div class="modal fade" id="removeCoursesModal" tabindex="-1"
		role="dialog" aria-labelledby="removeCoursesModalLabel"
		aria-hidden="true" data-backdrop="static" data-keyboard="false">
		<div class="modal-dialog modal-dialog-centered modal-lg"
			role="document">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title">Rimuovi i corsi selezionati</h5>
					<button type="button" class="close" data-dismiss="modal"
						aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
				</div>
				<form action="RemoveStudents" method="post">
					<div class="modal-body" id="remove-students-modal-body">
						<h5>Procedendo i corsi selezionati verranno eliminati</h5>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-dismiss="modal">Chiudi</button>
						<button type="button" class="btn btn-primary" onclick="deleteSelected()">Procedi</button>
					</div>
				</form>
			</div>
		</div>
	</div>
	<!-- Modal end -->
	<%		}
		}
	%>

	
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
	<%@ include file="./jspf/footer.jspf"%>
</body>
</html>