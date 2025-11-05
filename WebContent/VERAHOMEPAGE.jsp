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
<%@include file="jspf/header.jspf" %>
<%@include file="jspf/footer.jspf" %>
<%@include file="jspf/calendario-includes.jspf" %>
		
		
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
				width: 35%;
				
				background-color: #FFFFFF;
				border-radius: 6px;
				
			}
			.header {
  			background-color: #F1F1F1;
  			text-align: center;
  			padding: 20px;
					}
			
			
			.fc-agendaWeek-view tr {
			    height: 20px;
			}
			/* Style the footer */
footer {
  background-color: #2196f3;
  padding: 10px;
  text-align: center;
  color: white;
}
.images
{
margin:auto;
display:block;
   height: auto; 
   max-width: 100%;
}
.testo{
height: 50%;
width : 50%;
overflow: hidden;
text-overflow: clip;


}
.dataeora{
height: 50%;
float: right;

}
.container{
height: 100%;
width : 100%;
display: flex;
}
.right {
  position: absolute;
  top: 1000px;
  right: 150px;
  width: 300xp;
  border: 3px solid #73AD21;
  padding: 10px;
  
  
}

	
		</style>
<script>
  <%

  String fine;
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
  	
  	if(request.getParameter("date")!=null){
  		String[] s = request.getParameter("date").split(" - ");
  		inizio = s[0];
  		fine = s[1];
  	}
  		
  		IUtilService dbS = DBServiceFactory.getUtilService();
  %>
  
  
</script>
</head>

<body>
	<div class="header" id ="title" style=" text-align: center; ">
	 <strong><h1>Liceo Scientifico e Classico Statale Cuneo &#8211; Prenotazione sportello didattico/corsi di recupero<h1></h1></strong> 
	</div>
	<div class ="images">
	<div id="carouselExampleSlidesOnly" class="carousel slide" data-ride="carousel">
  <div class="carousel-inner">
    <div class="carousel-item active">
        <img src="./Images/Home3.jpg" class="d-block w-100" alt="...">
    </div>
    <div class="carousel-item">
      <img src="./Images/Home3.jpg" class="d-block w-100" alt="...">
    </div>
    <div class="carousel-item">
      <img src="./Images/Home3.jpg" class="d-block w-100" alt="...">
    </div>
  </div>
</div>
	</div>


	
	<jsp:include page="navbar-home.jsp"></jsp:include>

	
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
		onSelect: function(date1, date2) {

			
			var inizio, fine;
			inizio = date1.getFullYear() + '-' + ('0'+(date1.getMonth()+1)).slice(-2) + "-" + date1.getDate() + " 00:00";
			fine = date2.getFullYear() + '-' + ('0'+(date2.getMonth()+1)).slice(-2) + "-" + date2.getDate() + " 23:59";
			console.log(inizio, fine);
			
		}
		});
	}

	</script>
 
<!-- <div class="wrap-band">
<div class="left"></div>
<div class="right"></div>
<div class="center-band">  -->

