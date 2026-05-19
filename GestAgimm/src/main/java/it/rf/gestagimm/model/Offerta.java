package it.rf.gestagimm.model;
import java.time.LocalDate;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Offerta {

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idOffetta;
	
	@Column
	private LocalDate dataOfferta;
	
	@Column
	private Double importo;
	
	@ManyToOne
	@JoinColumn(name="idContratto")
	private Contratto contrattoOfferta;
	
	@ManyToOne
	@JoinColumn(name="idStatoOfferta")
	private StatoOfferta statoOfferta;
	
	public Long getIdOffetta() {
		return idOffetta;
	}

	public void setIdOffetta(Long idOffetta) {
		this.idOffetta = idOffetta;
	}

	public LocalDate getDataOfferta() {
		return dataOfferta;
	}

	public void setDataOfferta(LocalDate dataOfferta) {
		this.dataOfferta = dataOfferta;
	}

	public Double getImporto() {
		return importo;
	}

	public void setImporto(Double importo) {
		this.importo = importo;
	}

	public Offerta(LocalDate dataOfferta, Double importo, Contratto contrattoOfferta, StatoOfferta statoOfferta) {
		super();
		this.dataOfferta = dataOfferta;
		this.importo = importo;
		this.contrattoOfferta = contrattoOfferta;
		this.statoOfferta = statoOfferta;
	}

	public StatoOfferta getStatoOfferta() {
		return statoOfferta;
	}

	public void setStatoOfferta(StatoOfferta statoOfferta) {
		this.statoOfferta = statoOfferta;
	}

	public Contratto getContrattoOfferta() {
		return contrattoOfferta;
	}

	public void setContrattoOfferta(Contratto contrattoOfferta) {
		this.contrattoOfferta = contrattoOfferta;
	}

	public Offerta() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Offerta(LocalDate dataOfferta, Double importo, Contratto contrattoOfferta) {
		super();
		this.dataOfferta = dataOfferta;
		this.importo = importo;
		this.contrattoOfferta = contrattoOfferta;
	}
	
	
	
	
}
