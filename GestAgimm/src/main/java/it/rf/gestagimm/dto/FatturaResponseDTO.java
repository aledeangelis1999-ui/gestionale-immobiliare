package it.rf.gestagimm.dto;

import java.time.LocalDate;


public class FatturaResponseDTO {

	private Long idFattura;
	
	private Double importo;
	
	private Boolean saldoVendita;
	
	private LocalDate dataSaldoFattura;
	
	private LocalDate dataEmissioneFattura;
	
	private Long contrattoFattura;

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

	public void setDataEmissioneFattura(LocalDate dataEmissioneFattura) {
		this.dataEmissioneFattura = dataEmissioneFattura;
	}

	public Long getContrattoFattura() {
		return contrattoFattura;
	}

	public void setContrattoFattura(Long contrattoFattura) {
		this.contrattoFattura = contrattoFattura;
	}

	public FatturaResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FatturaResponseDTO(Long idFattura, Double importo, Boolean saldoVendita, LocalDate dataSaldoFattura,
			LocalDate dataEmissioneFattura, Long contrattoFattura) {
		super();
		this.idFattura = idFattura;
		this.importo = importo;
		this.saldoVendita = saldoVendita;
		this.dataSaldoFattura = dataSaldoFattura;
		this.dataEmissioneFattura = dataEmissioneFattura;
		this.contrattoFattura = contrattoFattura;
	}
	
	
}
