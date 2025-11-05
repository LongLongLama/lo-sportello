<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page import="backend.DBservice.*" %>
<%@ page import="backend.classes.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Professore</title>
<%@include file="/jspf/header.jspf"%>
</head>
<body>
	<%@include file="menubar.jsp"%>

	<div class="container">
		<div>
		<h1><%
		IUtilService dbS = DBServiceFactory.getUtilService();
		Professor p = dbS.getProfessore(Integer.parseInt(request.getParameter("id")));
		String st = "";
		out.print(p.getSurname()+" "+p.getName()+" (");
		for(Subject s: p.getSubjects()){
			st+=(s.getName()+", ");
		}
		out.print(st.substring(0, st.length()-2)+")");
		%></h1>
		<br>
		<h2>Corsi</h2>
				<div class="scrollable-panel accordion" id="accordionExample">

					<%	
					for (int i = 0; i < 20; i++) {
					%>
					<tr>
						<td><jsp:include page="coursesTableRow.jsp">
								<jsp:param name="counter" value="<%=i%>" />
								<jsp:param value="s" name="prof"/>
							</jsp:include></td>
					</tr>
					<%
						}
					%>
				</div>
		</div>
	
	</div>
	
	<!-- Modal -->
<div class="modal fade" id="sendMail" tabindex="-1" role="dialog"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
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
				<div class="modal-body">
				<div>
					<label>Send to: (if all unchecked send to everybody)</label><br>
					<%for(int j=0;j<5;j++){%>
					<div class="form-check form-check-inline">
  						<%out.write("<input class=\"form-check-input\" type=\"checkbox\" name=\"selected\" id=\"inlineCheckbox"+j+"\" value=\"Student"+j+"\">"); %>
  						<%out.write("<label class=\"form-check-label\" for=\"inlineCheckbox"+j+"\">"+"Student "+j+"</label>"); %>
					</div>
						
						
					<%}%>
				</div>
					<label for="message-text" class="col-form-label">Object:</label>
					<input type="text" class="form-control" id="mailObject" name="mailObject">
					<label for="message-text" class="col-form-label">Text:</label>
					<textarea class="form-control" id="mailBody" rows="10" name="mailBody"></textarea>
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
	<jsp:include page="final-footer.jsp"></jsp:include>
</body>
</html>