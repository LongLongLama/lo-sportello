<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="backend.classes.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="backend.DBservice.*"%>
<%@ page import="java.util.*"%>

<%
	SchoolDesk s = (SchoolDesk) request.getAttribute("sportello");
	IUtilService dbS = DBServiceFactory.getUtilService();
	String c = request.getParameter("counter");
%>

<div class="card" id="card<%=c%>">
	<div class="card-header" id="heading<%=c%>">
		<div class="row">
			<div class="col-md-5">
				<h5>
				<%if(!s.getState().equals("attivo")) { %>
				<span class="badge badge-danger badge-primary"><h5>
				<%} %>
				
				  <%=s.getTitolo().replace("_"," ").replace(";",": ")%>
				<%if(!s.getState().equals("attivo")) { %>
				</h5></span>
				<%} %>
				
				<br/>
				
					<br> <a
						href="./ProfessoreHome.jsp?id=<%=s.getProfessor().getCodeProfessor()%>"><%=s.getProfessor().getSurname() + " " + s.getProfessor().getName()%></a>
				</h5>
			</div>
			<div class="col-md-4"><%=Utils.getStringFromDate2(s.getStartdate().getTime())%></div>
			<div class="col-md-3">
				<button class="btn btn-primary my-2 my-lg-0 btn-lg btn-block"
					type="button" data-toggle="collapse" data-target="#collapse<%=c%>"
					aria-expanded="true" aria-controls="collapseOne">Espandi</button>
			</div>
		</div>
	</div>
	<div id="collapse<%=c%>" class="collapse"
		aria-labelledby="heading<%=c%>" data-parent="#courses-scroll-pane">
		<div class="card-body container-fluid">
			<div class="row">
				<div class="col-md-5">
					<h5>Argomenti:</h5>
					<% ArrayList <String> args = dbS.getArgomentiCorso(s.getId());
					if(args.isEmpty()){%>
					
						<p>Nessun argomento presente</p>
					<%}else{ %>
					<ul>
					
						<% for(String arg : args){ %>
						<li><%=arg %></li>
					<%} }%>
					</ul>
				</div>
				<div class="col-md-4">
					<%
						ArrayList<Student> students = dbS.getStudenti(s.getId());
						for (Student st : students) {
							out.write("<h5><a href=\"\">" + st.getSurname() + " " + st.getName() + "</a></h5>");
						}
					%>
				</div>
				<div class="col-md-3">
					<!-- <form action="removeCourse.jsp"> -->
					<button
						class="btn btn-primary btn-lg btn-block btn-space-top-bottom"
						onclick="location.href ='inserimentoCorso.jsp?id=<%=s.getId()%>';"
						type=submit>Modifica corso</button>
					<!-- </form> -->

					<!-- <form action="removeStudents.jsp"> -->
					<button
						class="btn btn-primary btn-lg btn-block btn-space-top-bottom"
						data-toggle="modal" data-target="#removeStudentsModal"
						onclick="makeRemoveStudentsModal(<%=s.getId() %>)">Rimuovi
						partecipanti</button>
					<!-- </form>-->
					<button class="btn btn-primary btn-lg btn-block btn-space-top-bottom" data-toggle="modal" data-target="#removeSchooldeskModal" onclick="makeRemoveSchoolDeskModal(<%=s.getId()%>)">
  					Elimina Sportello
					</button>
					
					<%-- 
						<button type="button" class="btn btn-primary btn-lg btn-block btn-space-top-bottom"
							data-toggle="modal" data-target="#sendMailModal" onclick="makeMailModal(<%=s.getId() %>)">Mail</button>
					</p>
					--%>
					<!-- </div> -->
				</div>
			</div>
		</div>
	</div>
</div>

