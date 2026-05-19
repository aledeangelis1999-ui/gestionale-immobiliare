<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.List"
    import="it.rf.gestagimm.model.Pertinenza"
    %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ricerca annuncio</title>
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
		
	<%List<Pertinenza> pertinenze = (List<Pertinenza>) request.getAttribute("pertinenze"); 
	  List<String> nomiComuni = (List<String>) request.getAttribute("nomiComuni");%>
	<!-- Filtri di ricerca -->
	<div class="container" style="padding: 30px;">
		<!-- Searchbar zona -->
		<div>
			
		</div>
		<!-- Filtro affitto/vendita, pertinenze, metri quadri, vani -->
		<div class="form-control" style="padding: 30px">
			<form action="filtriRicerca" method="GET">
				<input type="search" name="comune" class="form-control" list="comuniList" placeholder="Ricerca comune">

			<datalist id="comuniList">
			    <c:forEach var="c" items="${nomiComuni}">
			        <option value="${c}"/>
			    </c:forEach>
			</datalist>
				<select name="tipoAnnuncio" class="form-control" style="margin-top: 15px;">
					<option value="affitto">Affitto</option>
					<option value="acquisto">Vendita</option>
				</select>
				<!-- Capire come far selezionare più checkbox -->
				<!-- Pertinenze -->
				<div style="margin-top: 20px; left: 0;">
					<c:forEach var="p" items="${pertinenze}">
					<input type="checkbox" name="listaPertinenze" value="${p.idPertinenza}" style="margin-left: 5px;"/>
						${p.nomePertinenza}
					</c:forEach>
				</div>
				<!-- Metri quadri e vani -->
				<select name="metriQuadri" style="float: right;">
					<option value="0">A partire da</option>
					<%int i; for(i=20;i<1000; i=i+20){%>
					<option value="<%=i%>"><%=i+" Metri quadri"%></option>
					<%}%>
					<option value="1000">1000+ Metri quadri</option>
				</select>
				<select name="nVani" style="float: right;">
					<option value="0">A partire da</option>
					<%for(i=1;i<5; i++){
					if(i==1){%>
						<option value="<%=i%>"><%=i+" Locale"%></option>
					<%}else{
					%>
					<option value="<%=i%>"><%=i+" Locali"%></option>
					<%}
					}%>
					<option value="5">5+ Locali</option>
				</select>
				<br>
				<div style="width: 50%; left: 0;">
					<input type="submit" class="btn btn-dark" style="width: 100px; left: 0;"> 

				</div>
				
			</form>
		</div>
		<p class="display-6" style="padding-top: 20px; text-align: center">${messaggioRicerca}</p>
		
	</div>
</div>
</body>
</html>