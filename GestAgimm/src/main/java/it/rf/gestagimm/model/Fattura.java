package it.rf.gestagimm.model;
import java.time.LocalDate;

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
public class Fattura {

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idFattura;
	
	@Column
	private Double importo;
	
	@Column
	private Boolean saldoVendita;
	
	@Column
	private LocalDate dataSaldoFattura;
	
	@Column
	private LocalDate dataEmissioneFattura;
	
	@ManyToOne
	@JoinColumn(name="idContratto")
	private Contratto contrattoFattura;

	public Long getIdFattura() {
		return idFattura;
	}

	public void setIdFattura(Long idFattura) {
		this.idFattura = idFattura;
	}

	public Double getImporto() {
		return importo;
	}

	public void setImporto(Double importo) {
		this.importo = importo;
	}

	public Boolean getSaldoVendita() {
		return saldoVendita;
	}

	public void setSaldoVendita(Boolean saldoVendita) {
		this.saldoVendita = saldoVendita;
	}

	public LocalDate getDataSaldoFattura() {
		return dataSaldoFattura;
	}

	public void setDataSaldoFattura(LocalDate dataSaldoFattura) {
		this.dataSaldoFattura = dataSaldoFattura;
	}

	public LocalDate getDataEmissioneFattura() {
		return dataEmissioneFattura;
	}

	public Fattura(Double importo, Boolean saldoVendita, LocalDate dataSaldoFattura,
			LocalDate dataEmissioneFattura, Contratto contrattoFattura) {
		super();
		this.importo = importo;
		this.saldoVendita = saldoVendita;
		this.dataSaldoFattura = dataSaldoFattura;
		this.dataEmissioneFattura = dataEmissioneFattura;
		this.contrattoFattura = contrattoFattura;
	}

	public void setDataEmissioneFattura(LocalDate dataEmissioneFattura) {
		this.dataEmissioneFattura = dataEmissioneFattura;
	}

	public Contratto getContrattoFattura() {
		return contrattoFattura;
	}

	public void setContrattoFattura(Contratto contrattoFattura) {
		this.contrattoFattura = contrattoFattura;
	}
	
	
}
