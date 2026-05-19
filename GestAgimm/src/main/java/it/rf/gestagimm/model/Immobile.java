package it.rf.gestagimm.model;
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
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(uniqueConstraints = {
		 @UniqueConstraint(name = "uk_combinazione_campi", columnNames = {"foglio", "particella","subalterno"})
})

public class Immobile {

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idImmobile;
	
	@Column
	private String descrizioneImmobile;
	
	@Column
	private Integer foglio;
	
	@Column
	private Integer particella;
	
	@Column
	private Integer subalterno;
	
	@Column
	private Integer nVani;
	
	@Column
	private Integer nBagni;
	
	@Column
	private Integer pianoImmobile;
	
	@Column
	private Double mqImmobile;
	
	@Column
	private Boolean occupato;
	
	public Boolean getOccupato() {
		return occupato;
	}

	public void setOccupato(Boolean occupato) {
		this.occupato = occupato;
	}

	@OneToMany(mappedBy="immobileContratto")
	private List<Contratto> elencoContrattiImmobile;
	
	@ManyToOne
	@JoinColumn(name="destinazioneUso")
	private DestinazioneUso destinazioneUsoImmobile;
	
	@OneToMany(mappedBy="immobileContiene")
	private List<Contiene> elencoContieneImmobile;
	
	@ManyToOne
	@JoinColumn(name="idIndirizzo")
	private Indirizzo indirizzoImmobile;

	public Immobile(String descrizioneImmobile, Integer foglio, Integer particella, Integer subalterno, Integer nVani,
			Integer nBagni, Integer pianoImmobile, Double mqImmobile, List<Contratto> elencoContrattiImmobile,
			DestinazioneUso destinazioneUsoImmobile, List<Contiene> elencoContieneImmobile,
			Indirizzo indirizzoImmobile, Boolean occupato) {
		super();
		this.descrizioneImmobile = descrizioneImmobile;
		this.foglio = foglio;
		this.particella = particella;
		this.subalterno = subalterno;
		this.nVani = nVani;
		this.nBagni = nBagni;
		this.pianoImmobile = pianoImmobile;
		this.mqImmobile = mqImmobile;
		this.elencoContrattiImmobile = elencoContrattiImmobile;
		this.destinazioneUsoImmobile = destinazioneUsoImmobile;
		this.elencoContieneImmobile = elencoContieneImmobile;
		this.indirizzoImmobile = indirizzoImmobile;
		this.occupato = occupato;
	}

	public Immobile() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getIdImmobile() {
		return idImmobile;
	}

	public void setIdImmobile(Long idImmobile) {
		this.idImmobile = idImmobile;
	}

	public String getDescrizioneImmobile() {
		return descrizioneImmobile;
	}

	public void setDescrizioneImmobile(String descrizioneImmobile) {
		this.descrizioneImmobile = descrizioneImmobile;
	}

	public Integer getFoglio() {
		return foglio;
	}

	public void setFoglio(Integer foglio) {
		this.foglio = foglio;
	}

	public Integer getParticella() {
		return particella;
	}

	public void setParticella(Integer particella) {
		this.particella = particella;
	}

	public Integer getSubalterno() {
		return subalterno;
	}

	public void setSubalterno(Integer subalterno) {
		this.subalterno = subalterno;
	}

	public Integer getnVani() {
		return nVani;
	}

	public void setnVani(Integer nVani) {
		this.nVani = nVani;
	}

	public Integer getnBagni() {
		return nBagni;
	}

	public void setnBagni(Integer nBagni) {
		this.nBagni = nBagni;
	}

	public Integer getPianoImmobile() {
		return pianoImmobile;
	}

	public void setPianoImmobile(Integer pianoImmobile) {
		this.pianoImmobile = pianoImmobile;
	}

	public Double getMqImmobile() {
		return mqImmobile;
	}

	public void setMqImmobile(Double mqImmobile) {
		this.mqImmobile = mqImmobile;
	}

	public List<Contratto> getElencoContrattiImmobile() {
		return elencoContrattiImmobile;
	}

	public void setElencoContrattiImmobile(List<Contratto> elencoContrattiImmobile) {
		this.elencoContrattiImmobile = elencoContrattiImmobile;
	}

	public DestinazioneUso getDestinazioneUsoImmobile() {
		return destinazioneUsoImmobile;
	}

	public void setDestinazioneUsoImmobile(DestinazioneUso destinazioneUsoImmobile) {
		this.destinazioneUsoImmobile = destinazioneUsoImmobile;
	}

	public List<Contiene> getElencoContieneImmobile() {
		return elencoContieneImmobile;
	}

	public void setElencoContieneImmobile(List<Contiene> elencoContieneImmobile) {
		this.elencoContieneImmobile = elencoContieneImmobile;
	}

	public Indirizzo getIndirizzoImmobile() {
		return indirizzoImmobile;
	}

	public void setIndirizzoImmobile(Indirizzo indirizzoImmobile) {
		this.indirizzoImmobile = indirizzoImmobile;
	}
	
}
