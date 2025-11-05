<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.classes.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="java.util.*"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
	
<%
	Date inizio = Utils.getDateFromString(request.getParameter("inizio"));
    int docente = Integer.parseInt( request.getParameter("docente"));
	
	Date fine = Utils.getDateFromString(request.getParameter("fine"));
	IUtilService dbS = DBServiceFactory.getUtilService();
	int i = 0;
	ArrayList <SchoolDesk> lista = dbS.getCorsiProfTraDate(inizio, fine, docente);
	
	for (SchoolDesk s : lista) {
							request.setAttribute("sportello", s);
							%>
<tr>
	<td><jsp:include page="tabellaDocente.jsp">
			<jsp:param name="counter" value="<%=i%>" />
		</jsp:include></td>
</tr>
<%

		i++;
	}
%>