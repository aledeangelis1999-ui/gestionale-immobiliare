<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="it.rf.gestagimm.dto.HomeOperatoreDTO"
    import="java.util.List"
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<title>Home</title>
<style>



</style>
</head>
<body>
	<div id="header">
            <nav class="navbar navbar-expand-lg bg-body-tertiary" data-bs-theme="dark">
                <div class="container-fluid">
                    <a class="navbar-brand">Agenzia immobiliare</a>
                    
                        <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                            <li class="nav-item" style="cursor: pointer;">
                                <a class="nav-link" data-bs-toggle="modal" data-bs-target="#exampleModal">Home</a>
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
		


	<%List<HomeOperatoreDTO> appuntamenti = (List<HomeOperatoreDTO>) request.getAttribute("appuntamenti"); %>
	<!-- Div header operazioni -->
	<div style="padding: 15px;">
		<!-- Inserisci consulenza -->
		<div>
			<a href="${pageContext.request.contextPath}/analytics/home" style="text-decoration: none;">Analitiche sul mercato</a>
		</div>
		<div>
			<a href="${pageContext.request.contextPath}/operatore/immobile/consulenza/censimento" style="text-decoration: none;">Inserisci immobile</a>
		</div>
		<div>
			<a href="${pageContext.request.contextPath}/operatore/immobile/gestione" style="text-decoration: none;">Gestione immobili</a>
		</div>
		<div>
			<a href="${pageContext.request.contextPath}/operatore/contratti" style="text-decoration: none;">Gestione contratti</a>
		</div>

		<div>
			<a href="${pageContext.request.contextPath}/operatore/proprietari/home" style="text-decoration: none;">Visualizza offerte</a>
		</div>
		<div>
			<a href="${pageContext.request.contextPath}/operatore/fattura" style="text-decoration: none;">Gestione fatture</a>
		</div>
	</div>
	<!-- Allora qui si devono stampare gli appuntamenti -->
	<div style="margin-top: 30px;">
		<div style="margin-left: 15px;">
			<a href="${pageContext.request.contextPath}/operatore/appuntamenti/home" style="text-decoration: none;">Inserisci appuntamento</a>
		</div>
		<%
		
		if(appuntamenti.isEmpty()){%>
		<div class="container" style="padding: 20px">
				<div class="card">
  <div class="card-body">
    <h6 class="display-6" style="margin-left: 15px; text-align: center;">${messaggioAppuntamenti}</h6>
  </div>
</div>
			
		</div>
		
			
		<%}else{%>
		<table class="table table-bordered border-dark">
			<thead>
			<tr>
				<th>Orario</th>
				<th>Ora fine</th>
				<th>Cliente</th>
				<th>Comune</th>
				<th>Indirizzo</th>
				<th>Operazione</th>
			</tr>
			</thead>
			<%for(HomeOperatoreDTO app : appuntamenti){%>
			<tr>
				<td><%=app.getOraInizio()%></td>
				<td><%=app.getOraFine()%></td>
				<td><%=app.getNomeCliente()+" "+app.getCognomeCliente()%></td>
				<td><%=app.getNomeComune()%></td>
				<td><%=app.getVia()+" "+app.getnCivico()%></td>
				<td><%=app.getNomeTipoContratto()%></td>
				<td>
					<button type="button"
					class="btn btn-dark"
					data-bs-toggle="modal"
					data-bs-target="#staticBackdrop"
					data-nome="<%=app.getNomeCliente()%>"
					data-cognome="<%=app.getCognomeCliente()%>"
					data-comune="<%=app.getNomeComune()%>"
					data-cf-cliente="<%=app.getCfCliente()%>"
					data-id-format="<%=app.getIdFormat()%>"
					data-id-immobile="<%=app.getIdImmobile()%>"
					data-id-tipo="<%=app.getIdTipoContratto()%>"
					data-id-cliente="<%=app.getIdCliente()%>"
					onclick='generaModal(this)'>
  						Gestione appuntamento
					</button>
				</td>
				<td>
					<form action="annulla" method="POST">
						<input type="hidden" name="idAppuntamento" value="<%=app.getIdAppuntamento()%>">
						<button class="btn btn-dark">Annulla</button>
					</form>
				</td>
				<td>
					<form action="termina" method="POST">
						<input type="hidden" name="idAppuntamento" value="<%=app.getIdAppuntamento()%>">
						<button class="btn btn-dark">Termina</button>
					</form>	
				</td>
			</tr>
			<%}%>
		</table>
		<%}%>
	</div>
	</div>
