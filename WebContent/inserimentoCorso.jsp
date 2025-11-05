<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page import="backend.classes.*"%>
<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="java.util.*"%>
<%@ page import="java.io.*"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Corso</title>
<%@include file="/jspf/header.jspf"%>
<%
		//se mi arriva un id, è l'id del corso da modificare, se non mi arriva sto aggiungendo un nuovo corso
		SchoolDesk corso = null;
		ArrayList<Student> studentiCorso = null;
		String titolo = null;
		IUtilService dbS = DBServiceFactory.getUtilService();
		if (request.getParameter("id") != null) {
			corso = dbS.getCorso(Integer.valueOf(request.getParameter("id")));
			if (corso != null) {
				studentiCorso = corso.getStudents();
				titolo = corso.getTitolo();
			}
		}
	%>
<script>
  <%

  
  String data;
  
  		Calendar cal = Calendar.getInstance();
  
  	data = Utils.getStringFromDate(cal.getTime());
  	
  	if(corso!=null){
  		data = Utils.getStringFromDate(corso.getStartdate().getTime());
  	}
  		
  		
  %>
  
  
</script>
<script type="text/javascript"> //da provare a fare, praticamente dovrebbe aggiornare il titolo dello sportello dopo ogni selezionamento di prof, materia target
var title="";
var prof="";
var mat="";
var tar="";

var corpo="";
<%if(titolo != null) { 
	String[] parts = titolo.split("_");%>
	prof='<%=parts[0]%>';
	
	<%try {%>
		mat='<%=parts[1]%>';
		tar='<%=parts[2].split(";")[0]%>';
		corpo='<%=parts[2].substring(parts[2].indexOf(";") + 1)%>';
	<%} catch(Exception e) {}%>
	
<%}%>



function aggiornaProf(professore) {
	prof = professore;
	aggiornaTitolo();
}

function aggiornaMat(materia) {
	mat = materia;
	aggiornaTitolo();
}

function aggiornaTar(target) {
	tar = target;
	aggiornaTitolo();
}

function aggiornaCorpo() {
	var input = document.getElementById('titolo').value
	corpo = input.substring(input.indexOf(";") + 1);
	aggiornaTitolo();
}


function aggiornaTitolo() {
	title = prof + "_" + mat + "_" + tar + ";" + corpo;
	var el = document.getElementById('titolo');
	el.value=title;
}
</script>

