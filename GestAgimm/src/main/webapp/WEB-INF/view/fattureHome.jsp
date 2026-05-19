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
		<div class="container">
		<h1 class="display-1" style="text-align: center;">Offerte senza fattura</h1>
			<!-- Ricerca per proprietario -->
			<div class="form-control" style="margin-top: 20px; margin-bottom: 20px">
			<form action="ricercaClienteFattura" method="POST" style="padding-bottom: 30px">
				<label for="exampleDataList" class="form-label">Ricerca proprietario per codice fiscale</label>
				<input class="form-control" list="datalistOptions"  name="cfRicerca" id="exampleDataList" placeholder="Ricerca...">
				<datalist id="datalistOptions">
				<c:forEach var="c" items="${clienti}">
				  <option value="${c.cfCliente}">${c.nomeCliente} ${c.cognomeCliente}</option>
			</c:forEach>

			</datalist>
			${messaggioRicerca}
	</form>
			
		
		</div>

	
	</div>
	<c:if test="${not empty clienteTrovato and empty offerteCliente}">
		<div class="container">
			Non ci sono offerte accettate per il cliente ${clienteTrovato.nomeCliente} ${clienteTrovato.cognomeCliente}		
		</div>
	</c:if>
	<!-- Fatture del cliente ricercato -->
	<c:choose>
	<c:when test="${not empty offerteCliente}">
<div class="container">
			<!-- Tabella -->
				<c:forEach var="o" items="${offerteCliente}">
					<table class="table table-bordered border-dark">
						<thead>
							<tr>
								<th>Nome cliente</th>
								<th>Cognome cliente</th>
								<th>Codice fiscale</th>
								<th>Importo</th>
								<th>Data offerta</th>
								<th>Via</th>
								<th>Comune</th>
								<th> </th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td>${o.nomeCliente}</td>
								<td>${o.cognomeCliente}</td>
								<td>${o.cfCliente}</td>
								<td>${o.importo}</td>
								<td>${o.dataOfferta}</td>
								<td>${o.via}</td>
								<td>${o.nomeComune}</td>
								<td>
										<input type="submit" value="Salva documento"
										data-nome = "${o.nomeCliente}"
										data-cognome = "${o.cognomeCliente}"
										data-cf = "${o.cfCliente}"
										data-importo = "${o.importo}"
										data-data-offerta = "${dataOfferta}"
										data-via = "${o.via}"
										data-nome-comune = "${o.nomeComune}"
										data-percentuale = "${o.percentuale}"
										data-id-contratto = "${o.idContratto}" 
										onclick="generaDocumento(this)" >
								</td>
							</tr>
						</tbody>
					</table>
				</c:forEach>
		</div>	
	
	</c:when>
	<c:otherwise>
		<div class="container">
				<c:forEach var="o" items="${offerte}">
					<table class="table table-bordered border-dark">
						<thead>
							<tr>
								<th>Nome cliente</th>
								<th>Cognome cliente</th>
								<th>Codice fiscale</th>
								<th>Importo</th>
								<th>Data offerta</th>
								<th>Via</th>
								<th>Comune</th>
								<th> </th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td>${o.nomeCliente}</td>
								<td>${o.cognomeCliente}</td>
								<td>${o.cfCliente}</td>
								<td>${o.importo}</td>
								<td>${o.dataOfferta}</td>
								<td>${o.via}</td>
								<td>${o.nomeComune}</td>
								<td>
										<input type="submit" value="Salva documento"
										data-nome = "${o.nomeCliente}"
										data-cognome = "${o.cognomeCliente}"
										data-cf = "${o.cfCliente}"
										data-importo = "${o.importo}"
										data-data-offerta = "${dataOfferta}"
										data-via = "${o.via}"
										data-nome-comune = "${o.nomeComune}"
										data-percentuale = "${o.percentuale}"
										data-id-contratto = "${o.idContratto}" 
										onclick="generaDocumento(this)" >
								</td>
							</tr>
						</tbody>
					</table>
				</c:forEach>
		</div>
		</c:otherwise>
	</c:choose>

	


	
		
		
		<script>
			async function generaDocumento(row){
				const date = new Date().toISOString().split('T')[0];
			    
				fetch("http://localhost:8080/gestagimm/api/operatore/salvaFattura",{
					method:"POST",
					headers:{"content-type":"application/json"},
					body:JSON.stringify(
							{
							    "importo":row.dataset.importo,
							    "dataSaldoFattura":date,
							    "idContratto":row.dataset.idContratto
							}
					)
				}).then(response => {
					if(response.status!=201){
						console.log(response.status)
						alert("Errore durante il salvataggio")
					}
				})
				
				const response = await fetch("http://127.0.0.1:8000/genera",{
	                method:"POST",
	                headers:{"content-type":"application/json"},
	                body:JSON.stringify({
	                	  "importo": row.dataset.importo,
	                	  "data_saldo_fattura": date,
	                	  "data_emissione_fattura": date,
	                	  "nome_proprietario": row.dataset.nome,
	                	  "cognome_proprietario": row.dataset.cognome,
	                	  "cf_proprietario": row.dataset.cf,
	                	  "id_contratto": row.dataset.idContratto,
	                	  "via": row.dataset.via,
	                	  "nome_comune": row.dataset.nomeComune,
	                	  "percentuale": 3
	                })
	    }).then(response => response.blob())
	    .then(blob => {
	        const url = window.URL.createObjectURL(blob);
	        window.open(url); 
	    });		
				
	}
		
		</script>
</body>
</html>