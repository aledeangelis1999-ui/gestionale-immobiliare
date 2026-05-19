<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.List"
    import="it.rf.gestagimm.model.Contiene"
    import="it.rf.gestagimm.model.Immobile"
    import="it.rf.gestagimm.model.Pertinenza"
    %>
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
		
	<%List<Contiene> pertinenzeImmobile = (List<Contiene>) request.getAttribute("pertinenzeImmobile");
	  List<Pertinenza> pertinenze = (List<Pertinenza>) request.getAttribute("pertinenze");
	  Immobile i = (Immobile) request.getAttribute("immobile");%>
			
			<div>
					<form action="selezionaPertinenza" method="POST">
						<input type="hidden" value="<%=i.getIdImmobile()%>" name="idImmobile">
 						<select name="idPertinenza">
							<%for(Pertinenza p : pertinenze){%>
								<option value="<%=p.getIdPertinenza()%>"><%=p.getNomePertinenza()%></option>
							<%}%>
						</select>
						<input type="text" name="metriQuadri" placeholder="Metri quadri">
						<p>Esterno</p>
						<input type="checkbox" name="esterno">
						<input type="text" name="descrizione" placeholder="Descrizione">
						<input type="submit" value="Aggiungi pertinenza">
					</form>
				</div>
					<div style="padding-top: 40px">
						<table border=1>
							<tr>
								<th>Pertinenza</th>
								<th>Metri quadri</th>
								<th>Esterna</th>
							</tr>
							<%for(Contiene c : pertinenzeImmobile){%>
								<tr>
									<td><%=c.getPertinenzaContiene().getNomePertinenza()%></td>
									<td><%=c.getMetriQuadri()%></td>
									<td><%if(c.getEsterno()){
										out.print("Esterna");
									}else{
										out.print("Interna");
									}
									%></td>
								</tr>
							<%}%>
						</table>
						<a href="${pageContext.request.contextPath}/operatore/immobile/gestione" style="padding-top: 30px; color: black; ">Conferma immobile</a>
					</div>
				</div>
</body>
</html>