</head>
<body>

	<%@include file="menubar.jsp"%>

	<div class="container-fluid">
		<br>

		<div class="row">
			<div class="col" /></div>
			<div class="col-8">

				<!-- <div class="card">
						<div class="card-body"> -->
				<form action="InserisciCorsoServlet" method="post">

					<div class="form-group row">
						<label for="titolo" class="col-sm-2 col-form-label">Titolo
							Sportello</label>
						<div class="col-sm-10">
							<input type="text" class="form-control" id="titolo" name="titolo"
								<%if (corso != null) {%> value="<%=corso.getTitolo()%>" <%}%>
								onchange="aggiornaCorpo()">

						</div>
					</div>

					<div class="form-group row" style="display: none;">
						<label for="id" class="col-sm-2 col-form-label">Id Corso</label>
						<div class="col-sm-10">
							<input type="text" class="form-control" id="id" name="id"
								<%if (corso != null) {%> value="<%=corso.getId()%>" <%}%>
								readonly>
						</div>
					</div>

					<%-- <div class="form-group date" id="datepicker1">
									<label for="txtDataN">Data inizio</label> <input
										type="text" class="form-control" id="txtDataN" name="dataInizio"
										placeholder="gg/mm/aaaa"
										<% 
										
										if (corso != null) {%> value="<%=Utils.getOnlyDate(corso.getStartdate().getTime()) %> "<%}%>
										
										/>
								</div> --%>
					<div id="pickerContainer" style="visibility: visible;">
						<br>
						<div class="input-group mx-1">
							<div class="input-group-prepend">
								<span class="input-group-text" id="inputGroup-sizing-sm">Data</span>
							</div>
							<input type="text" class="form-control" id="datePicker"
								aria-describedby="inputGroup-sizing-sm" name="dataInizio">
						</div>
						<br>

					</div>

					<%-- <div class="form-group date" id="datepicker2">
									<label for="txtDataN">Data fine</label> <input
										type="text" class="form-control" id="txtDataZ" name="dataFine"
										placeholder="gg/mm/aaaa hh:mm"
										<%if (corso != null) {%>value="<%=Utils.getStringFromDate2(corso.getEnddate().getTime())%>"<%}%> />
								</div> --%>
					<div class="form-group date">
						<label for="appt">Ora di inizio: </label> <input type="time"
							id="appt" name="oraInizio" min="13:00" max="18:00"
							<% 
										
										if (corso != null) {%>
							value="<%=Utils.getTime(corso.getStartdate().getTime()) %>"
							<%} else {%> value="13:00" <%} %> required />
					</div>
					<div class="form-group date">
						<label for="appt">Ora di fine: </label> <input type="time"
							id="appt" name="oraFine" min="13:00" max="18:00"
							<% 
										
										if (corso != null) {%>
							value="<%=Utils.getTime(corso.getEnddate().getTime()) %>"
							<%} else {%> value="13:00" <%} %> required />
					</div>

					<div class="form-group row">
						<label for="stato" class="col-sm-2 col-form-label">Stato</label>
						<div class="form-check form-check-inline">
							<input class="form-check-input" type="radio" name="stato"
								id="inlineRadio1" value="attivo"
								<%if (corso != null) {if(corso.getState().equals("attivo")){%>
								checked="checked" <%}%> <%}%>> <label
								class="form-check-label" for="inlineRadio1">Attivo</label>
						</div>
						<div class="form-check form-check-inline">
							<input class="form-check-input" type="radio" name="stato"
								id="inlineRadio2" value="disattivo"
								<%if (corso != null) {if(corso.getState().equals("disattivo")){%>
								checked="checked" <%}%> <%}%>> <label
								class="form-check-label" for="inlineRadio2">Disattivo</label>
						</div>

					</div>


					<div class="form-group row">
						<label for="professore" class="col-sm-2 col-form-label">Professore</label>
						<select class="form-control form-control-sm" id="professore"
							name="professore"
							onClick="aggiornaProf(document.getElementById('professore').options[document.getElementById('professore').selectedIndex].text)">

							<% 
								      ArrayList<Professor> arrayProfessori = dbS.getAllProfessori();
											for (Professor prof : arrayProfessori) {%>
							<option
								onClick="aggiornaTitolo(<%=prof.getSurname()+" "+prof.getName()+" "%>);"
								value=<%=prof.getCodeProfessor()%>
								<%if(corso!=null)if(corso.getProfessor().getCodeProfessor() == prof.getCodeProfessor()){ %>
								selected <%} %>><%=prof.getName()%>
								<%=prof.getSurname()%></option>
							<%} %>
						</select>
					</div>

					<div class="form-group row">
						<label for="materia" class="col-sm-2 col-form-label">Materia</label>
						<select class="form-control form-control-sm" id="materia"
							name="materia"
							onClick="aggiornaMat(document.getElementById('materia').options[document.getElementById('materia').selectedIndex].text)">
							<% 
								      ArrayList<Subject> arrayMaterie = dbS.getAllMaterie();
											for (Subject sub : arrayMaterie) {%>
							<option onClick="aggiornaTitolo('<%=sub.getName()+" "%>');"
								value=<%=sub.getSubjcetcode()%>
								<%if(corso!=null)if(corso.getMateria().getSubjcetcode() == sub.getSubjcetcode()){ %>
								selected <%} %>><%=sub.getName()%></option>
							<%} %>
						</select>
					</div>

					<div class="form-group row">
						<label for="target" class="col-sm-2 col-form-label">Target</label>
						<select class="form-control form-control-sm" id="target"
							name="target"
							onClick="aggiornaTar(document.getElementById('target').options[document.getElementById('target').selectedIndex].text)">

							<% 
								      ArrayList<Target> arrayTarget = dbS.getArrayTarget();
										for (Target tar : arrayTarget) {%>
							<option onClick="aggiornaTitolo('<%=tar.getName()%>');"
								value=<%=tar.getId()%>
								<%if(corso!=null)if(corso.getTarget().getId() == tar.getId()){ %>
								selected <%} %>><%=tar.getName()%></option>
							<%} %>

						</select>
					</div>


					<div class="form-group row">
						<div class="col-sm-10">
							<%if(corso != null){ %>
							<button type="submit" class="btn btn-primary">Conferma
								modifiche</button>
							<%} else { %>
							<button type="submit" class="btn btn-primary">Registra</button>
							<%} %>
						</div>
					</div>
				</form>

			</div>
			<div class="col"></div>
		</div>
	</div>
	<%@include file="/jspf/footer.jspf"%>
	<script type="text/javascript">
	
	var picker = new Litepicker({ 
		element: document.getElementById('datePicker'),
		format: 'DD/MM/YYYY',
		lang: "it-IT",
		singleMode: true,
		autoApply: false,
		buttonText:{
			apply: 'Seleziona',
			cancel: 'Cancella',
			previousMonth: '<svg width="11" height="16" xmlns="http://www.w3.org/2000/svg"><path d="M7.919 0l2.748 2.667L5.333 8l5.334 5.333L7.919 16 0 8z" fill-rule="nonzero"></path></svg>',
			nextMonth: '<svg width="11" height="16" xmlns="http://www.w3.org/2000/svg"><path d="M2.748 16L0 13.333 5.333 8 0 2.667 2.748 0l7.919 8z" fill-rule="nonzero"></path></svg>'
		},
		startDate: '<%String[] s = data.split(" ");
			out.print(s[0].trim());%>',
		endDate: '<%String[] f = data.split(" ");
			out.print(f[0].trim());%>',
		onSelect: function(date1) {

			
			var inizio;
			inizio = date1.getFullYear() + '-' + ('0'+(date1.getMonth()+1)).slice(-2) + "-" + date1.getDate() + " 00:00";
			console.log(inizio);
			
		}
		});
	

	</script>
</body>
</html>