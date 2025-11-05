<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Professori CSV</title>
<%@include file="/jspf/header.jspf"%>

</head>
<body>
	<%@include file="menubar.jsp"%>

	<div class="container-fluid">
		<div class="row">
			<div class="col-md-2"></div>
			<div class="col-md-8">
				<div class="container-fluid">
					<h1 style="align-content: center;">Importa - Esporta
						Professori</h1>
					<h2>Importa Professori</h2>
					<form action="FileUploadServlet" method="post"
						enctype="multipart/form-data">
						<div class="input-group">
							<div class="custom-file">
								<input type="file" class="custom-file-input" id="inputGroupFile"
									aria-describedby="inputGroupFileAddon" name="inputGroupFile" accept=".CSV,.csv">
								<label class="custom-file-label" for="inputGroupFile">Scegli il file</label>
							</div>
							<div class="input-group-append">
								<button class="btn btn-outline-secondary" type="submit"
									id="inputGroupFileAddon">Importa</button>
							</div>
						</div>
					</form>
				</div>
			</div>
			<div class="col-md-2"></div>
		</div>
	</div>



	<%@include file="/jspf/footer.jspf"%>

</body>
</html>