<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="it.rf.gestagimm.model.Cliente"
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registrazione cliente</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
		<div id="header">
            <nav class="navbar navbar-expand-lg bg-body-tertiary" data-bs-theme="dark">
                <div class="container-fluid">
                    <a class="navbar-brand">Agenzia immobiliare</a>
                    
                        <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                            <li class="nav-item" style="cursor: pointer;">
                                <a class="nav-link" data-bs-toggle="modal" data-bs-target="#exampleModal" href="${pageContext.request.contextPath}/operatore/home">Home</a>
                            </li>
                            <li class="nav-item" style="cursor: pointer;">
                                <a class="nav-link" href="${pageContext.request.contextPath}/operatore/gestioneClienti">Gestione clienti</a>
                            </li>
							<li class="nav-item" style="cursor: pointer;">
                                <a class="nav-link" href="${pageContext.request.contextPath}/operatore/immobile/ricerca">Ricerca immobile</a>
                            </li>
                        </ul>
                        <a class="navbar-text" style="right: 0; margin-right: 30px; cursor: pointer; position: fixed" href="${pageContext.request.contextPath}/operatore/logout">Logout</a>
                </div>    
            </nav>
		</div>
	<div class="wrapper">
		
	<div>
		<%
	Cliente cl = (Cliente) request.getAttribute("cliente");
	if(cl==null){%>
		<div>
			<h1>Registra cliente</h1>
			<form action="inserimentoClienteAcquirente" method="POST">
				<input type="text" name="nomeCliente" placeholder="Nome">
				<input type="text" name="cognomeCliente" placeholder="Cognome">
				<input type="text" name="cfCliente" placeholder="Codice fiscale">
				<input type="text" name="userCliente" placeholder="Username">
				<input type="password" name="passwordCliente" placeholder="Password">
				
				<input type="submit">
			</form>
			<p>${messaggio} </p>
		</div>	
		<div>
			<h1>Ricerca cliente registrato</h1>
			<form action="ricercaClienteAcquirente" method="GET">
				<input type="text" name="cfRicerca" placeholder="Codice fiscale">
				<input type="submit">
			</form>
			<p>${messaggioRicerca} </p>
		</div>
	</div>		
	<%}else{
		request.setAttribute("clienteVendita", cl);
	%>
		<div>
			<h1>Dati cliente</h1>
			<p>Nome <%=cl.getNomeCliente()%></p>
			<p>Cognome <%=cl.getCognomeCliente()%></p>
			<p>Username <%=cl.getUserCliente()%></p>
			<p>Codifce fiscale <%=cl.getCfCliente()%></p>
			<form action="confermaCliente" method="GET">
				<input type="hidden" value="<%=cl.getIdCliente()%>" name="idCliente">
				<input type="submit">
			</form>
			<form action="annulla" method="GET">
				<input type="submit" value="Annulla">
			</form>
		</div>	
	<%}%>
		</div>
</body>
</html>