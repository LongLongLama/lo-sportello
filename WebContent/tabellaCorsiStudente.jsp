<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="backend.classes.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="backend.DBservice.*"%>
<%@ page import="java.util.*"%>

<%
	SchoolDesk s = (SchoolDesk) request.getAttribute("sportello");
	IUtilService dbS = DBServiceFactory.getUtilService();
%>

<div class="card">
	<div class="card-header"
		id="heading<%=request.getParameter("counter")%>">
		<div class="row">
			<div class="col">
				<h5><%=s.getTitolo().replace("_", " ").replace(";", "")%><br>
					<br> <a
						href="./ProfessoreHome.jsp?id=<%=s.getProfessor().getCodeProfessor()%>"><%=s.getProfessor().getSurname() + " " + s.getProfessor().getName()%></a>
				</h5>
			</div>
			<div class="col"><%=Utils.getStringFromDate2(s.getStartdate().getTime())%></div>
			<div class="col">
				<button class="btn btn-primary my-2 my-lg-0 btn-lg btn-block"
					type="button" data-toggle="collapse"
					data-target="#collapse<%=request.getParameter("counter")%>"
					aria-expanded="true" aria-controls="collapseOne">Espandi</button>
			</div>
		</div>
	</div>
	<div id="collapse<%=request.getParameter("counter")%>" class="collapse"
		aria-labelledby="heading<%=request.getParameter("counter")%>"
		data-parent="#accordionExample">
		<div class="card-body container">
			<div class="row">
				<div class="col">
					<%
						ArrayList<Student> students = dbS.getStudenti(s.getId());
						for (Student st : students) {
							out.write("<h5><a href=\"#\">" + st.getSurname() + " " + st.getName() + "</a></br></h5>");
						}
					%>
				</div>
				<div class="col">
					<p>


						<button
							class="btn btn-primary btn-lg btn-block btn-space-top-bottom"
							onclick="location.href='RemoveStudentServlet?studente=<%=((Student) session.getAttribute("nrBadge")).getId()%>&sportello=<%=s.getId()%>';">Disiscriviti
							dal corso</button>

					</p>
					<!-- <p>
						<button type="button"
							class="btn btn-primary btn-lg btn-block btn-space-top-bottom"
							data-toggle="modal" data-target="#sendMail"">Mail</button>
					</p> -->
				</div>
			</div>
		</div>
	</div>
</div>

