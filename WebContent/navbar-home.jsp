<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@page import="backend.classes.*"%>
<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="java.util.*"%>
<%@ page import="java.io.*"%>

<script type="text/javascript">

function fillSearchModal() {

	var xhttp = new XMLHttpRequest();
	xhttp.onload = function() {
		if (this.readyState == 4 && this.status == 200) {
			document.getElementById("ricerca-modal-body").innerHTML = this.responseText;
			generatePicker();
		}
	};

	xhttp.open("GET", "ricerca-modal.jsp", true);
	xhttp.send();

}


<%String fineNav;
			String inizioNav;

			//Get beginning and end date of week
			Calendar calNav = Calendar.getInstance();
			calNav.set(Calendar.HOUR_OF_DAY, 0);
			calNav.clear(Calendar.MINUTE);
			calNav.clear(Calendar.SECOND);
			calNav.clear(Calendar.MILLISECOND);
			calNav.set(Calendar.DAY_OF_WEEK, calNav.getFirstDayOfWeek());
			calNav.add(Calendar.DAY_OF_WEEK, 1);
			inizioNav = Utils.getStringFromDate(calNav.getTime());
			calNav.add(Calendar.WEEK_OF_YEAR, 1);
			calNav.add(Calendar.DAY_OF_WEEK, -1);
			calNav.add(Calendar.MINUTE, -1);
			fineNav = Utils.getStringFromDate(calNav.getTime());

			if (request.getParameter("date") != null) {
				String[] s = request.getParameter("date").split(" - ");
				inizioNav = s[0];
				fineNav = s[1];
			}

			%>
</script>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary sticky-top">
	<a class="navbar-brand" href="HomePage.jsp"><img
		src="./Images/logo-navbar.png" width=auto height="30"></a>
	<button class="navbar-toggler" type="button" data-toggle="collapse"
		data-target="#navbarSupportedContent"
		aria-controls="navbarSupportedContent" aria-expanded="false"
		aria-label="Toggle navigation">
		<span class="navbar-toggler-icon"></span>
	</button>

	<div class="collapse navbar-collapse" id="navbarSupportedContent">
		<ul class="navbar-nav mr-auto">
		<li class="nav-item active"><a class="nav-link"
				href="HomePage.jsp">Home</a></li>
			<li class="nav-item active"><a class="nav-link"
				href="calendarioCorsi.jsp">Calendario</a></li>
			<%
				if (session.getAttribute("nrBadge") == null && session.getAttribute("Admin") == null) {
			%>
			<li class="nav-item dropdown active"><a
				class="nav-link dropdown-toggle" href="#" id="navbarDropdown"
				role="button" data-toggle="dropdown" aria-haspopup="true"
				aria-expanded="false"> Esegui l'accesso </a>
				<div class="dropdown-menu" aria-labelledby="navbarDropdown">
					<a class="dropdown-item" href="LoginStudent.jsp">Accesso
						Studenti</a> <a class="dropdown-item" href="LoginAmministratore.jsp">Accesso
						Amministratore</a></li>
			<%
				}
			%>

			<li>
				<button type="button" class="btn btn-primary" data-toggle="modal"
					data-target="#RicercaModal" onclick="fillSearchModal()">Ricerca
					corsi</button>
			</li>




		</ul>

		<ul class="navbar-nav ml-md-auto">
			<%
				if (session.getAttribute("nrBadge") != null) {
			%>
			<li><a type="button" class="btn btn-primary"
				href="PaginaStudente.jsp"> Le mie iscrizioni</a></li>

			<%
				}
			%>

			<%
				if (session.getAttribute("Admin") != null) {
			%>
			<li><a type="button" class="btn btn-primary"
				href="amministratoreHomepage.jsp"> Pannello di controllo</a></li>
			<%
				}
			%>

			<%
				if (session.getAttribute("Admin") != null || session.getAttribute("nrBadge") != null) {
			%>
			<li><a type="button" class="btn btn-primary" href="Logout.jsp">
					Log out</a></li>

			<%
				}
			%>
		</ul>

	</div>



</nav>

<%
	DBServiceFactory database = new DBServiceFactory();
%>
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
					<button type="button" class="btn btn-primary" data-dismiss="modal">
						Annulla</button>
					<button type="submit" class="btn btn-primary" value="Submit">
						Ricerca</button>
				</div>
			</div>
		</form>

	</div>
</div>
<script>
	fillSearchModal();
	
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
		startDate: '<%String[] s = inizioNav.split(" ");
			out.print(s[0].trim());%>',
		endDate: '<%String[] f = fineNav.split(" ");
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
</script>
