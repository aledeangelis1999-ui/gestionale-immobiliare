package it.rf.gestagimm.model;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Indirizzo {

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idIndirizzo;
	
	@Column
	private String via;
	
	@Column
	private String nomeRegione;
	
	@Column
	private Integer nCivico;
	
	@Column
	private Integer CAP;
	
	@Column
	private String nomeComune;
	
	@Column
	private String provincia;
	
	
	//7 Campi
	
	@OneToMany(mappedBy="indirizzoImmobile")
	private List<Immobile> elencoImmobiliIndirizzo;


	public Long getIdIndirizzo() {
		return idIndirizzo;
	}


	public void setIdIndirizzo(Long idIndirizzo) {
		this.idIndirizzo = idIndirizzo;
	}


	public String getVia() {
		return via;
	}


	public void setVia(String via) {
		this.via = via;
	}


	public String getNomeRegione() {
		return nomeRegione;
	}


	public void setNomeRegione(String nomeRegione) {
		this.nomeRegione = nomeRegione;
	}


	public Integer getnCivico() {
		return nCivico;
	}


	public void setnCivico(Integer nCivico) {
		this.nCivico = nCivico;
	}


	public Integer getCAP() {
		return CAP;
	}


	public void setCAP(Integer cAP) {
		CAP = cAP;
	}


	public String getNomeComune() {
		return nomeComune;
	}


	public void setNomeComune(String nomeComune) {
		this.nomeComune = nomeComune;
	}


	public String getProvincia() {
		return provincia;
	}


	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}


	public List<Immobile> getElencoImmobiliIndirizzo() {
		return elencoImmobiliIndirizzo;
	}


	public void setElencoImmobiliIndirizzo(List<Immobile> elencoImmobiliIndirizzo) {
		this.elencoImmobiliIndirizzo = elencoImmobiliIndirizzo;
	}


	public Indirizzo() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Indirizzo(String via, String nomeRegione, Integer nCivico, Integer cAP, String nomeComune, String provincia,
			List<Immobile> elencoImmobiliIndirizzo) {
		super();
		this.via = via;
		this.nomeRegione = nomeRegione;
		this.nCivico = nCivico;
		CAP = cAP;
		this.nomeComune = nomeComune;
		this.provincia = provincia;
		this.elencoImmobiliIndirizzo = elencoImmobiliIndirizzo;
	}	
	
	
}
