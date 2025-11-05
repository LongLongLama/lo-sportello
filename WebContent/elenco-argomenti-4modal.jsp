<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.classes.*"%>
<%@ page import="java.util.*"%>
<!DOCTYPE html>
<label for="argomenti">Argomenti</label>
<p>Inserire un nuovo argomento o selezionare uno già esistente.</p>
<!-- provvisorio -->
<%
IUtilService uDB = DBServiceFactory.getUtilService();
ArrayList<String> argomenti = uDB.getArgomentiCorso(Integer.valueOf(request.getParameter("idCorso")));
if(argomenti.size() == 0) {%>


<div>
	<input type="radio" id="1" name="argomenti" value="" checked> <input
		type="text" class="former-control" id="argomenti1"
		placeholder="argomento 1" onchange="aggiornaArgomenti()">
</div>

<%}else if(argomenti.size() == 1) {%>
<div>
	<input type="radio" id="2" name="argomenti"
		value="<%=argomenti.get(0)%>" checked> <label for="1"><%=argomenti.get(0)%></label>
</div>

<div>
	<input type="radio" id="1" name="argomenti" value="" checked> <input
		type="text" class="former-control" id="argomenti1"
		placeholder="argomento 2" onchange="aggiornaArgomenti()">
</div>
<%} else if(argomenti.size() > 1) {%>

<div>
	<input type="radio" id="1" name="argomenti"
		value="<%=argomenti.get(0)%>" checked> <label for="1"><%=argomenti.get(0)%></label>
</div>
<div>
	<input type="radio" id="2" name="argomenti"
		value="<%=argomenti.get(1)%>" checked> <label for="2"><%=argomenti.get(1)%></label>
</div>

<%} %>
