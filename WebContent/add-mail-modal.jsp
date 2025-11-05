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
	<label>Send to: (if all unchecked send to everybody)</label><br>

	<%
						ArrayList<Student> students = dbS.getStudenti(sk.getId());
						int j = 0;
						for (Student st : students) {
							//inserisco controllo se mail è presente
					%>
	<div class="form-check form-check-inline">
		<%out.write("<input class=\"form-check-input\" type=\"checkbox\" name=\"selected\" id=\"inlineCheckbox"+j+"\" value=\""+st.getId()+"\">"); %>
		<%out.write("<label class=\"form-check-label\" for=\"inlineCheckbox"+j+"\">"+st.getSurname() + " " + st.getName()+"</label>"); %>
	</div>


	<%
							j++;
						}
						request.setAttribute("elenco", students);
					%>
</div>
<label for="message-text" class="col-form-label">Object:</label>
<input type="text" class="form-control" id="mailObject"
	name="mailObject">
<label for="message-text" class="col-form-label">Text:</label>
<textarea class="form-control" id="mailBody" rows="10" name="mailBody"></textarea>
