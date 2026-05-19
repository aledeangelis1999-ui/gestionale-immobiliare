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
public class StatoOfferta {

	public StatoOfferta() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idStatoOfferta;
	
	@Column
	private String nomeStatoOfferta;
	
	@Column
	private String descrizioneStatoOfferta;
	
	@OneToMany(mappedBy="statoOfferta")
	private List<Offerta> offerteStato;

	public Long getIdStatoOfferta() {
		return idStatoOfferta;
	}

	public void setIdStatoOfferta(Long idStatoOfferta) {
		this.idStatoOfferta = idStatoOfferta;
	}

	public String getNomeStatoOfferta() {
		return nomeStatoOfferta;
	}

	public void setNomeStatoOfferta(String nomeStatoOfferta) {
		this.nomeStatoOfferta = nomeStatoOfferta;
	}

	public String getDescrizioneStatoOfferta() {
		return descrizioneStatoOfferta;
	}

	public void setDescrizioneStatoOfferta(String descrizioneStatoOfferta) {
		this.descrizioneStatoOfferta = descrizioneStatoOfferta;
	}

	public List<Offerta> getOfferteStato() {
		return offerteStato;
	}

	public void setOfferteStato(List<Offerta> offerteStato) {
		this.offerteStato = offerteStato;
	}

	public StatoOfferta(String nomeStatoOfferta, String descrizioneStatoOfferta, List<Offerta> offerteStato) {
		super();
		this.nomeStatoOfferta = nomeStatoOfferta;
		this.descrizioneStatoOfferta = descrizioneStatoOfferta;
		this.offerteStato = offerteStato;
	}
	
	
	
}
