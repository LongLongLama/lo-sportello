<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.classes.*"%>
<%@ page import="java.util.*"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%
	IUtilService dbS = DBServiceFactory.getUtilService();
	SchoolDesk sk = dbS.getCorso(Integer.parseInt(request.getParameter("id")));
%>


<div>
	<h5><label>Seleziona gli studenti da rimuovere</label></h5>
	<div class="form-check form-check-inline">
	<input type="hidden" value="<%=sk.getId()%>" id="idSportello" name="sportello">
		<%
							ArrayList<Student> students = dbS.getStudenti(sk.getId());
							int j = 0;
							for (Student st : students) {
						%>
		<div class="form-check">
			<input class="form-check-input" type="checkbox" name="studente"
				id="inlineCheckbox<%=j%>" value="<%=st.getId()%>"> <label
				class="form-check-label" for="inlineCheckbox<%=j%>"><%=st.getSurname() + " " + st.getName()%></label>
		</div>
		<%
				j++;
			}
		%>
	</div>
</div>