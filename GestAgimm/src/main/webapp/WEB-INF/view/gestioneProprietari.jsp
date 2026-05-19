<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
	<div class="container">
		<h2 class="display-2" style="text-align: center">Visualizza offerte</h2>
		<div class="form-control" style="margin-top: 10px">
			<form action="ricerca" method="GET">
			<label for="exampleDataList" class="form-label">Ricerca proprietario per codice fiscale</label>
			<input class="form-control" list="datalistOptions"  name="cfCliente" id="exampleDataList" placeholder="Ricerca...">
			<datalist id="datalistOptions">
			<c:forEach var="c" items="${clienti}">
			  <option value="${c.cfCliente}">${c.nomeCliente} ${c.cognomeCliente}</option>
			</c:forEach>

			</datalist>
			${messRic}
			${messImm}
			</form>			
		</div>
	</div>
		


	<c:if test="${not empty immobili}">
		<table border="1">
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
		        <c:forEach var="immobile" items="${immobili}">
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
		                	<form action="vediOfferte" method="GET">
		                		<input type="hidden" value="${immobile.idImmobile}" name="idImmobile">
		                		<input type="hidden" value="${cliente.idCliente}" name="idCliente">
		                		<input type="submit" value="Visualizza offerte">
		                	</form>
		                </td>
		            </tr>
		        </c:forEach>
		    </tbody>
		   </table>
	
		   <c:if test="${not empty offerte}">
		   		<table border=1>
		   			<tr>
		   				<th>Importo</th>
		   				<th>Data</th>
		   			</tr>
		   			<c:forEach var="o" items="${offerte}">
		   				<tr>
		   					<td>${o.importo}</td>
		   					<td>${o.dataOfferta}</td>
		   					<td>
			                	<form action="accetta" method="POST">
			                		<input type="hidden" value="${o.idOffetta}" name="idOfferta">
			                		<input type="hidden" value="${cliente.idCliente}" name="idCliente">
			                		<input type="hidden" value="${idImmobile}" name="idImmobile">
			                		<input type="submit" value="Accetta">
			                	</form>	
		   					</td>
		   					<td>
			                	<form action="rifiuta" method="POST">
			                		<input type="hidden" value="${o.idOffetta}" name="idOfferta">
			                		<input type="hidden" value="${cliente.idCliente}" name="idCliente">
			                		<input type="hidden" value="${idImmobile}" name="idImmobile">
			                		<input type="submit" value="Rifiuta">
			                	</form>	
		   					</td>
		   				</tr>
		   			</c:forEach>
		   		</table>
		   </c:if>
	</c:if>
	</div>
</body>
</html>