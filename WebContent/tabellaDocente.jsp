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
	ArrayList<String> argomenti = dbS.getArgomentiCorso(s.getId());
%>

<div class="card" id="card<%=c%>">
	<div class="card-header" id="heading<%=c%>">

		<div class="row">
			<div class="col">


				<h5><%=s.getTitolo().replace("_"," ").replace(";",": ")%></h5>


			</div>
			<div class="col"><%=Utils.getStringFromDate2(s.getStartdate().getTime())%></div>
			<div class="col">
				<button class="btn btn-primary my-2 my-lg-0 btn-lg btn-block"
					type="button" data-toggle="collapse" data-target="#collapse<%=c%>"
					aria-expanded="true" aria-controls="collapseOne">Espandi</button>
			</div>
		</div>
	</div>
	<div id="collapse<%=c%>" class="collapse"
		aria-labelledby="heading<%=c%>" data-parent="#courses-scroll-pane">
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

				<%
					for (int i = 0; i < argomenti.size(); i++) {
			 	%>

				<div class="col">

					<%
						out.write("<p>" + argomenti.get(i) + "</p>");
					%>


				</div>


				<%
					}
				%>


				<div class="col">
					<!-- <div class="btn-group-lg btn-group-vertical"> -->

					<p>
						<button type="button"
							class="btn btn-primary btn-lg btn-block btn-space-top-bottom"
							data-toggle="modal" onclick="createIscrizione(<%=s.getId()%>)">Iscriviti</button>
					</p>
					<!-- </div> -->
				</div>

			</div>
		</div>
	</div>
</div>


