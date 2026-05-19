<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="it.rf.gestagimm.model.Cliente"
    import="it.rf.gestagimm.model.FasciaOraria"
    import="it.rf.gestagimm.model.Immobile"
    import="it.rf.gestagimm.dto.HomeOperatoreDTO"
    import="java.util.List"
    import="java.time.LocalDate"
    %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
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
		
	<%Cliente cli = (Cliente) request.getAttribute("cliente");
	  Immobile i = (Immobile)  request.getAttribute("immobile");
	  Boolean sel = (Boolean) request.getAttribute("selezionato");
	 // List<FasciaOraria> dispon = //(List<FasciaOraria>) request.getAttribute("disp");
	  List<HomeOperatoreDTO> app = (List<HomeOperatoreDTO>) request.getAttribute("appuntamenti");
	if(cli==null){%>
	<h1>Seleziona cliente</h1>
	<form action="vaiAppuntamento/selCliente" method="GET">
		<select name="idCliente">
			<c:forEach var="cl" items="${clienti}">
				<option value="${cl.idCliente}">${cl.nomeCliente} ${cl.cognomeCliente}</option>
			</c:forEach>
		</select>
		<input type="submit">
	</form>
	${messaggioRicerca}	
	<%}else{%>
		<%=cli.getCfCliente() %>
		<%
		if(sel==null){%>
		
		<!-- Seleziona data -->
		<form action="vaiAppuntamento/selData" method="GET">
			<input type="hidden" name="idCliente" value="<%=cli.getIdCliente()%>">
			<input type="hidden" name="idImmobile" value="<%=i.getIdImmobile()%>">
			<input type="date" name="data">
			<input type="submit">
		</form>
		<%}else{%>
		<!-- Lista appuntamenti -->
		<table border=1>
			<tr>
				<th>
					Ora inizio
				</th>
				<th>
					Ora fine
				</th>
			</tr>
			<%for(HomeOperatoreDTO f : app){%>
				<tr>
					<td>
						<%=f.getOraInizio()%>
					</td>
					<td>
						<%=f.getOraFine()%>
					</td>
				</tr>					
			<%} %>
		</table>
		
	
		<form action="vaiAppuntamento/selOrario" method="POST">
		<input type="hidden" name="idImmobile" value="<%=i.getIdImmobile()%>">
		
			    <select name="orario">
			        <c:forEach var="o" items="${disp}">
			            <option value="${o.orario}">${o.orario}</option>
			        </c:forEach>
			    </select>
			
			<select name="durata">
				<option value="15">15</option>
				<option value="30">30</option>
				<option value="45">45</option>
				<option value="60">60</option>
				<option value="75">75</option>
				<option value="90">90</option>
			</select>
			<input type="hidden" name="idCliente" value="<%=cli.getIdCliente()%>">
			<input type="hidden" value="${data}" name="data">
			<input type="submit">
			
			<select name="idTipoContratto">
				<c:forEach var="tc" items="${tipiContratto}">
					<option value="${tc.idTipoContratto}">${tc.descrizioneTipoContratto}</option>
				</c:forEach>	
			</select>
		</form>
		${messaggioOra}
		<%}%>
	<%}%>
	</div>
</body>
</html>