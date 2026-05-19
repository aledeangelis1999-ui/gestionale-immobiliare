<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="it.rf.gestagimm.model.Immobile"
    import="it.rf.gestagimm.model.Cliente"
    import="java.util.List"
    import="java.time.LocalDate"
    import="it.rf.gestagimm.model.FasciaOraria" 
    %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Appuntamento</title>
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
  Immobile i = (Immobile) session.getAttribute("immobileAppuntamento");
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
	</div>
	<!-- Form appuntamento -->
	<%List<FasciaOraria> disponibilita = (List<FasciaOraria>) request.getAttribute("disponibilita");
	if(disponibilita!=null){
		if(disponibilita.isEmpty()){%>

		<%}else{%>
		<div>
			<!-- Info su data -->
			<div>
				<c:if test="${not empty app}">
					<table border=1>
						<tr>
							<th>Ora inizio</th>
							<th>Ora fine</th>
						</tr>
						<c:forEach var="a" items="${app}">
							<tr>
								<td>${a.oraInizio}</td>
								<td>${a.oraFine}</td>
							</tr>
						</c:forEach>
					
					</table>
				</c:if>
			
			</div>	
			<div>
			<form action="confermaDataAcquirente" method="POST">
				<select name="oraInizio">
					<%for(FasciaOraria disp : disponibilita){
					if(!disp.getOccupato()){%>
						<option value="<%=disp.getOrario()%>"><%=disp.getOrario()%></option>	
					<%}
					}%>						
				</select>
				<input type="hidden" value="<% 
				LocalDate date = (LocalDate) request.getAttribute("date");
				out.print(date);
				%>" name="date">
				<select name="durata">
					<option value="15">15</option>
					<option value="30">30</option>
					<option value="45">45</option>
					<option value="60">60</option>
					<option value="75">75</option>
					<option value="90">90</option>
				</select>
				<input type="submit">
			</form>
			</div>
		</div>
		<%}
	}else{%>
			<div style="bottom: 0; padding-top: 10px; height: 50%" >
			<form action="selezionaDataAcquirente" method="POST">
				<input type="date" name="date">
				<input type="submit">
			</form>
		</div>
	
	<%}%>
${messOra}
	</div>
</body>
</html>