<div class="container" style="background: yellow;">

	<div class="testo" style="background: green;">
	<div style="left : 200px;">

    <h1><strong> Regolamento</strong></h1>
    <p>Attenzione: lo sportello sar&#224; effettuato solo se si raggiungono 2 iscritti per ogni argomento. Si consiglia pertanto di non fare l&#8217;iscrizione 	singola, ma di accordarsi con i compagni.</p>
  	<p>  Gli studenti che desiderano usufruire dello sportello didattico sono  invitati ad osservare le modalit&#224 di seguito indicate:</p>
    <ul>
	<li>la prenotazione allo sportello &#233; obbligatoria e deve essere effettuata entro le ore 11.00 dei 2 giorni precedenti la data della lezione che intendono frequentare (per il luned&#237; entro le ore 11.00 del venerd&#237;);</li>
    <li>per prenotarsi gli alunni dovranno selezionare la materia dal men&#249; sovrastante, quindi scegliere il corso desiderato, indicando sinteticamente l&#8217;argomento che intendono recuperare seguito dall&#8217;elenco dei nominativi: cognome nome (classe);</li>
    <li>per ogni ora di recupero l&#8217;insegnante potr&#224; seguire al massimo 2 gruppi di lavoro costituiti in base all&#8217;argomento da recuperare ed ogni gruppo potr&#224; essere costituito al massimo da 5 o 6 alunni;</li>
    <li>nel caso in cui gli alunni prenotati siano impossibilitati a frequentare lo sportello richiesto &#233; necessario che cancellino la loro prenotazione inserendo al posto dell&#8217;argomento la scritta Cancellazione seguita dall&#8217;elenco dei nominativi: cognome nome (classe) che si desiderano cancellare;</li>
    <li>la lezione non si attiva se non si raggiungono almeno due studenti per ogni singolo argomento; ogni studente dovr&#224; verificare con l&#8217;insegnante il giorno dello sportello l&#8217;effettivo svolgimento dello stesso.</li>
     <li>Trascorso il termine consentito per la cancellazione, l&#8217;alunno che, per gravi motivi, eminuscola con accento acuto impossibilitato a partecipare allo sportello deve preventivamente avvisare l&#8217;insegnante. Diversamente l&#8217;assenza sar&#224; considerata ingiustificata;</li>
      <li>gli alunni dovranno presentarsi allo sportello muniti di tutto il materiale occorrente (libro, quaderno, appunti&#8230;).</li>
    </ul>
    
	</div>
	</div>
	
	<div class ="right" style="background: red;">
	<!-- come si fa a spostarlo ??? e metterlo responsive e a sinistra -->	
 	<div class="style" aling ="right" style=" max-width: 100%; height: auto;">
 	  <div class="container-fluid"  style="padding-top: 20px;">
				<jsp:include page="calendarioHome.jsp"></jsp:include>
				<div id="calendar" class="calendar-padding">
				
				</div>
			</div>
 	</div>
 	<!-- data e ora attuali -->   
<div style="text-align:right;padding-top: 100px; " >
<span style="color:blue; padding:4px; font-size : 20px; font-weight:bold' font-family: Georgia;"><script type="text/JavaScript">
var mydate=new Date()
var year=mydate.getYear()
if (year <1000)
year+=1900
var day=mydate.getDay()
var month=mydate.getMonth()
var daym=mydate.getDate()
if (daym<10)
daym="0"+daym
var dayarray=new Array("Domenica ","Luned&#236; ","Marted&#236; ","Mercoled&#236; ","Gioved&#236; ","Venerd&#236; ","Sabato ")
var montharray=new Array("/ 01 /","/ 02 /"," / 03 /"," / 04 /","/ 05 /","/ 06 /","/ 07 /","/ 08 /","/ 09 /","/ 10 /","/ 11 /","/ 12 /")
document.write(dayarray[day]+" "+daym+" "+montharray[month]+" "+year)
</script></span> 
<script>
document.write();
var clockid=new Array()
var clockidoutside=new Array()
var i_clock=-1
var thistime= new Date()
var hours=thistime.getHours()
var minutes=thistime.getMinutes()
var seconds=thistime.getSeconds()
if (eval(hours) <10) {hours="0"+hours}
if (eval(minutes) < 10) {minutes="0"+minutes}
if (seconds < 10) {seconds="0"+seconds}
var thistime = hours+":"+minutes+":"+seconds
       
function orologio() {
        i_clock++
        if (document.all || document.getElementById || document.layers) {
                clockid[i_clock]="clock"+i_clock
                document.write("<span id='"+clockid[i_clock]+"' style='position:relative'>"+thistime+"</span>")
        }
} 
function clockon() {
        thistime= new Date()
        hours=thistime.getHours()
        minutes=thistime.getMinutes()
        seconds=thistime.getSeconds()
        if (eval(hours) <10) {hours="0"+hours}
        if (eval(minutes) < 10) {minutes="0"+minutes}
        if (seconds < 10) {seconds="0"+seconds}
        thistime = hours+":"+minutes+":"+seconds
               
        if (document.all) {
                for (i=0;i<=clockid.length-1;i++) {
                        var thisclock=eval(clockid[i])
                        thisclock.innerHTML=thistime
                }
        }
       
        if (document.getElementById) {
                for (i=0;i<=clockid.length-1;i++) {
                        document.getElementById(clockid[i]).innerHTML=thistime
                }
        }
        var timer=setTimeout("clockon()",1000)
}
window.onload=clockon
</script>
<span style="color:#191919; padding:4px; font-size : 20px; font-weight:bold' font-family: Georgia;"> ore </span>
<span style="color:#003366; padding:4px; font-size : 20px; font-weight:bold' font-family: Georgia;">
<script>orologio()</script></span>
</div>
 	
	</div>
</div>

<footer>
  <p>Liceo Scientifico e Classico Statale Cuneo Prenotazione sportello didattico/corsi di recupero </p>
</footer>		
			
			
			
 
</div>
</div>
</body>
</html>