<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="backend.classes.*"%>
<%@ page import="backend.DBservice.*"%>
<%@ page import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Professore</title>
<%@include file="/jspf/header.jspf"%>
<link rel="stylesheet" href="./css/otherStyles.css">


</head>
<body>
	<%@include file="menubar.jsp"%>


	<% 
		//se mi arriva un id, è l'id del prof da modificare, se non mi arriva sto aggiungendo un nuovo prof
		Professor professore = null;
		ArrayList<Subject> materieInsegnate = null;
		IUtilService dbS = DBServiceFactory.getUtilService();
		if(request.getParameter("id") != null) {			
			professore = dbS.getProfessore(Integer.valueOf(request.getParameter("id")));
			if(professore != null) {
				materieInsegnate = professore.getSubjects();
			}
			
		} %>


	<div class="container-fluid">
		<br>
		<div class="row">
			<div class="col" /></div>
			<div class="col-9">

				<div class="card">
					<div class="card-body">
						<form action="InserisciProfessoreServlet" method="post">
							<div class="form-group row">
								<label for="codice" class="col-sm-2 col-form-label">Codice
									docente</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="codice"
										name="codice" <%if(professore != null) {%>
										value=<%=professore.getCodeProfessor()%> <%} else { %>value=<%="\"Il codice verrà generato automaticamente\"" %><%} %> readonly>
								</div>
							</div>
							<div class="form-group row">
								<label for="cognome" class="col-sm-2 col-form-label">Cognome</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="cognome"
										name="cognome" <%if(professore != null) {%>
										value=<%=professore.getSurname() %> <%} %>>
								</div>
							</div>
							<div class="form-group row">
								<label for="nome" class="col-sm-2 col-form-label">Nome</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="nome" name="nome"
										<%if(professore != null) {%> value=<%=professore.getName() %>
										<%} %>>
								</div>
							</div>



							<div class="form-group row">
								<div class="col-sm-2">Materie insegnate</div>
								<div class="col-sm-10">
									<div class="overflow-auto"
										style="max-width: 400px; max-height: 300px;" id="materie">
										<ul>
											<%ArrayList<Subject> materieDisponibili = dbS.getAllMaterie(); 
						    		for(Subject mat: materieDisponibili) {%>

											<li class="form-check">
												<!-- i nomi dei parametri per identificare se ogni singola materia è stata checkata sono i codici delle materie corrispondenti -->
												<input class="form-check-input" type="checkbox"
												id=<%=mat.getSubjcetcode() %>
												name=<%=mat.getSubjcetcode() %>
												<%if(professore != null) {
								    																															if(professore.getSubjects().contains(mat)) { %>
												checked
												<%} 
								    																														  }%>>
												<label class="form-check-label"
												for=<%=mat.getSubjcetcode() %>> <%=mat.getName() %>
											</label>
											</li>

											<% }%>

										</ul>
									</div>

								</div>
							</div>
							<div class="form-group row">
								<div class="col-sm-10">
									<%if(request.getParameter("id") != null) { %>
									<button type="submit" class="btn btn-primary">Modifica</button>
									<%}else{ %>
									<button type="submit" class="btn btn-primary">Registra</button>
									<%} %>
								</div>
							</div>
						</form>

					</div>
				</div>

			</div>
			<div class="col"></div>
		</div>
	</div>
	<%@include file="/jspf/footer.jspf"%>
</body>
</html>