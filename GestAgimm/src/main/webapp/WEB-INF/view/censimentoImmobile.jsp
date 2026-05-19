<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="it.rf.gestagimm.model.DestinazioneUso"
    import="it.rf.gestagimm.model.Pertinenza"
    import="it.rf.gestagimm.model.Immobile"
    import="it.rf.gestagimm.model.Contiene"
    import="java.util.List"
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Immobile</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
		<div id="header">
            <nav class="navbar navbar-expand-lg bg-body-tertiary" data-bs-theme="dark">
                <div class="container-fluid">
                    <a class="navbar-brand">Agenzia immobiliare</a>
                    
                        <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                            <li class="nav-item" style="cursor: pointer;">
                                <a class="nav-link" data-bs-toggle="modal" data-bs-target="#exampleModal" href="${pageContext.request.contextPath}/operatore/immobile/ricerca">Home</a>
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
		
	<%
	List<DestinazioneUso> destinazioni = (List<DestinazioneUso>) request.getAttribute("destinazioni"); 
	List<Pertinenza> pertinenze = (List<Pertinenza>) request.getAttribute("pertinenze"); 
	List<Contiene> pertinenzeImmobile = (List<Contiene>) request.getAttribute("pertinenzeImmobile");
	Immobile i = (Immobile) session.getAttribute("immobile");
	%>
	<div>
	<%if(i==null){%>
		<!-- Div form inserimento immobile -->
		<div>
			<form action="inserimento" method="POST">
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
				

				<input type="submit">		
			</form>
		</div>
		${errore}
	<%}else{%>
		<div>
			<!-- Dati immobile -->
			<div style="width: 50%; left: 0; position: fixed;">
				<h1>Dati immobile</h1>
				<ul>
					<p>Descrizione</p>
					<li><%=i.getDescrizioneImmobile()%></li>
					<p>Destinazione d'uso</p>
					<li><%=i.getDestinazioneUsoImmobile().getNomeDestinazione()%></li>
					<p>Metri quadri</p>
					<li><%=i.getMqImmobile()%></li>
					<p>Numero vani</p>
					<li><%=i.getnVani()%></li>
					<p>Numero bagni</p>
					<li><%=i.getnBagni()%></li>
					<p>Foglio</p>
					<li><%=i.getFoglio()%></li>
					<p>Particella</p>
					<li><%=i.getParticella()%></li>
					<p>Subalterno</p>
					<li><%=i.getSubalterno()%></li>
					<p>Piano</p>
					<li><%=i.getPianoImmobile()%></li>
				</ul>
			</div>
			<!-- Solo dopo che ha aggiunto l'immobile -->
			<!-- Select pertinenza -->
			<div style="width: 50%; float: right;">
				<div>
					<form action="selezionaPertinenza" method="POST">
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
				<!-- Tabella pertinenze -->
				<!-- Solo se esistono pertinenze -->
				<%if(pertinenzeImmobile!=null && !(pertinenzeImmobile.isEmpty())){%>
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
						<a href="vendita/appuntamento" style="padding-top: 30px; color: black; ">Conferma immobile</a>
					</div>
				</div>
			<%}%>
			<a href="vendita/appuntamento" style="padding-top: 30px; color: black; ">Conferma immobile</a>
		</div>
	<%}%>
	</div>
</div>
</body>
</html>