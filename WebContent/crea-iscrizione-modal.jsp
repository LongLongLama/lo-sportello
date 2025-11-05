<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<div class="modal" tabindex="-1" role="dialog" id="iscrizioneCorso">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Iscrizione corso</h5>
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body" id="iscrizione-modal-body">
				<form action="RegistraStudenteCorso" method="post">
					<div class="form-group" id="corsoID" style="display: none;">

					</div>
					<div class="form-group row" style="display: none;">
						<label for="stato" class="col-sm-2 col-form-label">Stato</label>
						<div class="form-check">
							<input class="form-check form-check-inline" type="radio"
								name="stato" id="radioAttivo" value="attivo" checked="checked">
							<label class="form-check-label" for="inlineRadio1">Attivo</label>

							<input class="form-check form-check-inline" type="radio"
								name="stato" id="radioDisattivo" value="disattivo"> <label
								class="form-check-label" for="inlineRadio2">Disattivo</label>
						</div>

					</div>
					<div class="form-group" id="divArgomenti">
						<!-- agiungere gli argomenti che sono già stati scelti per lo sportello nella visualizzazione? si-->
						<!-- <label for="argomenti">Argomenti</label> -->
						<!-- <input type="text" class="form-control" id="argomenti" name="argomenti" required> -->
					</div>
					<input type="text" class="form-control" id="link" name="link"
						value="RegistraStudenteCorso<%-- <%=request.getAttribute("currentLoc") %> --%>"
						style="display: none;">
					<button type="submit" class="btn btn-primary">Registrati</button>
				</form>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary" data-dismiss="modal">Chiudi</button>
			</div>
		</div>
	</div>
</div>

<div class="modal" tabindex="-1" role="dialog" id="argomentiCorso">
</div>





<script>
	
	function popolaModale(id) {
		if((""+id).endsWith('a')) {
			var trueID = id.substring(0, id.length - 1);
			console.log(trueID);
			document.getElementById("iscrizione-modal-body").innerHTML ='Sei gia iscritto a questo corso!';
		}
		else {
			document.getElementById("corsoID").innerHTML = 
				'<label for="idCorso">ID corso</label>' + 
			    '<input type="text" class="form-control" id="idCorso" name="corsoID" value="' +id +'" readonly>';
			
			    var xhttp = new XMLHttpRequest();
	        xhttp.onreadystatechange = function() {
	          if (this.readyState == 4 && this.status == 200) {
	               document.getElementById("divArgomenti").innerHTML = this.responseText;
	               mostraArgomenti(corso);
	          }
	        };
	        xhttp.open("GET", "elenco-argomenti-4modal.jsp?idCorso="+id, false);
	        xhttp.send();
		}
		
	
	}
	
	function createIscrizione(id) {
		popolaModale(id);
		$('#iscrizioneCorso').modal('show');
	}
	
	function aggiornaArgomenti() {
		var txt = document.getElementById('argomenti1').value;
		document.getElementById('1').value=txt;
	}
	</script>