<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="it.rf.gestagimm.model.Immobile"
    import="it.rf.gestagimm.model.Cliente"
    import="it.rf.gestagimm.model.Appuntamento"
    import="java.util.List"
    import="java.time.LocalDate"
    import="it.rf.gestagimm.model.Slot"
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Visita</title>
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
		
<%Cliente cl = (Cliente)  session.getAttribute("clienteVendita");
  Immobile i = (Immobile) session.getAttribute("immobile");
%>
	<div>
		<!-- Dati cliente -->
		<div>
			<h1>Dati cliente</h1>
			<p>Nome <%=cl.getNomeCliente()%></p>
			<p>Cognome <%=cl.getCognomeCliente()%></p>
			<p>Username <%=cl.getUserCliente()%></p>
			<p>Codifce fiscale <%=cl.getCfCliente()%></p>
		
		
		</div>
		<!-- Dati immobile -->
		<div>
			<h6>Dati immobile</h6>
					<p>Descrizione</p>
					<%=i.getDescrizioneImmobile()%>
					<p>Destinazione d'uso</p>
					<%=i.getDestinazioneUsoImmobile().getNomeDestinazione()%>
					<p>Metri quadri</p>
					<%=i.getMqImmobile()%>
					<p>Numero vani</p>
					<%=i.getnVani()%>
					<p>Numero bagni</p>
					<%=i.getnBagni()%>
					<p>Foglio</p>
					<%=i.getFoglio()%>
					<p>Particella</p>
					<%=i.getParticella()%>
					<p>Subalterno</p>
					<%=i.getSubalterno()%>
					<p>Piano</p>
					<%=i.getPianoImmobile()%>
		</div>
	</div>
	<!-- Form appuntamento -->
	<%List<Appuntamento> appuntamenti = (List<Appuntamento>) request.getAttribute("appuntamenti");%>
		<div>	
			
			<%List<Slot> slot = (List<Slot>) request.getAttribute("slot"); 
			if(appuntamenti!=null){%>
				<div style="bottom: 0; padding-top: 10px; height: 50%" >
				<form action="selezionaData" method="POST">
					<input type="date" name="date">
					<input type="submit">
				</form>
			</div>
				
			<%}else{%>
			<div>
				<form action="selezionaOra" method="POST">
					<input type="time" name="oraInizio" step="9000" placeholder="Ora inizio">
					<select name="durata">
					<%
						for(Slot s : slot){%>
							<option value="<%=s.getId()%>"><%=s.getDurata() %></option>	
						<%}
					%>
					</select>
					<input type="date" name="date">
					<input type="submit">
				</form>
			</div>				
			<%}%>
		</div>
	</div>	

	
	
</body>
</html>