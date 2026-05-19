package it.rf.gestagimm.dto;

import java.time.LocalTime;

public class HomeOperatoreDTO {
	
	Long idAppuntamento;
	LocalTime oraInizio;
	LocalTime oraFine;
	Long idCliente;
	Long idImmobile;
	Long idTipoContratto;
	String nomeTipoContratto;
	Long idFormat;
	String nomeCliente;
	String cognomeCliente;
	String cfCliente;
	String via;
	String nomeComune;
	Integer nCivico;
	public Long getIdAppuntamento() {
		return idAppuntamento;
	}
	public void setIdAppuntamento(Long idAppuntamento) {
		this.idAppuntamento = idAppuntamento;
	}
	public LocalTime getOraInizio() {
		return oraInizio;
	}
	public void setOraInizio(LocalTime oraInizio) {
		this.oraInizio = oraInizio;
	}
	public LocalTime getOraFine() {
		return oraFine;
	}
	public void setOraFine(LocalTime oraFine) {
		this.oraFine = oraFine;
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
	public Integer getnCivico() {
		return nCivico;
	}
	public void setnCivico(Integer nCivico) {
		this.nCivico = nCivico;
	}
	public HomeOperatoreDTO(Long idAppuntamento, LocalTime oraInizio, LocalTime oraFine, String nomeCliente,
			String cognomeCliente, String via, String nomeComune, Integer nCivico) {
		super();
		this.idAppuntamento = idAppuntamento;
		this.oraInizio = oraInizio;
		this.oraFine = oraFine;
		this.nomeCliente = nomeCliente;
		this.cognomeCliente = cognomeCliente;
		this.via = via;
		this.nomeComune = nomeComune;
		this.nCivico = nCivico;
	}
	
	
	public HomeOperatoreDTO(Long idAppuntamento, LocalTime oraInizio, LocalTime oraFine, Long idCliente,
			Long idImmobile, Long idTipoContratto, String nomeTipoContratto, Long idFormat, String nomeCliente, String cognomeCliente, String cfCliente, String via,
			String nomeComune, Integer nCivico) {
		super();
		this.idAppuntamento = idAppuntamento;
		this.oraInizio = oraInizio;
		this.oraFine = oraFine;
		this.idCliente = idCliente;
		this.idImmobile = idImmobile;
		this.idTipoContratto = idTipoContratto;
		this.nomeTipoContratto = nomeTipoContratto;
		this.idFormat = idFormat;
		this.nomeCliente = nomeCliente;
		this.cognomeCliente = cognomeCliente;
		this.via = via;
		this.nomeComune = nomeComune;
		this.nCivico = nCivico;
		this.cfCliente = cfCliente;
	}
	public String getNomeTipoContratto() {
		return nomeTipoContratto;
	}
	public void setNomeTipoContratto(String nomeTipoContratto) {
		this.nomeTipoContratto = nomeTipoContratto;
	}
	public Long getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}
	public Long getIdImmobile() {
		return idImmobile;
	}
	public void setIdImmobile(Long idImmobile) {
		this.idImmobile = idImmobile;
	}
	public Long getIdTipoContratto() {
		return idTipoContratto;
	}
	public void setIdTipoContratto(Long idTipoContratto) {
		this.idTipoContratto = idTipoContratto;
	}
	public Long getIdFormat() {
		return idFormat;
	}
	public void setIdFormat(Long idFormat) {
		this.idFormat = idFormat;
	}
	public String getCfCliente() {
		return cfCliente;
	}
	public void setCfCliente(String cfCliente) {
		this.cfCliente = cfCliente;
	}
	public HomeOperatoreDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
}
