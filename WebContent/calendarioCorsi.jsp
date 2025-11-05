<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Calendario corsi</title>

<!-- fare in maniera di inserire anche le altre jspf, vedere quali import si ripetono e sistemare le referenze con quello dei file nel context root (guardare stessa versione di bootstrap) -->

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
</head>
<body>

	<script type="text/javascript">
	
	<%if(request.getParameter("month") != null) {
		String[] data = request.getParameter("month").split("-");%>
		
		var month = <%=Integer.parseInt(data[0])%>
		var year = <%=Integer.parseInt(data[1])%>
		
	<%}
	else {
	%>
		var month = null;
		var year = null;
	<%}%>
	
	function nextMonth() {
		
		if(month == null || year == null) {
			var today = new Date();
			month = today.getMonth();
			year = today.getFullYear();
		}
		
		//incremento mese
		month = month + 1;
		if(month > 11) {
			month = 1;
			year = year + 1;
		}
		
		
        location.href = "calendarioCorsi.jsp?month=" + month + "-" + year;
	
	}
	
	function prevMonth() {
		
		if(month == null || year == null) {
			var today = new Date();
			month = today.getMonth();
			year = today.getFullYear();
		}
		
		//decremento mese
		month = month - 1;
		if(month < 0) {
			month = 12;
			year = year - 1;
		}
		
		
		location.href = "calendarioCorsi.jsp?month=" + month + "-" + year;
	}
	
	function today() {
		location.href="calendarioCorsi.jsp";
	}
	</script>

	<jsp:include page="navbar-home.jsp"></jsp:include>



	<div class="container-fluid" style="padding-top: 20px;">
		<jsp:include page="calendario.jsp"></jsp:include>
		<div id="calendar" class="calendar-padding"></div>
	</div>
	<jsp:include page="final-footer.jsp"></jsp:include>
</body>
</html>