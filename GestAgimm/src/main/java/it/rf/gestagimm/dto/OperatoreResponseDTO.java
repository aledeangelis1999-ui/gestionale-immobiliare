package it.rf.gestagimm.dto;

import org.hibernate.validator.constraints.UniqueElements;

import jakarta.validation.constraints.NotBlank;

public class OperatoreResponseDTO {
	
	private Long idOperatore;
	
	
	public Long getIdOperatore() {
		return idOperatore;
	}

	public void setIdOperatore(Long idOperatore) {
		this.idOperatore = idOperatore;
	}

	private String nome;
	
	private String cognome;
	
	private String cf;
	
	private Long idCategoria;
	
	private String nomeCategoria;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getCf() {
		return cf;
	}

	public void setCf(String cf) {
		this.cf = cf;
	}

	public Long getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(Long idCategoria) {
		this.idCategoria = idCategoria;
	}

	public String getNomeCategoria() {
		return nomeCategoria;
	}

	public void setNomeCategoria(String nomeCategoria) {
		this.nomeCategoria = nomeCategoria;
	}

	public OperatoreResponseDTO(Long idOperatore, String nome, String cognome, String cf,
			Long idCategoria, String nomeCategoria) {
		super();
		this.idOperatore=idOperatore;
		this.nome = nome;
		this.cognome = cognome;
		this.cf = cf;
		this.idCategoria = idCategoria;
		this.nomeCategoria = nomeCategoria;
	}

	public OperatoreResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
}