<div class="modal fade modal-xl" id="staticBackdrop"  data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h1 class="modal-title fs-5" id="staticBackdropLabel">Gestione appuntamento</h1>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body">
        <div class="wrapper">
				<div class="container" id="generico" class="form-control">
					<div class="row">
						<div class="col">
							<form action="immobile/consulenza/censimento/selCliente" method="GET">
								<input type="hidden" name="idCliente" id="idClienteIns">
								<input type="submit" value="Inserisci immobile"  class="btn btn-secondary">
							</form>
						</div>
						<div class="col">
						<form action="proprietari/ricerca" method="GET">
							<input type="hidden" name="cfCliente" id="cfClienteVisOfferte">
							<input type="submit" value="Visualizza offerte"  class="btn btn-secondary">
						</form>
						</div>
						<div class="col">
						<form action="ricercaClienteContratto" method="GET">
							<input type="hidden" name="cfCliente" id="cfClienteRicOfferte">
							<input type="submit" value="Fai offerta"  class="btn btn-secondary">
						</form>
						</div>
					</div>
				</div>	
				<div class="container" id="preciso">
					<div class="form-control">
						<div class="row">
							<div class="col">
								<form action="ricercaClienteContratto" method="GET">
									<input type="hidden" name="cfCliente" id="cfClienteRicContr">
									<input type="submit" value="Stipula contratto" class="btn btn-secondary">
								</form>
							</div>
							<div class="col">
								<form action="proprietari/ricerca" method="GET">
									<input type="hidden" name="cfCliente" id="cfClienteVisOfferteImm">
									<input type="submit" value="Visualizza offerte"  class="btn btn-secondary">
								</form>
							</div>
						</div>						
					</div>
				</div>
			</div>		
		</div>
		      <div class="modal-footer">
        <button type="button" class="btn btn-light" data-bs-dismiss="modal">Chiudi</button>
      </div>
      </div>
    </div>
  </div>
</div>
	 <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
	<script>

		var myModalEl = document.getElementById("staticBackdrop")
		console.log(myModalEl)
		myModalEl.addEventListener('hidden.bs.modal', function (event) {
				const divPreciso = document.getElementById("preciso")
				divPreciso.style.removeProperty("display")

				const divGenerico = document.getElementById("generico")
				divGenerico.style.removeProperty("display")
		})

		function generaModal(btn){
			console.log(btn.dataset.idFormat)
			    const data = {
						nome: btn.dataset.nome,
						cognome: btn.dataset.cognome,
						comune: btn.dataset.comune,
						indirizzo: btn.dataset.indirizzo,
						inizio: btn.dataset.inizio,
						fine: btn.dataset.fine,
						cfCliente:btn.dataset.cfCliente,
						idFormat:btn.dataset.idFormat,
						idImmobile:btn.dataset.idImmobile,
						idTipo:btn.dataset.idTipo,
						idCliente:btn.dataset.idCliente
   				    };
			console.log(data.nome)
			console.log(data.idImmobile)
			//In base a idImmobile devo cambiare il modal
			const modal = document.getElementById("staticBackdrop")
			
			//Aèppuntamento generico
			if(data.idFormat==3){
				console.log("yea")
				const divPreciso = document.getElementById("preciso")
				divPreciso.style.display = "none"

				const hiddenIdCliente = document.getElementById("idClienteIns")
				hiddenIdCliente.value = data.idCliente

				const cfClienteVisOfferte = document.getElementById("cfClienteVisOfferte")
				cfClienteVisOfferte.value = data.cfCliente

				const cfClienteRicOfferte = document.getElementById("cfClienteRicOfferte")
				cfClienteRicOfferte.value = data.cfCliente

			}
			//Su un appuntamento preciso
			else{
				const divGenerico = document.getElementById("generico")
				divGenerico.style.display = "none"

				//Innanzitutto se è una visita
				//Basta che lo rimando alla pagina dei contratti
				const cfClienteRicContr = document.getElementById("cfClienteRicContr")
				cfClienteRicContr.value = data.cfCliente

				const cfClienteVisOfferteImm = document.getElementById("cfClienteVisOfferteImm")
				cfClienteVisOfferteImm.value = data.cfCliente
			}
		}
	</script>
</body>
</html>