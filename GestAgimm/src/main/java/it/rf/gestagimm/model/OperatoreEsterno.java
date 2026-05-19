package it.rf.gestagimm.model;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class OperatoreEsterno {
	
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idOperatoreEsterno;
	
	@Column
	private String nomeOperatoreEsterno;
	
	@Column
	private String cognomeOperatoreEsterno;
	
	@Column
	private String cfOperatoreEsterno;
	
	@OneToMany(mappedBy="opEsterno")
	private List<Collaborazione> collaborazioniIOperatore;

	public Long getIdOperatoreEsterno() {
		return idOperatoreEsterno;
	}

	public void setIdOperatoreEsterno(Long idOperatoreEsterno) {
		this.idOperatoreEsterno = idOperatoreEsterno;
	}

	public String getNomeOperatoreEsterno() {
		return nomeOperatoreEsterno;
	}

	public void setNomeOperatoreEsterno(String nomeOperatoreEsterno) {
		this.nomeOperatoreEsterno = nomeOperatoreEsterno;
	}

	public String getCognomeOperatoreEsterno() {
		return cognomeOperatoreEsterno;
	}

	public void setCognomeOperatoreEsterno(String cognomeOperatoreEsterno) {
		this.cognomeOperatoreEsterno = cognomeOperatoreEsterno;
	}

	public String getCfOperatoreEsterno() {
		return cfOperatoreEsterno;
	}

	public void setCfOperatoreEsterno(String cfOperatoreEsterno) {
		this.cfOperatoreEsterno = cfOperatoreEsterno;
	}

	public List<Collaborazione> getCollaborazioniIOperatore() {
		return collaborazioniIOperatore;
	}

	public void setCollaborazioniIOperatore(List<Collaborazione> collaborazioniIOperatore) {
		this.collaborazioniIOperatore = collaborazioniIOperatore;
	}

	public OperatoreEsterno() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OperatoreEsterno(String nomeOperatoreEsterno, String cognomeOperatoreEsterno, String cfOperatoreEsterno,
			List<Collaborazione> collaborazioniIOperatore) {
		super();
		this.nomeOperatoreEsterno = nomeOperatoreEsterno;
		this.cognomeOperatoreEsterno = cognomeOperatoreEsterno;
		this.cfOperatoreEsterno = cfOperatoreEsterno;
		this.collaborazioniIOperatore = collaborazioniIOperatore;
	}
	
	
	
}
