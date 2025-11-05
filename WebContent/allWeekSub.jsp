<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.classes.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="java.util.*"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>


<%
	Date inizio = Utils.getDateFromString(request.getParameter("inizio"));
	int materia = Integer.parseInt( request.getParameter("materia"));
	Date fine = Utils.getDateFromString(request.getParameter("fine"));
	IUtilService dbS = DBServiceFactory.getUtilService();
	ArrayList<SchoolDesk> sd = dbS.getCorsiMateriaTraDate(inizio, fine, materia);
	if (sd.size() == 0) {
		out.print("<h3>Non sono presenti sportelli nell'intervallo selezionato</h3>");
	} else {
		int i = 0;
		for (SchoolDesk s : sd) {
			if (s.getState().toLowerCase().equals("attivo")) {
				request.setAttribute("sportello", s);
%>
<tr>
	<td><jsp:include page="coursesTableRow.jsp">
			<jsp:param name="counter" value="<%=i%>" />
		</jsp:include></td>
</tr>
<%
	i++;
			}
		}
	}
%>