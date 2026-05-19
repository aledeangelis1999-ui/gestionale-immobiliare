package it.rf.gestagimm.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class FatturaCreateDTO {

	@NotNull
	private Double importo;
	
	@NotNull
	private LocalDate dataSaldoFattura;
	
	@NotNull
	private Long idContratto;

	public Double getImporto() {
		return importo;
	}

	public void setImporto(Double importo) {
		this.importo = importo;
	}

	public LocalDate getDataSaldoFattura() {
		return dataSaldoFattura;
	}

	public void setDataSaldoFattura(LocalDate dataSaldoFattura) {
		this.dataSaldoFattura = dataSaldoFattura;
	}

	public Long getIdContratto() {
		return idContratto;
	}

	public void setIdContratto(Long idContratto) {
		this.idContratto = idContratto;
	}

	public FatturaCreateDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FatturaCreateDTO(@NotNull Double importo, @NotNull LocalDate dataSaldoFattura, @NotNull Long idContratto) {
		super();
		this.importo = importo;
		this.dataSaldoFattura = dataSaldoFattura;
		this.idContratto = idContratto;
	}
	
	
}
