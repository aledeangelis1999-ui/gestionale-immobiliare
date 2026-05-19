from pydantic import BaseModel

class Fattura(BaseModel):
    importo : float
    data_saldo_fattura : str
    data_emissione_fattura : str
    nome_proprietario : str
    cognome_proprietario : str
    cf_proprietario : str
    id_contratto : int
    via : str
    nome_comune : str
    percentuale : float

def get_id_contratto(self):
    return self.id_contratto
