<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<style>
.layout {
    display: grid;
    grid-template-columns: 260px 1fr;
    min-height: 100vh;
}
.sidebar {
    border-right: 1px solid #dee2e6;
    padding: 20px 16px;
}
.main {
    padding: 24px;
    display: flex;
    flex-direction: column;
    gap: 20px;
}
.kpi-grid {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 12px;
}
.charts-grid {
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 16px;
}
.chart-card {
    border: 1px solid #dee2e6;
    border-radius: 8px;
    padding: 20px;
}
#zoneChart { display: block; }
</style>
</head>
<body>
    	<div id="header">
            <nav class="navbar navbar-expand-lg bg-body-tertiary" data-bs-theme="dark">
                <div class="container-fluid">
                    <a class="navbar-brand">Agenzia immobiliare</a>
                    
                        <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                            <li class="nav-item" style="cursor: pointer;">
                               <a class="nav-link" href="${pageContext.request.contextPath}/operatore/home">Home</a>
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
		
		


<div class="layout"> 
  <aside class="sidebar">
    <!-- ricerca , radio ,bottone -->
    				<div class="form-control" style="margin-top: 20px; margin-bottom: 20px">
					<label for="exampleDataList" class="form-label">Ricerca proprietario per codice fiscale</label>
					<input class="form-control" list="cities" id="citySelect" placeholder="Ricerca città...">
					<datalist id="cities">
		
					</datalist>
				</div>
		
		
		  <input type="radio" name ="opt" id="byZone"> Per zona<br>
		  <input type="radio" name ="opt" id="byType"> Per tipologia<br>
		
			<input type="submit" onclick="loadData()">
  </aside>
  <main class="main">
	<div class="kpi-grid">
	    <div class="kpi-card">
	        <p class="kpi-label">Prezzo medio città</p>
	        <p class="kpi-value" id="kpi-avg">—</p>
	        <p class="kpi-sub">€/mq</p>
	    </div>
	    <div class="kpi-card">
	        <p class="kpi-label">Zona più cara / economica</p>
	        <p class="kpi-value" id="kpi-zones">—</p>
	        <p class="kpi-sub" id="kpi-zones-names"></p>
	    </div>
	    <div class="kpi-card">
	        <p class="kpi-label">Range prezzi</p>
	        <p class="kpi-value" id="kpi-range">—</p>
	        <p class="kpi-sub">min – max €/mq</p>
	    </div>
	    <div class="kpi-card">
	        <p class="kpi-label">Tipologia dominante</p>
	        <p class="kpi-value" id="kpi-type">—</p>
	    </div>
	</div>
    <div class="charts-grid">
		<div class="chart-card">
		    <div class="chart-header">
		        <p class="chart-title">Prezzo medio per zona</p>
		        <p class="chart-subtitle">€/mq per zona</p>
		    </div>
		    <div style="overflow-y: auto; max-height: 400px;">
		        <div id="zoneChartWrapper" style="position: relative; width: 100%;">
		            <canvas id="zoneChart"></canvas>
		        </div>
		    </div>
		</div>
	<div class="chart-card">
	    <div class="chart-header">
	        <p class="chart-title">Distribuzione per tipologia</p>
	        <p class="chart-subtitle">Percentuale sul totale</p>
	    </div>
	    <div style="position: relative; height: 300px; width: 100%;">
	        <canvas id="typeChart"></canvas>
	    </div>
	</div>
    </div>
  </main>

</div>




<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
<script>
let chart
let typeChart;
document.addEventListener("DOMContentLoaded", () => {
    getCities();
});

function getCities(){

    //Fetch a api per città
    fetch("http://127.0.0.1:8000/cities", {
        method:"GET"
    }).then(Response=>Response.json())
    .then(Data=>{
        riempiDataList(Data)
    })
}
function riempiDataList(data){

    const datalist = document.getElementById("cities");

    datalist.innerHTML = "";

    data.forEach(city => {
    	const result = city.toLowerCase().replace(/\b\w/g, s => s.toUpperCase());
	
        const option = document.createElement("option");
        option.value = result;

        datalist.appendChild(option);
    });
}
function initTypeChart(){

    const ctx = document.getElementById("typeChart");

    typeChart = new Chart(ctx, {
        type: "doughnut",
        data: {
            labels: [],
            datasets: [{
                label: "Tipologie immobili",
                data: [],
                backgroundColor: [
                    "#4e79a7",
                    "#f28e2b",
                    "#e15759",
                    "#76b7b2",
                    "#59a14f"
                ]
            }]
        }
    });
}

