
<%
	if (session.getAttribute("Admin") == null) {
		response.sendRedirect("LoginAmministratore.jsp");
	}
%>
<nav class="navbar navbar-expand-lg navbar-light bg-light">
	<a class="navbar-brand" href="HomePage.jsp"><img
		src="./Images/logo-navbar-admin.png" width=auto height="30"></a>
	<button class="navbar-toggler" type="button" data-toggle="collapse"
		data-target="#navbarSupportedContent"
		aria-controls="navbarSupportedContent" aria-expanded="false"
		aria-label="Toggle navigation">
		<span class="navbar-toggler-icon"></span>
	</button>

	<div class="collapse navbar-collapse" id="navbarSupportedContent">
		<ul class="navbar-nav mr-auto">
			<li class="nav-item active"><a class="nav-link"
				href="./amministratoreHomepage.jsp">Home</a></li>
			<li class="nav-item active"><a class="nav-link"
				href="./gestione-Corsi-Professori.jsp" aria-haspopup="true"
				aria-expanded="false"> Gestione</a></li>
		</ul>
		<form class="form-inline my-2 my-lg-0" action="./Logout.jsp">
			<button class="btn btn-outline-success my-2 my-sm-0" type="submit">Log
				out</button>
		</form>
	</div>
</nav>
