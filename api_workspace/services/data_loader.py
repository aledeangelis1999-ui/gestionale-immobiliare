import pandas as pd

def load_data():
    df = pd.read_csv("data/2018-2/QI_294577_1_20182_VALORI.csv", sep=";", skiprows=1)
    df["avg_price"] = (df["Compr_min"] + df["Compr_max"]) / 2
    return df

def load_zones():
    zones = pd.read_csv(
        "data/2018-2/QI_294577_1_20182_ZONE.csv",
        sep=";",
        encoding="UTF-8"
    )
    zones["Zona_Descr"] = (
        zones["Zona_Descr"]
        .astype(str)
        .str.replace("'", "")
        .str.strip()
    )

    return zones

def build_zone_mapping(zones_df):

    mapping = {}

    for _, row in zones_df.iterrows():

        key = (
            row["Comune_descrizione"],
            row["Zona"]
        )

        mapping[key] = row["Zona_Descr"]

    return mapping
