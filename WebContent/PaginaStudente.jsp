<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="backend.classes.*"%>
<%@ page import="backend.DBservice.*"%>
<%@ page import="java.util.*"%>

<!doctype html>
<html lang="en">
<head>
<!-- Required meta tags -->
<meta charset="utf-8">
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no">
<!-- Bootstrap CSS -->
<%@include file="/jspf/header.jspf"%>
<%@include file="jspf/footer.jspf"%>
<title>Pagina Studente</title>


</head>
<body>
	<%
		IStudenteService iss = DBServiceFactory.getStudenteService();
		Student stud = (Student) session.getAttribute("nrBadge");
		if (stud != null) {
			//session.setAttribute("loggedStudent", s);
	%>

	<jsp:include page="navbar-home.jsp"></jsp:include>


	<div class="container-fluid">
		<div class="row">
			<div class="col"></div>
			<div class="col-10">
				<h1><%=stud.getName() + " " + stud.getSurname()%></h1>
				<h2>Iscrizioni attive</h2>
				<div class="scrollable-panel accordion" id="accordionExample">
					<%
						int i = 0;
							ArrayList<SchoolDesk> lista = iss.getIscrizioni(stud.getId());
							if (lista.size() >= 1) {
								 Calendar calendar = Calendar.getInstance();
							        Date currentDate = calendar.getTime();
								for (SchoolDesk sportello : lista) {
									if(currentDate.after(sportello.getStartdate().getTime())){
									}else{
									request.setAttribute("sportello", sportello);
					%>
					<tr>
						<td><jsp:include page="tabellaCorsiStudente.jsp">
								<jsp:param name="counter" value="<%=i%>" />
							</jsp:include></td>
					</tr>
					<%
						i++;
								}
									}
							} else {
					%>
					<h5>Non sei iscritto ad alcuno sportello!</h5>
					<%
						}
					%>
				</div>
			</div>
			<div class="col"></div>
		</div>
	</div>
	<%
		} else {
			response.sendRedirect("LoginStudent.jsp");
		}
	%>

	
</body>
</html>