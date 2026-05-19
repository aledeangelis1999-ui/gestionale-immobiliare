<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="it.rf.gestagimm.model.Cliente"
    import="it.rf.gestagimm.model.TipoContratto"
    import="it.rf.gestagimm.model.DestinazioneUso"
    import="java.util.List"
    %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>consulenza</title>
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
		
${cliTrov.nomeCliente} ${cliTrov.cognomeCliente}<br>
${errore}
	<%Cliente cl = (Cliente) request.getAttribute("cliente"); 
	  List<DestinazioneUso> destinazioni = (List<DestinazioneUso>) request.getAttribute("destinazioni");	
	  //List<TipoContratto> tipiContr = (List<TipoContratto>) request.getAttribute("tipiContratto");
	if(cl==null){%>
	<form action="${pageContext.request.contextPath}/operatore/immobile/consulenza/censimento/selCliente" method="GET">
		<select name="idCliente">
			<c:forEach var="c" items="${clienti}">
				<option value="${c.idCliente}">${c.nomeCliente} ${c.cognomeCliente}</option>
			</c:forEach>
		</select>
		<input type="submit">
	</form>
	<%}else{ %>
	<!-- Il cliente è stato selezionato quindi bisogna censire l'immobile -->
	<c:if test="${empty immobile}">
		<form action="censimentoImmobile" method="POST">
		<input type="hidden" name="idCliente" value="${cliTrov.idCliente}">
		<input type="text" name="descrizioneImmobile" placeholder="Descrizione">
					<input type="text" name="mqImmobile" placeholder="Metri quadri">
					<input type="text" name="nVani" placeholder="Numero vani"> 
					<input type="text" name="nBagni" placeholder="Numero bagni">
					<input type="text" name="foglio" placeholder="Foglio">
					<input type="text" name="subalterno" placeholder="Subalterno">
					<input type="text" name="particella" placeholder="Particella">
					<input type="text" name="pianoImmobile" placeholder="Piano">
					<!-- Select destinazione uso -->
					<select name="idDestinazione">
						<%for(DestinazioneUso dest : destinazioni){
							%>
							<option value="<%=dest.getIdDestinazioneUso()%>"><%=dest.getNomeDestinazione() %></option>
						<%}%>
					</select>
				<!-- Indirizzo -->
				<h4>Indirizzo</h4>
				<input type="text" name="regione" placeholder="Regione">
				<input type="text" name="comune" placeholder="Comune">
				<input type="text" name="provincia" placeholder="Provincia">
				<input type="text" name="cap" placeholder="CAP">
				<input type="text" name="civico" placeholder="Civico">
				<input type="text" name="via" placeholder="Via">
				
		<input type="submit">
		</form>
	</c:if>
	<c:if test="${not empty immobile}">
		<table border=1>
		 <thead>
		        <tr>
		            <th>Descrizione</th>
		            <th>Foglio</th>
		            <th>Particella</th>
		            <th>Subalterno</th>
		            <th>Vani</th>
		            <th>Bagni</th>
		            <th>Piano</th>
		            <th>MQ</th>
		            <th>Occupato</th>
		            <th>Offerte</th>
		        </tr>
		    </thead>
		    <tbody>
		            <tr>
		                <td>${immobile.descrizioneImmobile}</td>
		                <td>${immobile.foglio}</td>
		                <td>${immobile.particella}</td>
		                <td>${immobile.subalterno}</td>
		                <td>${immobile.nVani}</td>
		                <td>${immobile.nBagni}</td>
		                <td>${immobile.pianoImmobile}</td>
		                <td>${immobile.mqImmobile}</td>
		                <td>
		                    <c:choose>
		                        <c:when test="${immobile.occupato}">
		                            Sì
		                        </c:when>
		                        <c:otherwise>
		                            No
		                        </c:otherwise>
		                    </c:choose>
		                </td>
		                <td>
							<form action="${pageContext.request.contextPath}/operatore/immobile/gestione/vaiAppuntamento" method="GET">
								<input type="hidden" value="${immobile.idImmobile}" name="idImmobile">
								<input type="submit" value="Prenota appuntamento"> 
							</form> 
		                </td>
		            </tr>
		    </tbody>
		   </table>
	</c:if>
	<%}
	%>
	</div>
</body>
</html>