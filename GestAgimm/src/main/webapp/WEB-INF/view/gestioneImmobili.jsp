<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="it.rf.gestagimm.model.DestinazioneUso"
    import="java.util.List"
    %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione immobili</title>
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
	<div class="container">
		<h1 class="display-1" style="text-align: center;">Gestione immobili</h1>
		<!-- Ricerca per proprietario -->
		<div class="form-control" style="margin-top: 20px; margin-bottom: 20px">
		<form action="gestione/ricImmobiliPerProprietario" method="GET" style="padding-bottom: 30px">
			<label for="exampleDataList" class="form-label">Ricerca proprietario per codice fiscale</label>
			<input class="form-control" list="datalistOptions"  name="cfCliente" id="exampleDataList" placeholder="Ricerca...">
			<datalist id="datalistOptions">
			<c:forEach var="c" items="${clienti}">
			  <option value="${c.cfCliente}">${c.nomeCliente} ${c.cognomeCliente}</option>
			</c:forEach>

			</datalist>
			${messaggioRicerca}
	</form>
			
		
		</div>

	
	</div>
		

	<h3>Lista immobili</h3>
<table class="table bordered">
    <thead>
        <tr>
            <th>Nome proprietario</th>
            <th>Cognome proprietario</th>
            <th>Vendita/Affitto</th>
            <th>Descrizione</th>
            <th>Vani</th>
            <th>MQ</th>
            <th>Occupato</th>
            <th>Pertinenze</th>
            <th>Prenota appuntamento</th>
            <th>Visualizza offerte</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="immobil" items="${listaImmobili}">
            <tr>
            	<td>${immobil.nomeCliente}</td>
            	<td>${immobil.cognomeCliente}</td>
            	<c:choose>
            		<c:when test="${immobil.idTipoContr==3}">
            			<td>Vendita</td>
            		</c:when>
            		<c:otherwise>
            			<td>Affitto</td>
            		</c:otherwise>
            	</c:choose>
                <td>${immobil.descrizione}</td>
                <td>${immobil.nVani}</td>
                <td>${immobil.metriQuadri}</td>
                <td>
                    <c:choose>
                        <c:when test="${immobil.occupato}">
                            Sì
                        </c:when>
                        <c:otherwise>
                            No
                        </c:otherwise>
                    </c:choose>
                </td>
                <td>
                	<form action="gestione/vaiPertinenze" method="GET">
                		<input type="hidden" value="${immobil.idImmobile}" name="idImmobile">
                		<input type="submit" value="Visualizza pertinenze">
                	</form>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${immobil.occupato}">
                            
                        </c:when>
                        <c:otherwise>
		                    <form action="gestione/vaiAppuntamento" method="GET">
		                		<input type="hidden" value="${immobil.idImmobile}" name="idImmobile">
		                		<input type="submit" value="Prenota appuntamento">
		                	</form>                         
                        </c:otherwise>
                    </c:choose>
                </td>
                <td>
                	<c:if test="${not immobil.occupato}">
                	    <form action="${pageContext.request.contextPath}/operatore/proprietari/vediOfferte" method="GET">
                			<input type="hidden" value="${immobil.idImmobile}" name="idImmobile">
                			<input type="hidden" value="${immobil.idCliente}" name="idCliente">
                			<input type="submit" value="Visualizza offerte">
                		</form>
                	</c:if>
                </td>
            </tr>
        </c:forEach>
    </tbody>
    </table>
    </div>
</body>
</html>