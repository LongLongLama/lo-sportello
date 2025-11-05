<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import="backend.classes.*"%>
<%@ page import="backend.DBservice.*"%>
<%@ page import="backend.utils.*"%>
<%@ page import="java.util.*"%>
<%@ page import="java.io.*"%>
    
<%
	IUtilService uDB = DBServiceFactory.getUtilService();
%>
<%//scorrere l'elenco degli eventi = sportelli prenotati e per ognuno aggiungerlo al calendario nel modo seguente:
				String corso= request.getParameter("idCorso");
				
 %>
	
	  <div class="modal-dialog">
	    <div class="modal-content">
	      <div class="modal-header">
	        <h5 class="modal-title">Argomenti del corso </h5>
	        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
	          <span aria-hidden="true">&times;</span>
	        </button>
	      </div>
	      <div class="modal-body">
	      
			  <div class="form-group">
			    <label for="argomenti">Argomenti della lezione</label>
			    <br> <%for(String arg: uDB.getArgomentiCorso(Integer.valueOf(corso))) {%><%=arg + " "%><%}%><br>
			  </div>
			  
			
	      </div>
	      <div class="modal-footer">
	        <button type="button" class="btn btn-outline-primary" data-dismiss="modal">Chiudi</button>
	        <a type ="button"class="btn btn-outline-primary" href="LoginStudent.jsp?link=calendarioCorsi.jsp">Accedi per iscriverti</a>
	      </div>
	       
	       
	    </div>
	  </div>