function destroyZoneChart() {
    if (chart) {
        chart.destroy();
        chart = null;
    }
}

function destroyTypeChart() {
    if (typeChart) {
        typeChart.destroy();
        typeChart = null;
    }
}
function loadData() {

    const city = document.getElementById("citySelect").value;
    const byZone = document.getElementById("byZone").checked;
    const byType = document.getElementById("byType").checked;

    let url = `http://docs_api:8000/city/`
    let urlOverview = `http://docs_api:8000/dashboard/`
    url += city
    urlOverview += city
    
    console.log(urlOverview)
    
    //Ancora prima di fare tutto fetch sulla città
    fetch(urlOverview).then(r=>r.json())
    .then(data=>updateKPI(data));
    
    if (byZone) url += "/zones";
    if (byType) url += "/types";
	console.log(url)
	
    fetch(url)
        .then(r => r.json())
        .then(data => {
            if (byZone) {
                destroyZoneChart();   
                renderZoneChart(data);
            }

            if (byType) {
                destroyTypeChart();        
                renderTypeChart(data);
            }
		});
}
function renderTypeChart(data) {

    const labels = Object.keys(data);
    const values = Object.values(data);


    destroyTypeChart();

    const ctx = document.getElementById("typeChart").getContext("2d");

    typeChart = new Chart(ctx, {
        type: "doughnut",
        data: {
            labels,
            datasets: [{
                data: values,
                backgroundColor: [
                    "#4e79a7",
                    "#f28e2b",
                    "#e15759",
                    "#76b7b2",
                    "#59a14f"
                ]
            }]
        }, options: {
            responsive: true,
            maintainAspectRatio: false,
            layout: {
                padding: 10
            }
        }
    });
}
function renderZoneChart(data) {
    const labels = data.map(x => x.name);
    const values = data.map(x => Number(x.avg_price));

    destroyZoneChart();

    const rowHeight = 32;
    const dynamicHeight = Math.max(labels.length * rowHeight, 300);
    document.getElementById("zoneChartWrapper").style.height = dynamicHeight + "px";

    const ctx = document.getElementById("zoneChart").getContext("2d");

    chart = new Chart(ctx, {
        type: "bar",
        data: {
            labels,
            datasets: [{
                label: "Prezzo medio €/mq",
                data: values,
                backgroundColor: "#4e79a7"
            }]
        },
        options: {
            indexAxis: "y",       
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: { display: false }
            },
            scales: {
                x: {
                    ticks: { font: { size: 11 } }
                },
                y: {
                    ticks: {
                        font: { size: 11 },
                        autoSkip: false  
                    }
                }
            }
        }
    });
}
function updateDashboard(data){

    renderZoneChart(
        Object.keys(data.zones),
        Object.values(data.zones)
    );

    renderTypeChart(
        Object.keys(data.types),
        Object.values(data.types)
    );
}
function updateKPI(data) {
    const avg = Math.round(data.overview.avg_price);
    const min = data.overview.min_price;
    const max = data.overview.max_price;

    const zones = data.zones.slice().sort(function(a, b) {
        return a.avg_price - b.avg_price;
    });
    const cheapest = zones[0];
    const priciest = zones[zones.length - 1];

    const types = Object.entries(data.types).sort(function(a, b) {
        return b[1] - a[1];
    });
    const dominantType = types[0][0];

    document.getElementById("kpi-avg").textContent = "€ " + avg;
    document.getElementById("kpi-zones").textContent = "▲ " + priciest.name+ "  /  ▼ " + cheapest.name;
   // document.getElementById("kpi-zones-names").textContent =
   //     priciest.name.split(",")[0] + " / " + cheapest.name.split(",")[0];
    document.getElementById("kpi-range").textContent = "€ " + min + " – € " + max;
    document.getElementById("kpi-type").textContent = dominantType;
}
</script>
</body>
</html>