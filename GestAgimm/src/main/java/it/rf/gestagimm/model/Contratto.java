package it.rf.gestagimm.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Contratto {

	@Id
	@Column
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idContratto;
	
	@Column
	private LocalDate dataStipula;
	
	@Column
	private Integer importo;
	
	@Column
	private LocalDate dataFineContratto;
	
	@Column
	private Double percentualeConcordata;
	
	@OneToMany(mappedBy="contrattoFattura")
	private List<Fattura> elencoFattureContratto;
	
	@OneToMany(mappedBy="contrattoOfferta")
	private List<Offerta> offerteContratto;
	
	@ManyToOne
	@JoinColumn(name="idTipoContratto")
	private TipoContratto tipoContrattoC;
	
	@OneToMany(mappedBy="contrattoContrae")
	private List<Contrae> elencoContrae;
	
	@ManyToOne
	@JoinColumn(name="idImmobile")
	private Immobile immobileContratto;
	
	@OneToMany(mappedBy="contrattoCollaborazione")
	private List<Collaborazione> collaborazioniContratto;
	
	@ManyToOne
	@JoinColumn(name="idStatoContratto")
	private StatoContratto statoContratto;

	
	
	


	public Contratto(LocalDate dataStipula, Integer importo, LocalDate dataFineContratto, Double percentualeConcordata,
			List<Fattura> elencoFattureContratto, List<Offerta> offerteContratto, TipoContratto tipoContrattoC,
			List<Contrae> elencoContrae, Immobile immobileContratto, List<Collaborazione> collaborazioniContratto,
			StatoContratto statoContratto) {
		super();
		this.dataStipula = dataStipula;
		this.importo = importo;
		this.dataFineContratto = dataFineContratto;
		this.percentualeConcordata = percentualeConcordata;
		this.elencoFattureContratto = elencoFattureContratto;
		this.offerteContratto = offerteContratto;
		this.tipoContrattoC = tipoContrattoC;
		this.elencoContrae = elencoContrae;
		this.immobileContratto = immobileContratto;
		this.collaborazioniContratto = collaborazioniContratto;
		this.statoContratto = statoContratto;
	}

	public Integer getImporto() {
		return importo;
	}

	public void setImporto(Integer importo) {
		this.importo = importo;
	}

	public Contratto(LocalDate dataStipula, LocalDate dataFineContratto, Double percentualeConcordata,
			List<Fattura> elencoFattureContratto, List<Offerta> offerteContratto, TipoContratto tipoContrattoC,
			List<Contrae> elencoContrae, Immobile immobileContratto, List<Collaborazione> collaborazioniContratto,
			StatoContratto statoContratto) {
		super();
		this.dataStipula = dataStipula;
		this.dataFineContratto = dataFineContratto;
		this.percentualeConcordata = percentualeConcordata;
		this.elencoFattureContratto = elencoFattureContratto;
		this.offerteContratto = offerteContratto;
		this.tipoContrattoC = tipoContrattoC;
		this.elencoContrae = elencoContrae;
		this.immobileContratto = immobileContratto;
		this.collaborazioniContratto = collaborazioniContratto;
		this.statoContratto = statoContratto;
	}

	public StatoContratto getStatoContratto() {
		return statoContratto;
	}

	public void setStatoContratto(StatoContratto statoContratto) {
		this.statoContratto = statoContratto;
	}

	public Long getIdContratto() {
		return idContratto;
	}

	public void setIdContratto(Long idContratto) {
		this.idContratto = idContratto;
	}

	public LocalDate getDataStipula() {
		return dataStipula;
	}

	public void setDataStipula(LocalDate dataStipula) {
		this.dataStipula = dataStipula;
	}

	public LocalDate getDataFineContratto() {
		return dataFineContratto;
	}

	public void setDataFineContratto(LocalDate dataFineContratto) {
		this.dataFineContratto = dataFineContratto;
	}

	public List<Fattura> getElencoGestioneContratto() {
		return elencoFattureContratto;
	}

	public Double getPercentualeConcordata() {
		return percentualeConcordata;
	}

	public void setPercentualeConcordata(Double percentualeConcordata) {
		this.percentualeConcordata = percentualeConcordata;
	}

	public List<Fattura> getElencoFattureContratto() {
		return elencoFattureContratto;
	}

	public void setElencoFattureContratto(List<Fattura> elencoFattureContratto) {
		this.elencoFattureContratto = elencoFattureContratto;
	}

	public void setElencoGestioneContratto(List<Fattura> elencoFattureContratto) {
		this.elencoFattureContratto = elencoFattureContratto;
	}

	public List<Offerta> getOfferteContratto() {
		return offerteContratto;
	}

	public void setOfferteContratto(List<Offerta> offerteContratto) {
		this.offerteContratto = offerteContratto;
	}

	public TipoContratto getTipoContrattoC() {
		return tipoContrattoC;
	}

	public void setTipoContrattoC(TipoContratto tipoContrattoC) {
		this.tipoContrattoC = tipoContrattoC;
	}

	public List<Contrae> getElencoContrae() {
		return elencoContrae;
	}

	public void setElencoContrae(List<Contrae> elencoContrae) {
		this.elencoContrae = elencoContrae;
	}

	public Immobile getImmobileContratto() {
		return immobileContratto;
	}

	public void setImmobileContratto(Immobile immobileContratto) {
		this.immobileContratto = immobileContratto;
	}

	public List<Collaborazione> getCollaborazioniContratto() {
		return collaborazioniContratto;
	}

	public void setCollaborazioniContratto(List<Collaborazione> collaborazioniContratto) {
		this.collaborazioniContratto = collaborazioniContratto;
	}

	public Contratto(LocalDate dataStipula, LocalDate dataFineContratto, List<Fattura> elencoFattureContratto,
			List<Offerta> offerteContratto, TipoContratto tipoContrattoC, List<Contrae> elencoContrae,
			Immobile immobileContratto, List<Collaborazione> collaborazioniContratto, StatoContratto st) {
		super();
		this.dataStipula = dataStipula;
		this.dataFineContratto = dataFineContratto;
		this.elencoFattureContratto = elencoFattureContratto;
		this.offerteContratto = offerteContratto;
		this.tipoContrattoC = tipoContrattoC;
		this.elencoContrae = elencoContrae;
		this.immobileContratto = immobileContratto;
		this.collaborazioniContratto = collaborazioniContratto;
		this.statoContratto = st;
	}

	public Contratto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
