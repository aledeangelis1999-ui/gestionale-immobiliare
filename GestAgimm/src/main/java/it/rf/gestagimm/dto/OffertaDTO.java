package it.rf.gestagimm.dto;

import java.time.LocalDate;

public class OffertaDTO {
	
	private Long idCliente;
	private String nomeCliente;
	private String cognomeCliente;
	private String cfCliente;
	private Long idOfferta;
	private Long idContratto;
	private Double importo;
	private LocalDate dataOfferta;
	private LocalDate dataEmissioneFattura;
	private String via;
	private String nomeComune;
	private Double percentuale;
	public Long getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}
	public String getNomeCliente() {
		return nomeCliente;
	}
	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}
	public String getCognomeCliente() {
		return cognomeCliente;
	}
	public void setCognomeCliente(String cognomeCliente) {
		this.cognomeCliente = cognomeCliente;
	}
	public String getCfCliente() {
		return cfCliente;
	}
	public void setCfCliente(String cfCliente) {
		this.cfCliente = cfCliente;
	}
	public Long getIdOfferta() {
		return idOfferta;
	}
	public void setIdOfferta(Long idOfferta) {
		this.idOfferta = idOfferta;
	}
	public Long getIdContratto() {
		return idContratto;
	}
	public void setIdContratto(Long idContratto) {
		this.idContratto = idContratto;
	}
	public Double getImporto() {
		return importo;
	}
	public void setImporto(Double importo) {
		this.importo = importo;
	}
	public LocalDate getDataOfferta() {
		return dataOfferta;
	}
	public void setDataOfferta(LocalDate dataOfferta) {
		this.dataOfferta = dataOfferta;
	}
	public LocalDate getDataEmissioneFattura() {
		return dataEmissioneFattura;
	}
	public void setDataEmissioneFattura(LocalDate dataEmissioneFattura) {
		this.dataEmissioneFattura = dataEmissioneFattura;
	}
	public String getVia() {
		return via;
	}
	public void setVia(String via) {
		this.via = via;
	}
	public String getNomeComune() {
		return nomeComune;
	}
	public void setNomeComune(String nomeComune) {
		this.nomeComune = nomeComune;
	}
	public Double getPercentuale() {
		return percentuale;
	}
	public void setPercentuale(Double percentuale) {
		this.percentuale = percentuale;
	}
	public OffertaDTO(Long idCliente, String nomeCliente, String cognomeCliente, String cfCliente, Long idOfferta,
			Long idContratto, Double importo, LocalDate dataOfferta, LocalDate dataEmissioneFattura, String via,
			String nomeComune, Double percentuale) {
		super();
		this.idCliente = idCliente;
		this.nomeCliente = nomeCliente;
		this.cognomeCliente = cognomeCliente;
		this.cfCliente = cfCliente;
		this.idOfferta = idOfferta;
		this.idContratto = idContratto;
		this.importo = importo;
		this.dataOfferta = dataOfferta;
		this.dataEmissioneFattura = dataEmissioneFattura;
		this.via = via;
		this.nomeComune = nomeComune;
		this.percentuale = percentuale;
	}
	public OffertaDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
}
