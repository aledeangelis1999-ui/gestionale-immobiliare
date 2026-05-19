<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="it.rf.gestagimm.model.TipoContratto"
    import="java.util.List"
    import="it.rf.gestagimm.model.Cliente"
    import="it.rf.gestagimm.model.Immobile"
    import="it.rf.gestagimm.model.Contratto"
    %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Contratti</title>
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
                        <a class="nav-item" style="right: 0; margin-right: 30px; position: fixed" href="${pageContext.request.contextPath}/operatore/logout">Logout</a>
                </div>    
            </nav>
		</div>
	<div class="wrapper">
		
<%
	List<TipoContratto> tipiContratto = (List<TipoContratto>) request.getAttribute("tipiContratto"); 
	Cliente cl = (Cliente) request.getAttribute("clienteTrovato");
	List<Immobile> immobiliInTrattativa = (List<Immobile>)request.getAttribute("immobiliInTrattativa");
	List<Contratto> contratti = (List<Contratto>) request.getAttribute("contratti");
	if(cl==null || immobiliInTrattativa==null){%>
	<div class="container">
		<h1 class="display-2" style="text-align: center">Visualizza contratti e trattative</h1>
		<div class="form-control" style="margin-top: 10px">
			<form action="ricercaClienteContratto" method="GET">
				<!-- Far selezionare prima il cliente, direi che una volta trovato e visto su quali immobili ha trattative aperte far scegliere il tipo di contratto -->
			<label for="exampleDataList" class="form-label">Ricerca proprietario per codice fiscale</label>
			<input class="form-control" list="datalistOptions"  name="cfCliente" id="exampleDataList" placeholder="Ricerca...">
			<datalist id="datalistOptions">
			<c:forEach var="c" items="${clienti}">
			  <option value="${c.cfCliente}">${c.nomeCliente} ${c.cognomeCliente}</option>
			</c:forEach>

			</datalist>
			${messaggioRicerca}	
			</form>
		${messaggioImmobili}
		</div>
	</div>
	
	
	
	<%}else{

	%>
		<!-- Dati cliente -->
			<h1>Dati cliente</h1>
			<p>Nome <%=cl.getNomeCliente()%></p>
			<p>Cognome <%=cl.getCognomeCliente()%></p>
			<p>Username <%=cl.getUserCliente()%></p>
			<p>Codifce fiscale <%=cl.getCfCliente()%></p>
		<!-- Immobili in trattativa -->
		<%
		if((immobiliInTrattativa==null) || (immobiliInTrattativa.isEmpty())){%>
			${messaggioImmobili}
		<form action="ricercaClienteContratto" method="GET">
		<!-- Far selezionare prima il cliente, direi che una volta trovato e visto su quali immobili ha trattative aperte far scegliere il tipo di contratto -->
			<input type="text" name="cfCliente" placeholder="Codice fiscale">
			<input type="submit">	
		</form>
			
		<%}else{%>
	<table border=1>
		<tr>
			<th>Indirizzo</th>
			<th>Foglio</th>
			<th>Particella</th>
			<th>Subalterno</th>
			<th>Metri quadri</th>
			<th>Locali</th>
			<th>Numero bagni</th>
			<th>Piano</th>
			<th>Prenota appuntamento</th>
			<th>Stipula contratto</th>
		</tr>
		<%for(Immobile i : immobiliInTrattativa){%>
			<tr>
			<td><%=i.getIndirizzoImmobile().getVia()+" "+i.getIndirizzoImmobile().getnCivico()%> </th>
			<td><%=i.getFoglio()%> </td>
			<td><%=i.getParticella() %></td>
			<td><%=i.getSubalterno() %> </td>
			<td><%=i.getMqImmobile() %></td>
			<td><%=i.getnVani() %> </td>
			<td><%=i.getnBagni() %> </td>
			<td><%=i.getPianoImmobile()%> </td>
			<td><form action="immobile/gestione/vaiAppuntamento" method="GET">
				<input type="hidden" value="<%=i.getIdImmobile()%>" name="idImmobile">
				<input type="submit" value="Prenota appuntamento"> 
			</form> </td>
			<td> 
				<form action="stipulaContratto" method="GET">
				<input type="hidden" value="<%=i.getIdImmobile()%>" name="idImmobile">
				<input type="hidden" value="<%=cl.getIdCliente()%>" name="idCliente">
					<%for(int j = 0; j<contratti.size();j++){
						if(contratti.get(j).getImmobileContratto().getIdImmobile()==i.getIdImmobile()){
							%><input type="hidden" value="<%=contratti.get(j).getIdContratto()%>" name="idContratto"><%
							if(contratti.get(j).getTipoContrattoC().getIdTipoContratto()==1){%>
								<input type="submit" value="Stipula contratto di vendita">
							<%}else if(contratti.get(j).getTipoContrattoC().getIdTipoContratto()==2){ %>
								<input type="submit" value="Stipula contratto d'affitto per proprietario">
							<%}else if(contratti.get(j).getTipoContrattoC().getIdTipoContratto()==3){ %>
								<a href="accetta/<%=i.getIdImmobile()%>">Visualizza offerte</a>
							<%}else if(contratti.get(j).getTipoContrattoC().getIdTipoContratto()==5){
								//Gestione dell'offerta
								//Rimandare ad una pagina dove è possibile formulare un'offerta
							%>
								<a href="offerta/<%=contratti.get(j).getIdContratto()%>">Offerta sull'immobile</a>
								
								
							<%}else if(contratti.get(j).getTipoContrattoC().getIdTipoContratto()==6){%>
								<a href="offerta/<%=contratti.get(j).getIdContratto()%>">Offerta sull'affitto</a>
						<%}		
						}	
					}%>
				</form>
			</td>
			</tr>
		<%}%>
	</table>
		<%}
		%>
	<%}%>
</div>
</body>
</html>