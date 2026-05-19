package it.rf.gestagimm.dto;

import org.hibernate.validator.constraints.UniqueElements;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class OperatoreCreateDTO {
	
	@NotBlank
	private String nome;
	
	@NotBlank
	private String cognome;
	
	@NotBlank
	@UniqueElements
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

	public OperatoreCreateDTO(@NotBlank String nome, @NotBlank String cognome, @NotBlank @UniqueElements String cf,
			Long idCategoria, String nomeCategoria) {
		super();
		this.nome = nome;
		this.cognome = cognome;
		this.cf = cf;
		this.idCategoria = idCategoria;
		this.nomeCategoria = nomeCategoria;
	}

	public OperatoreCreateDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
