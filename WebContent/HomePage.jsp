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
<title>Pagina Home</title>
<%@include file="jspf/header.jspf"%>
<%@include file="jspf/footer.jspf"%>
<%@include file="jspf/calendario-includes.jspf"%>


<style>
.calendar-padding {
	padding-top: 10px;
	padding-bottom: 20px;
	padding-right: 50px;
	padding-left: 50px;
}

.fc button {
	border: none;
	box-shadow: none;
}

#calendar {
	margin: 0 auto;
	width: 100%;
	background-color: #FFFFFF;
	border-radius: 6px;
}

.fc-agendaWeek-view tr {
	height: 55px;
}

</style>
<%-- 
			<%IUtilService dbS = DBServiceFactory.getUtilService();%>
 --%>
</head>

<body>
	<jsp:include page="navbar-home.jsp"></jsp:include>

	<div class="wrap-band">
		<div class="left"></div>
		<div class="right"></div>
		<div class="center-band" style="padding-bottom: 125px;">
			<img src="./Images/sportello.jpg" style="width: 100%; height: auto;">
			<div class="container-fluid"
				style="text-align: center; padding-top: 20px; padding-bottom: 20px;">
				<div class="container" style="align-content: center;">
						<img src="Images/logo-full.png" width="80%" height=auto style="margin-left: auto; margin-right: auto; display: block;">
					</div>
				</div>
			<div class="container-fluid">
				<div class="row" style="paddign-left: 2%; paddign-right: 2%;">
					<div class="col-xl-6">
						<h1 style="margin-bottom: 15px;">
							<strong><i>Regolamento</i></strong>
						</h1>
						<p>Attenzione: lo sportello sar&#224; effettuato solo se si
							raggiungono 2 iscritti per ogni argomento. Si consiglia pertanto
							di non fare l&#8217;iscrizione singola, ma di accordarsi con i
							compagni.</p>
						<p>Gli studenti che desiderano usufruire dello sportello
							didattico sono invitati ad osservare le modalit&#224 di seguito
							indicate:</p>
						<ul>
							<li>la prenotazione allo sportello &#233; obbligatoria e
								deve essere effettuata entro le ore 11.00 dei 2 giorni
								precedenti la data della lezione che intendono frequentare (per
								il luned&#237; entro le ore 11.00 del venerd&#237;);</li>
							<li>per prenotarsi gli alunni dovranno loggarsi utilizzando
								il proprio numero di badge e selezionare il corso desiderato
								tramite il calendario o la ricerca, quindi indicare
								sinteticamente l&#8217;argomento che intendono recuperare (o
								selezionarne uno fra quelli esistenti)</li>
							<li>per ogni ora di recupero l&#8217;insegnante potr&#224;
								seguire al massimo 2 gruppi di lavoro costituiti in base
								all&#8217;argomento da recuperare ed ogni gruppo potr&#224;
								essere costituito al massimo da 5 o 6 alunni;</li>
							<li>nel caso in cui gli alunni prenotati siano
								impossibilitati a frequentare lo sportello richiesto &#233;
								necessario che cancellino la loro prenotazione usando
								l&#8217;apposita funzionalit&#224; di disiscrizione dal corso;</li>
							<li>la lezione non si attiva se non si raggiungono almeno
								due studenti per ogni singolo argomento; ogni studente
								dovr&#224; verificare con l&#8217;insegnante il giorno dello
								sportello l&#8217;effettivo svolgimento dello stesso.</li>
							<li>trascorso il termine consentito per la cancellazione,
								l&#8217;alunno che, per gravi motivi, é impossibilitato a
								partecipare allo sportello deve preventivamente avvisare
								l&#8217;insegnante. Diversamente l&#8217;assenza sar&#224;
								considerata ingiustificata;</li>
							<li>gli alunni dovranno presentarsi allo sportello muniti di
								tutto il materiale occorrente (libro, quaderno, appunti&#8230;);</li>
							<li>l'indirizzo ip di chi effettua l'iscrizione ai corsi
								viene loggato per prevenire utilizzi impropri della piattaforma.</li>
							<%--bugia! --%>
						</ul>
					</div>
					<div class="col-xl-6">
					<h1 style="text-align: center; margin-bottom: 30px;"><strong><i>Prenotazione sportello didattico/corsi di recupero</strong></i></h1>			
						<!-- data e ora attuali -->
						<div style="text-align: center; padding-top: 10px;"center">
							<span
								style="color: #003366; padding: 4px; font-size: 30px; font-weight: bold' font-family: Georgia;"><script
									type="text/JavaScript">
									var mydate = new Date()
									var year = mydate.getYear()
									if (year < 1000)
										year += 1900
									var day = mydate.getDay()
									var month = mydate.getMonth()
									var daym = mydate.getDate()
									if (daym < 10)
										daym = "0" + daym
									var dayarray = new Array("Domenica ",
											"Luned&#236; ", "Marted&#236; ",
											"Mercoled&#236; ", "Gioved&#236; ",
											"Venerd&#236; ", "Sabato ")
									var montharray = new Array("/ 01 /",
											"/ 02 /", " / 03 /", " / 04 /",
											"/ 05 /", "/ 06 /", "/ 07 /",
											"/ 08 /", "/ 09 /", "/ 10 /",
											"/ 11 /", "/ 12 /")
									document.write(dayarray[day] + " " + daym
											+ " " + montharray[month] + " "
											+ year)
								</script></span>
							<script>
								document.write();
								var clockid = new Array()
								var clockidoutside = new Array()
								var i_clock = -1
								var thistime = new Date()
								var hours = thistime.getHours()
								var minutes = thistime.getMinutes()
								var seconds = thistime.getSeconds()
								if (eval(hours) < 10) {
									hours = "0" + hours
								}
								if (eval(minutes) < 10) {
									minutes = "0" + minutes
								}
								if (seconds < 10) {
									seconds = "0" + seconds
								}
								var thistime = hours + ":" + minutes + ":"
										+ seconds

								function orologio() {
									i_clock++
									if (document.all || document.getElementById
											|| document.layers) {
										clockid[i_clock] = "clock" + i_clock
										document
												.write("<span id='"+clockid[i_clock]+"' style='position:relative'>"
														+ thistime + "</span>")
									}
								}
								function clockon() {
									thistime = new Date()
									hours = thistime.getHours()
									minutes = thistime.getMinutes()
									seconds = thistime.getSeconds()
									if (eval(hours) < 10) {
										hours = "0" + hours
									}
									if (eval(minutes) < 10) {
										minutes = "0" + minutes
									}
									if (seconds < 10) {
										seconds = "0" + seconds
									}
									thistime = hours + ":" + minutes + ":"
											+ seconds

									if (document.all) {
										for (i = 0; i <= clockid.length - 1; i++) {
											var thisclock = eval(clockid[i])
											thisclock.innerHTML = thistime
										}
									}

									if (document.getElementById) {
										for (i = 0; i <= clockid.length - 1; i++) {
											document.getElementById(clockid[i]).innerHTML = thistime
										}
									}
									var timer = setTimeout("clockon()", 1000)
								}
								window.onload = clockon
							</script>
							<span
								style="color: #003366; padding: 4px; font-size: 30px; font-weight: bold' font-family: Georgia; align-text: center">
								<br> ore
							</span> <span
								style="color: #003366; padding: 4px; font-size: 30px; font-weight: bold' font-family: Georgia; align-text: center">
								<script>
									orologio()
								</script>
							</span>
						</div>
						<jsp:include page="calendarioHome.jsp"></jsp:include>
						<div id="calendar" class="calendar-padding"></div>
					</div>
				</div>
			</div>
			<jsp:include page="final-footer.jsp"></jsp:include>
		</div>
	</div>


</body>
</html>