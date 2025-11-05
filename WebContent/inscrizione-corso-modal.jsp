<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<div class="modal" tabindex="-1" role="dialog" id="iscrizioneCorso">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title">Iscrizione corso</h5>
        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
          <span aria-hidden="true">&times;</span>
        </button>
      </div>
      <div class="modal-body">
        <form action="RegistraStudenteCorso" method="post">
		  <div class="form-group">
		    <label for="idCorso">ID corso</label>
		    <input type="text" class="form-control" id="idCorso" name="corsoID" value="<%=request.getParameter("corsoID") %>" readonly>
		  </div>
		  <div class="form-group">
		    <label for="stato">Stato</label>
		    <input type="text" class="form-control" id="stato" name="stato" value="attivo" readonly>
		  </div>
		  <div class="form-group">
		    <label for="argomenti">Argomenti</label>
		    <input type="text" class="form-control" id="argomenti" name="argomenti" required>
		  </div>
		  
		  <button type="submit" class="btn btn-primary">Registrati</button>
		</form>
      </div>
      <div class="modal-footer">
        <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
      </div>
    </div>
  </div>
</div>