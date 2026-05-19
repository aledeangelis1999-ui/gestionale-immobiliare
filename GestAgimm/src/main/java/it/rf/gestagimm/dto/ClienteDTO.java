package it.rf.gestagimm.dto;

public class ClienteDTO {
	String nome;
	String cognome;
	String cf;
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
	public ClienteDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ClienteDTO(String nome, String cognome, String cf) {
		super();
		this.nome = nome;
		this.cognome = cognome;
		this.cf = cf;
	}
	
	
}
