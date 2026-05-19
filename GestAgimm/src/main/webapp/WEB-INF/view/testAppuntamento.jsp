<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.ArrayList"
    import="java.util.HashMap"
    import="it.rf.gestagimm.model.FasciaOraria"
    import="it.rf.gestagimm.model.Appuntamento"
    import="java.util.stream.Collectors"
    import="java.util.Set"
    import="java.util.Map"
    import="java.util.List"
    import="java.time.LocalDate"%>
    <%@ taglib uri = "http://java.sun.com/jsp/jstl/core" prefix = "c" %>
    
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
		
<%ArrayList<HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>>>  dispon = (ArrayList<HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>>>) request.getAttribute("dispon"); 
  LocalDate date = (LocalDate) request.getAttribute("date");	
  //List<Appuntamento> appuntamenti = (List<Appuntamento>) request.getAttribute("appuntamenti");
	if(dispon!=null) {%>
		<div style="margin-top: 10px; width: 50%; float: right;">
		<h3>Fasce orarie disponibili</h3>
    <%for(HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>> mappa : dispon) {%>
    <div style="margin-top: 30px">
        <%for(Map.Entry<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>> entry : mappa.entrySet()) {

            ArrayList<FasciaOraria> intervalli = entry.getKey();
            ArrayList<FasciaOraria> orariDisponibili = entry.getValue();
			
            out.print("Fascia: ");
            //Qui stampa di intervalli
            for(FasciaOraria f : intervalli) {
%>
  				<%=f.getOrario()%> 
<%
            }
			
            //Qui stampa di orari
            %>
            <form action="${pageContext.request.contextPath}/operatore/immobile/prenotalo" method="POST">
            <select name='oraInizio'>
            <%for(FasciaOraria f : orariDisponibili) {
%>
                	<option value="<%=f.getOrario()%>"><%=f.getOrario()%></option>
<%
            }%>
            </select>
            
            
            <select name='oraFine'>
            <%for(FasciaOraria f : orariDisponibili) {%>
                	<option value="<%=f.getOrario().plusMinutes(15)%>"><%=f.getOrario().plusMinutes(15)%></option>
<%
            }%>
            </select>
            <input type="hidden" value="<%=date%>" name="date">
            <input type="submit">
            </form>
            
        <%}%>
        </div>
    <%}%>
    </div>
    <div style="width: 50%; left: 0">
    <!-- Appuntamenti -->
    <h1>Appuntamenti in giornata</h1>
    	<table border=1>
    		<tr>
    			<th>Ora Inizio</th>
    			<th>Ora Fine</th>
    		</tr>
    	<c:forEach var="app" items="${appuntamenti}">
    		<tr>
    			<td>${app.oraInizio}</td>
    			<td>${app.oraFine}</td>
    		</tr>
    	</c:forEach>
    	</table>
    </div>
<%}else{%>
	<!-- Form scelta data -->
	<form action="selezionaData" method="POST">
	
		<input type="date" value="<%=LocalDate.now()%>" name="date">
		<input type="submit">
	</form>
<%}%>
</div>
</body>
</html>