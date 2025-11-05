<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="backend.classes.*"%>
<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="java.util.*"%>
<%@ page import="java.io.*"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione Sportelli e Professori</title>
<%@include file="/jspf/header.jspf"%>

<script>
  <%String fine;
			String inizio;

			//Get beginning and end date of week
			Calendar cal = Calendar.getInstance();
			cal.set(Calendar.HOUR_OF_DAY, 0);
			cal.clear(Calendar.MINUTE);
			cal.clear(Calendar.SECOND);
			cal.clear(Calendar.MILLISECOND);
			cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
			cal.add(Calendar.DAY_OF_WEEK, 1);
			inizio = Utils.getStringFromDate(cal.getTime());
			cal.add(Calendar.WEEK_OF_YEAR, 1);
			cal.add(Calendar.DAY_OF_WEEK, -1);
			cal.add(Calendar.MINUTE, -1);
			fine = Utils.getStringFromDate(cal.getTime());

			if (request.getParameter("date") != null) {
				String[] s = request.getParameter("date").split(" - ");
				inizio = s[0];
				fine = s[1];
			}

			IUtilService dbS = DBServiceFactory.getUtilService();%>
  
  
</script>
</head>
<body>

	<style>
.lrmargin {
	padding-left: 5%;
	padding-right: 5%;
}
</style>

	<script type="text/javascript">
	
	function generatePicker(){
		var picker = new Litepicker({ 
			element: document.getElementById('datePicker'),
			format: 'DD/MM/YYYY',
			lang: "it-IT",
			singleMode: false,
			autoApply: false,
			buttonText:{
				apply: 'Seleziona',
				cancel: 'Cancella',
				previousMonth: '<svg width="11" height="16" xmlns="http://www.w3.org/2000/svg"><path d="M7.919 0l2.748 2.667L5.333 8l5.334 5.333L7.919 16 0 8z" fill-rule="nonzero"></path></svg>',
				nextMonth: '<svg width="11" height="16" xmlns="http://www.w3.org/2000/svg"><path d="M2.748 16L0 13.333 5.333 8 0 2.667 2.748 0l7.919 8z" fill-rule="nonzero"></path></svg>'
			},
			startDate: '<%String[] s = inizio.split(" ");
			out.print(s[0].trim());%>',
			endDate: '<%String[] f = fine.split(" ");
			out.print(f[0].trim());%>',
						onSelect : function(date1, date2) {

							var inizio, fine;
							inizio = date1.getFullYear() + '-'
									+ ('0' + (date1.getMonth() + 1)).slice(-2)
									+ "-" + date1.getDate() + " 00:00";
							fine = date2.getFullYear() + '-'
									+ ('0' + (date2.getMonth() + 1)).slice(-2)
									+ "-" + date2.getDate() + " 23:59";
							console.log(inizio, fine);

						}
					});
		}
		function generateModProfList() {

			var xhttp = new XMLHttpRequest();

			xhttp.onload = function() {
				if (this.readyState == 4 && this.status == 200) {
					document.getElementById("mod-profs-modal-body").innerHTML = this.responseText;
				}
			};
			xhttp.open("GET", "mod-prof-list-modal.jsp", true);
			xhttp.send();

		}

		function generateDelProfList() {

			var xhttp = new XMLHttpRequest();

			xhttp.onload = function() {
				if (this.readyState == 4 && this.status == 200) {
					document.getElementById("del-profs-modal-body").innerHTML = this.responseText;
				}
			};
			xhttp.open("GET", "del-prof-list-modal.jsp", true);
			xhttp.send();

		}

		function generateSearch(forCSV) {
			var xhttp = new XMLHttpRequest();
			xhttp.onload = function() {
				if (this.readyState == 4 && this.status == 200) {
					document.getElementById("ricerca-modal-body").innerHTML = this.responseText;
					generatePicker();
				}
			};
			if(!forCSV) {
				xhttp.open("GET", "ricerca-modal.jsp", true);
			}
			else {
				xhttp.open("GET", "ricerca-modal.jsp?csvExport=true", true);
			}
			xhttp.send();
		}
	</script>

	<%@include file="menubar.jsp"%>
	<div class="container-fluid">
		<div class="row">
			<div class="col-md-6 lrmargin" name="courses">
				<h1>Sportelli</h1>
				<div class="container-fluid">
					<div class="row">
						<input type="button"
							class="btn btn-outline-primary btn-block btn-space-top-bottom"
							onclick="location.href='inserimentoCorso.jsp'" value="Inserisci" /><br>
						<input type="button"
							class="btn btn-outline-primary btn-block btn-space-top-bottom"
							onclick="generateSearch(false)" data-toggle="modal"
							data-target="#RicercaModal" value="Modifica / Elimina" /><br>
						<input type="button"
							class="btn btn-outline-primary btn-block btn-space-top-bottom"
							onclick="generateSearch(true)" data-toggle="modal"
							data-target="#RicercaModal" value="Esporta sportelli in CSV" /><br>
						<input type="button"
							class="btn btn-outline-primary btn-block btn-space-top-bottom"
							data-toggle="modal" data-target="#UploadCorsiModal"
							value="Importa sportelli da CSV" /><br>						
					</div>
				</div>
			</div>

			<div class="col-md-6 lrmargin" name="teachers">
				<h1>Professori</h1>
				<div class="container-fluid">
					<div class="row">
						<input type="button"
							class="btn btn-outline-primary btn-block btn-space-top-bottom"
							onclick="location.href='inserimentoProfessore.jsp'"
							value="Inserisci" /><br>
						<input type="button" class="btn btn-outline-primary btn-block btn-space-top-bottom"
							onclick="generateModProfList()" data-toggle="modal"
							data-target="#modifyProfsModal" value="Modifica" /><br>
						<input type="button" class="btn btn-outline-primary btn-block btn-space-top-bottom"
							onclick="generateDelProfList()" data-toggle="modal"
							data-target="#deleteProfsModal" value="Elimina" /><br>
						<input type="button" class="btn btn-outline-primary btn-block btn-space-top-bottom"
							onclick="location.href='elenco-docenti-csv.jsp'"  value="Esporta docenti in CSV" /><br>
						<input type="button"
							class="btn btn-outline-primary btn-block btn-space-top-bottom"
							data-toggle="modal" data-target="#UploadProfessoriModal"
							value="Importa professori da CSV" /><br>
						
						<!-- 
					
					<input type="button" class="btn btn-outline-primary btn-block btn-space-top-bottom" onclick="location.href='importaCSV.jsp'" value="importa CSV"/><br>
					<input type="button" class="btn btn-outline-primary btn-block btn-space-top-bottom" onclick="location.href='esportaCSV.jsp'" value="esporta CSV"/><br>
					<input type="button" class="btn btn-outline-primary btn-block btn-space-top-bottom" onclick="location.href='cancellaProfessoriSelezionati.jsp'" value="cancella più professori"/>	</div> -->
					</div>
				</div>
			</div>
		</div>
	</div>
	
	<!-- Modal Upload Sportelli -->
	<div class="modal fade" id="UploadCorsiModal" tabindex="-1" role="dialog" aria-labelledby="ModalLabel" aria-hidden="true">
	  <div class="modal-dialog" role="document">
	    <div class="modal-content">
	      <div class="modal-header">
	        <h5 class="modal-title" id="ModalLabel">Importazione sportelli</h5>
	        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
	          <span aria-hidden="true">&times;</span>
	        </button>
	      </div>
	      <div class="modal-body">
	        <form action="ImportaSportelliServlet" method="post" enctype="multipart/form-data">
	        
	          <p>
	          Per importare dati da foglio CSV:<br/>
	          <ul>
	         	 <li>Scaricare il modello al link sottostante</li>
	         	 <li>Compilare il modello inserendo dati opportuni nelle rispettive colonne</li>
	         	 <li>Caricare il file ottenuto</li>
	          </ul>
	          Nota: la prima riga del modello consiste nell'intestazione e non deve essere rimossa in quanto comprometterebbe l'integrità dei dati caricati. La seconda riga è a titolo di esempio e può essere liberamente modificata o rimossa.
	          </p>
			  <div class="form-group">
			    <a href="./templates/Template-Sportelli.csv" download>Scarica il template CSV</a>
			    
			  </div>
			  
			  
			  <div class="form-group">	    
		        <input type="file" name="file"/>
			  </div>
			  
			  <button type="submit" class="btn btn-primary">Importa</button>
			</form>
	      </div>
	      <div class="modal-footer">
	        <h6>Importa sportelli</h6>
	      </div>
	    </div>
	  </div>
	</div>
	<!-- Modal ends -->
	
	<!-- Modal Upload Sportelli -->
	<div class="modal fade" id="UploadProfessoriModal" tabindex="-1" role="dialog" aria-labelledby="ModalLabel" aria-hidden="true">
	  <div class="modal-dialog" role="document">
	    <div class="modal-content">
	      <div class="modal-header">
	        <h5 class="modal-title" id="ModalLabel">Importazione professori</h5>
	        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
	          <span aria-hidden="true">&times;</span>
	        </button>
	      </div>
	      <div class="modal-body">
	        <form action="ImportaProfessoriServlet" method="post" enctype="multipart/form-data">
	        
	          <p>
	          Per importare dati da foglio CSV:<br/>
	          <ul>
	         	 <li>Scaricare il modello al link sottostante</li>
	         	 <li>Compilare il modello inserendo dati opportuni nelle rispettive colonne</li>
	         	 <li>Caricare il file ottenuto</li>
	          </ul>
	          Nota: la prima riga del modello consiste nell'intestazione e non deve essere rimossa in quanto comprometterebbe l'integrità dei dati caricati. La seconda riga è a titolo di esempio e può essere liberamente modificata o rimossa.
	          </p>
			  <div class="form-group">
			    <a href="./templates/Template-Professori.csv" download>Scarica il template CSV</a>
			  </div>
			  
			  
			  <div class="form-group">	    
		        <input type="file" name="file"/>
			  </div>
			  
			  <button type="submit" class="btn btn-primary">Importa</button>
			</form>
	      </div>
	      <div class="modal-footer">
	        <h6>Importa professori</h6>
	      </div>
	    </div>
	  </div>
	</div>
	<!-- Modal ends -->

	<!-- Modal Mod Prof -->
	<div class="modal fade" id="modifyProfsModal" tabindex="-1"
		role="dialog" aria-labelledby="ModificaProfessori" aria-hidden="true"
		data-backdrop="static" data-keyboard="false">
		<div class="modal-dialog modal-dialog-centered modal-lg"
			role="document">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title">Modifica Professori</h5>
					<button type="button" class="close" data-dismiss="modal"
						aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
				</div>
				<div class="modal-body scrollable-panel" id="mod-profs-modal-body">
					<h3>
						<img alt="Loading" src="./Images/Loading.gif" height="32"
							width="32">&nbsp;&nbsp;Caricamento
					</h3>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-dismiss="modal">Chiudi</button>
				</div>
			</div>
		</div>
	</div>
	<!-- Modal end -->

	<!-- Modal Del Prof -->
	<div class="modal fade" id="deleteProfsModal" tabindex="-1"
		role="dialog" aria-labelledby="ModificaProfessori" aria-hidden="true"
		data-backdrop="static" data-keyboard="false">
		<div class="modal-dialog modal-dialog-centered modal-lg"
			role="document">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title">Elimina Professori</h5>
					<button type="button" class="close" data-dismiss="modal"
						aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
				</div>
				<form action="EliminaProfessoriServlet">
					<div class="modal-body scrollable-panel" id="del-profs-modal-body">
						<h3>
							<img alt="Loading" src="./Images/Loading.gif" height="32"
								width="32">&nbsp;&nbsp;Caricamento
						</h3>
					</div>
					<div class="modal-footer">
						<button type="submit" class="btn btn-primary">Elimina
							selezionati</button>
						<button type="button" class="btn btn-secondary"
							data-dismiss="modal">Chiudi</button>
					</div>
				</form>
			</div>
		</div>
	</div>
	<!-- Modal end -->

	<!-- Modal Ric Sportelli -->
	<div class="modal fade" id="RicercaModal" tabindex="-1" role="dialog"
		aria-labelledby="RicercaModalTitle" aria-hidden="true">
		<div class="modal-dialog" role="document">
			<form action="RicercaServlet">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title" id="RicercaModalTitle">Ricerca
							Sportello</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body" id="ricerca-modal-body">
						<h3>
							<img alt="Loading" src="./Images/Loading.gif" height="32"
								width="32">&nbsp;&nbsp;Caricamento
						</h3>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-primary" data-dismiss="modal">Annulla</button>
						<button type="submit" class="btn btn-primary" value="Submit">
							Ricerca</button>
					</div>
				</div>
			</form>

		</div>
	</div>
	<!-- Modal end -->

	<%@include file="/jspf/footer.jspf"%>
</body>
</html>