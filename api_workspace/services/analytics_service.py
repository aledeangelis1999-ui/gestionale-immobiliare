def city_overview(df_city):
    return {
        "avg_price": df_city["avg_price"].mean(),
        "min_price": df_city["avg_price"].min(),
        "max_price": df_city["avg_price"].max(),
        "count": len(df_city)
    }
def by_type(df_city):
    return df_city.groupby("Descr_Tipologia")["avg_price"].mean().to_dict()

def by_zone(df_city, zone_mapping):

    grouped = (
        df_city.groupby("Zona")["avg_price"]
        .mean()
        .to_dict()
    )

    city = df_city["Comune_descrizione"].iloc[0]

    result = []

    for code, value in grouped.items():

        result.append({
            "code": code,
            "name": zone_mapping.get((city, code), code),
            "avg_price": round(value, 2)
        })

    return result

def city_dashboard(df_city, zone_mapping):
    return {
        "overview": city_overview(df_city),
        "zones": by_zone(df_city, zone_mapping),
        "types": by_type(df_city)
    }