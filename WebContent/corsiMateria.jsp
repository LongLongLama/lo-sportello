<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.classes.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="java.util.*"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>

<meta charset="ISO-8859-1">
<title>Corsi Materia</title>
<%@include file="/jspf/header.jspf"%>

<%

String fine;
String inizio;
int materia = Integer.parseInt(request.getParameter("id"));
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
	
	if(request.getParameter("date")!=null){
		String[] s = request.getParameter("date").split(" - ");
		inizio = s[0];
		fine = s[1];
	}
		
		IUtilService dbS = DBServiceFactory.getUtilService();
%>
<script>
function start(dInizio, dFine, materia) {
	generateCoursesList(dInizio, dFine, materia);
	
}

function makeMailModal(sID) {

	var xhttp = new XMLHttpRequest();

	xhttp.onload = function() {
		if (this.readyState == 4 && this.status == 200) {
			document.getElementById("send-mail-modal-body").innerHTML = this.responseText;
		}
	};
	xhttp.open("GET", "add-mail-modal.jsp?id=" + sID, true);
	xhttp.send();

}

function generateCoursesList(inizio, fine, materia) {
	

	var xhttp = new XMLHttpRequest();

	xhttp.onload = function() {
		if (this.readyState == 4 && this.status == 200) {
			document.getElementById("courses-scroll-pane").innerHTML = this.responseText;
			console.log('stoppati');
			showDatePicker();
		}
	};
	xhttp.open("GET", "allWeekSub.jsp?inizio=" + inizio + "&fine="
			+ fine + "&materia=" +materia, true);
	//history.pushState(window.location.href,"","?date=" + inizio + " - " + fine);
	xhttp.send();

}

function replaceWithLoading(id) {
	var container = document.getElementById(id);
	container.innerHTML = "<h3><img alt='Loading' src='./Images/Loading.gif' height='32' width='32'>&nbsp;&nbsp;Caricamento</h3>"

}

function showDatePicker(){
	document.getElementById('pickerContainer').setAttribute("style", "visibility: visible;");
}

function hideDatePicker(){
	document.getElementById('pickerContainer').setAttribute("style", "visibility: hidden;");
}

</script>
	
</head>

<body onload="start('<%=inizio%>','<%=fine%>','<%=materia%>')">

<%if (session.getAttribute("Admin") != null){
	%>
	<%@include file="menubar.jsp"%>
	<%} else{%>	
		<%@include file="navbar-home.jsp"%>		
<%} %>
	
	

	<div class="container-fluid" id="sportAndDesk">
	
		<h1> Sportelli della materia: <%= dbS.getMateria(materia).getName() %></h1>
		<br/>
		<br/>
	
		<div class="row">
		
			<div class="col-md-9 left-space" name="courses">
				
				<div class="scrollable-panel accordion" id="courses-scroll-pane">
					<h3>
						<img alt="Loading" src="./Images/Loading.gif" height="32"
							width="32">&nbsp;&nbsp;Caricamento
					</h3>
				</div>
				<div id="pickerContainer"  style="visibility: hidden;">
					<br>
					<div class="input-group mx-1">
						<div class="input-group-prepend">
							<span class="input-group-text" id="inputGroup-sizing-sm">Intervallo
								selezionato</span>
						</div>
						<input type="text" class="form-control" id="datePicker"
							aria-describedby="inputGroup-sizing-sm">
					</div>

				</div>
			</div>
			
		</div>
	</div>

	<!-- Modal send mail-->
	<div class="modal fade" id="sendMailModal" tabindex="-1" role="dialog"
		aria-labelledby="exampleModalLabel" aria-hidden="true"
		data-backdrop="static" data-keyboard="false">
		<div class="modal-dialog modal-dialog-centered modal-lg"
			role="document">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title">Mail</h5>
					<button type="button" class="close" data-dismiss="modal"
						aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
				</div>
				<form action="sendMail.jsp">
					<div class="modal-body" id="send-mail-modal-body">
						<h3>
							<img alt="Loading" src="./Images/Loading.gif" height="32"
								width="32">&nbsp;&nbsp;Caricamento
						</h3>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-dismiss="modal">Close</button>
						<button type="submit" class="btn btn-primary">Send</button>
					</div>
				</form>
			</div>
		</div>
	</div>
	<!-- Modal -->

	

	<%@include file="/jspf/footer.jspf"%>
	<script type="text/javascript">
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
		onSelect: function(date1, date2) {
			replaceWithLoading('courses-scroll-pane');
			hideDatePicker();
			var inizio, fine;
			inizio = date1.getFullYear() + '-' + ('0'+(date1.getMonth()+1)).slice(-2) + "-" + date1.getDate() + " 00:00";
			fine = date2.getFullYear() + '-' + ('0'+(date2.getMonth()+1)).slice(-2) + "-" + date2.getDate() + " 23:59";
			console.log(inizio, fine);
			generateCoursesList(inizio, fine, <%=materia%>);
		}
		});
	

	
	$('#sendMailModal').on('hidden.bs.modal', function (e) {
		console.log('sendMailModal dismissed');
		replaceWithLoading('send-mail-modal-body')
	});
	</script>
	<jsp:include page="final-footer.jsp"></jsp:include>
</body>

</html>