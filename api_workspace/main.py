from fastapi import FastAPI
from schemas import Fattura
from services.data_loader import load_data, load_zones, build_zone_mapping
from services.city_service import get_city_data, get_cities
from services.analytics_service import city_overview, by_type, by_zone, city_dashboard
import pdfkit
from fastapi.responses import Response
from fastapi.middleware.cors import CORSMiddleware
import pandas as pd

app = FastAPI()

df = load_data()
zones = load_zones()
zone_mapping = build_zone_mapping(zones)
app.add_middleware(
    CORSMiddleware,
    allow_origins=[
        "http://localhost:8080",
        "http://127.0.0.1:8080",
    ],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

@app.get("/dashboard/{city}")
def get_dashboard(city : str):
    df_city = get_city_data(df, city)
    return city_dashboard(df_city, zone_mapping)

@app.get("/cities")
def get_city_names():
    return get_cities(df)

@app.get("/city/{city}")
def city(city: str):
    df_city = get_city_data(df, city)
    return city_overview(df_city)

@app.get("/city/{city}/types")
def types(city: str):
    df_city = get_city_data(df, city)
    return by_type(df_city)

@app.get("/city/{city}/zones")
def zones(city: str):
    df_city = get_city_data(df, city)
    return by_zone(df_city, zone_mapping)

@app.get('/')
def test():
    return "test"

@app.post('/genera')
def genera_fattura(request: Fattura):
    path_wkhtmltopdf = "/usr/bin/wkhtmltopdf"

    config = pdfkit.configuration(wkhtmltopdf=path_wkhtmltopdf)

    #Generazione del file
    html_content = f"""
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Fattura</title>
                        <style>
                            body {{
                                font-family: Arial, sans-serif;
                                margin: 40px;
                                color: #333;
                            }}
                            .header {{
                                display: flex;
                                justify-content: space-between;
                            }}
                            .title {{
                                font-size: 28px;
                                font-weight: bold;
                                color: #2c3e50;
                            }}
                        </style>
                    </head>
                    <body>
                        <div class="title">
                            <p>Data emissione fattura</p>
                            <p>{request.data_emissione_fattura}</p>
                                <div class="header">
                                    <h1>Cliente</h1>
                                    <p>{request.nome_proprietario}</p>
                                    <p>{request.cognome_proprietario}</p>
                                    <p>{request.cf_proprietario}</p>
                                </div>
                        </div>

                        <div class="body">
                            <div class="section">
                                <strong>Descrizione</strong>
                                <p>
                                    Provvigione per intermediazione immobiliare relativa alla compravendita
                                    dell’immobile sito in:<br>
                                    <strong>{request.via} {request.nome_comune}</strong><br>
                                    Percentuale: % {request.percentuale}
                                </p>
                            </div>
                        </div>
                    </body>
                    </html>
                    """
    
    pdf = pdfkit.from_string(html_content, False, configuration=config)
    
    
    return Response(
        content=pdf,
        media_type="application/pdf",
        headers={
            "Content-Disposition": "inline; filename=fattura.pdf"
        }
    )

