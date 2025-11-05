<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page import="backend.DBservice.*"%>
<%@ page import="backend.classes.*"%>
<%@ page import="java.util.*"%>
    
    
<%
		int id = Integer.parseInt((request.getParameter("id")));
%>
<!-- Modal eliminazione dello sportello-->

		<div class="modal-dialog modal-dialog-centered modal-lg"
			role="document">
  <div class="modal-dialog" role="document">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title" id="exampleModalLabel">Eliminazione Sportello</h5>
        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
          <span aria-hidden="true">&times;</span>
        </button>
      </div>
      <div class="modal-body">
        Sicuro di voler eliminare lo sportello?
      </div>
      
      <div class="modal-footer" >
        <button type="button" class="btn btn-secondary" data-dismiss="modal">Chiudi</button>
        <a href ="EliminaSportelloServlet?id=<%=id %>" method="POST" type="button" class="btn btn-primary">Elimina</a>
      </div>
      
    </div>
  </div>
</div>
<!--  end Modal -->