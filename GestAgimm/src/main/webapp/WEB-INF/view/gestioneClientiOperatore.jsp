<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.List"
    import="it.rf.gestagimm.model.Cliente"
    
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Clienti</title>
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
		
<!-- Inserimento cliente -->
	<div>
		<form action="inserimento" method="POST">
			<input type="text" name="nomeCliente" placeholder="Nome">
			<input type="text" name="cognomeCliente" placeholder="Cognome">
			<input type="text" name="cfCliente" placeholder="Codice fiscale">
			<input type="text" name="userCliente" placeholder="Username">
			<input type="password" name="passwordCliente" placeholder="Password">
			
			<input type="submit">
		</form>
		<p>${messaggio} </p>
	</div>
	<!-- Ricerca cliente -->
	<div>
		<p>Ricerca per codice fiscale</p>
		<form action="ricerca" method="GET">
			<input type="text" name="cfRicerca" placeholder="Codice fiscale">
			<input type="submit">
		</form>
		<p>${messaggioRicerca} </p>
	</div>
	<!-- Tabella cliente -->
	<div>
	<%
	Cliente clienteTrovato = (Cliente) request.getAttribute("clienteTrovato");
	if(clienteTrovato==null){
			List<Cliente> listaClienti = (List<Cliente>) request.getAttribute("listaClienti");
			//out.print(listaClienti.get(0).getCfCliente());
			if(!listaClienti.isEmpty()){%>
				<table border=1>
					<tr>
						<th>
							Nome Cliente
						</th>
						<th>
							Cognome Cliente
						</th>	
						<th>
							Codice Fiscale Cliente
						</th>	
						<th>
							Username Cliente
						</th>	
					</tr>
			<%
			for(Cliente c : listaClienti){
				%>
				<tr>
				<form action="modifica" method="POST">
					
						<td> 
							<input type="hidden" value="<%=c.getIdCliente()%>" name="idCliente">
							<input type="text" value="<%= c.getNomeCliente() %>" name="nomeCliente"> 
						</td>
						<td> 
							<input type="text" value="<%= c.getCognomeCliente() %>" name="cognomeCliente"> 
						</td>
						<td> 
							<input type="text" value="<%= c.getCfCliente() %>" name="cfCliente" readonly="readonly"> 
						</td>				
						<td> 
							<input type="text" value="<%= c.getUserCliente() %>" name="userCliente"> 
						</td>
						<td>
							<input type="submit" value="Modifica">
						</td>
					
				</form>
				<form action="cancella" method="POST">
					<td>
						<input type="hidden" name="cfCliente" value="<%=c.getCfCliente()%>">
						<input type="submit" value="cancella">
					</td>
				</form>
				</tr>
			<%}
		}%>
		</table>
	<%
	}else{%>
		<form action="modifica" method="POST">					
			<input type="hidden" value="<%=clienteTrovato.getIdCliente()%>" name="idCliente">
			<input type="text" value="<%= clienteTrovato.getNomeCliente() %>" name="nomeCliente"> 	
			<input type="text" value="<%= clienteTrovato.getCognomeCliente() %>" name="cognomeCliente"> 
			<input type="text" value="<%= clienteTrovato.getCfCliente() %>" name="cfCliente" readonly="readonly"> 		
			<input type="text" value="<%= clienteTrovato.getUserCliente() %>" name="userCliente"> 					
			<input type="submit" value="Modifica">
		</form>
		<form action="${pageContext.request.contextPath}/operatore/home" method="GET">
			<input type="submit" value="Mostra tutti i clienti">
		</form>
	<%}
	%>
	</div>
</div>
</div>
</body>
</html>