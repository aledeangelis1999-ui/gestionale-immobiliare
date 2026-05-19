import pandas as pd

def get_city_data(df, city : str):
    return df[df["Comune_descrizione"]== city.upper()]

def get_cities(df, regione = "CAMPANIA"):
    campania = df[df["Regione"]==regione]
    return campania["Comune_descrizione"].drop_duplicates().tolist()