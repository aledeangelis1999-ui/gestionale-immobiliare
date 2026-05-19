<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.List"
    import="it.rf.gestagimm.model.Immobile"
    import="it.rf.gestagimm.model.Contiene"
    import="it.rf.gestagimm.dto.ListaImmobiliDTO"
    %>
     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista immobili</title>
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
		
	<%List<ListaImmobiliDTO> immobiliTrovati = (List<ListaImmobiliDTO>)session.getAttribute("immobiliTrovati"); 
	  //List<Contiene> pertinenza = (List<Contiene>) request.getAttribute("pertinenze");%>
	<table class="table-bordered">
		<tr>
			<th>Indirizzo</th>
			<th>Prezzo</th>
			<th>Metri quadri</th>
			<th>Locali</th>
			<th>Pertinenze</th>	
			<th>Prenota appuntamento</th>
		</tr>
		<%for(ListaImmobiliDTO i : immobiliTrovati){%>
			<tr>
			<td><%=i.getVia()%></td>
			<td><%=i.getImporto() %>
			<td><%=i.getMetriQuadri() %></td>
			<td><%=i.getnVani() %> </td>
			<td><form action="visPert" method="GET">
				<input type="hidden" value="<%=i.getIdImmobile()%>" name="idImmobile">
				<input type="submit" value="Visualizza pertinenze"> 
			</form> </td>
			<td><form action="prenotaAppuntamento" method="GET">
				<input type="hidden" value="<%=i.getIdImmobile()%>" name="idImmobile">
				<input type="submit" value="Prenota appuntamento"> 
			</form> </td>
			</tr>
		<%}%>
	</table>
	<c:if test="${not empty pertinenze}">
		<table border=1>
			<tr>
				<th>Nome</th>
				<th>Dimensioni</th>
			</tr>
			<c:forEach var="p" items="${pertinenze}">
				<tr>
					<td>${p.pertinenzaContiene.nomePertinenza}</td>
					<td>${p.metriQuadri}</td>
				</tr>
			</c:forEach>
		</table>

	</c:if>
</div>
</body>
</html>