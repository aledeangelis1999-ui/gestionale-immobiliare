<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.List"
    import="it.rf.gestagimm.model.Operatore"
    import="it.rf.gestagimm.model.CategoriaOperatore"
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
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
		
<!-- Div header -->
<div>
</div>
<!-- Div body -->
<div>
<!-- Inserimento cliente -->
	<div>
		<%List<CategoriaOperatore> categorie = (List<CategoriaOperatore>) request.getAttribute("listaCategorie"); %>
		<form action="${pageContext.request.contextPath}/inserimento" method="POST">
			<input type="text" name="nomeOperatore" placeholder="Nome">
			<input type="text" name="cognomeOperatore" placeholder="Cognome">
			<input type="text" name="cfOperatore" placeholder="Codice fiscale">
			<input type="text" name="userOperatore" placeholder="Username">
			<input type="password" name="passwordOperatore" placeholder="Password">
			
			<select name="idCategoria">
			<%
			for(CategoriaOperatore c : categorie){
				%>
				<option value="<%=c.getIdCategoria()%>"><%=c.getDescrizioneOperatore()%></option>
			<%}%>
			</select>
			
			<input type="submit">
		</form>
		<p>${messaggio} </p>
	</div>
	<!-- Ricerca cliente -->
	<div>
		<p>Ricerca per codice fiscale</p>
		<form action="${pageContext.request.contextPath}/ricerca" method="GET">
			<input type="text" name="cfRicerca" placeholder="Codice fiscale">
			<input type="submit">
		</form>
		<p>${messaggioRicerca} </p>
	</div>
	<!-- Tabella cliente -->
	<div>
	<%
	Operatore operatoreTrovato = (Operatore) request.getAttribute("operatoreTrovato");
	if(operatoreTrovato==null){
			List<Operatore> listaOperatori = (List<Operatore>) request.getAttribute("listaOperatori");
			//out.print(listaClienti.get(0).getCfCliente());
			if(!listaOperatori.isEmpty()){%>
				<table border=1>
					<tr>
						<th>
							Nome Operatore
						</th>
						<th>
							Cognome Operatore
						</th>	
						<th>
							Codice Fiscale Operatore
						</th>	
						<th>
							Username Operatore
						</th>	
					</tr>
			<%
			for(Operatore c : listaOperatori){
				%>
				<form action="${pageContext.request.contextPath}/modifica" method="POST">
					<tr>
						<td> 
							<input type="hidden" value="<%=c.getIdOperatore()%>" name="idOp">
							<input type="text" value="<%= c.getNomeOperatore() %>" name="nomeOp"> 
						</td>
						<td> 
							<input type="text" value="<%= c.getCognomeOperatore() %>" name="cognomeOp"> 
						</td>
						<td> 
							<input type="text" value="<%= c.getCfOperatore() %>" name="cfOp" readonly="readonly"> 
						</td>				
						<td> 
							<input type="text" value="<%= c.getUsername() %>" name="userOp"> 
						</td>
						<td>
							<input type="submit" value="Modifica">
						</td>
					</tr>
				</form>
			<%}
		}%>
		</table>
	<%
	}else{%>
		<form action="${pageContext.request.contextPath}/modifica" method="POST">
			<input type="hidden" value="<%=operatoreTrovato.getIdOperatore()%>" name="idOp">
			<input type="text" value="<%= operatoreTrovato.getNomeOperatore() %>" name="nomeOp"> 	
			<input type="text" value="<%= operatoreTrovato.getCognomeOperatore() %>" name="cognomeOp"> 
			<input type="text" value="<%= operatoreTrovato.getCfOperatore() %>" name="cfOp" readonly="readonly"> 		
			<input type="text" value="<%= operatoreTrovato.getUsername() %>" name="userOp"> 					
			<input type="submit" value="Modifica">
		</form>
		<form action="${pageContext.request.contextPath}/home" method="GET">
			<input type="submit" value="Mostra tutti gli operatori">
		</form>
	<%}
	%>
	</div>
</div>
</div>
</body>
</html>