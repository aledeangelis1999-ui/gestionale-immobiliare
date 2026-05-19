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
public class Cliente {
	
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idCliente;
	
	@OneToMany(mappedBy="clienteContrae")
	private List<Contrae> contrattazioniCliente;
	
	
	@Column
	private String nomeCliente;
	
	@Column
	private String cognomeCliente;
	
	@Column(unique=true)
	private String userCliente;
	
	@Column
	private String passwordCliente;
	
	@Column(unique=true)
	private String cfCliente;
	
	@Column
	private Boolean disattivo;

	public Boolean getDisattivo() {
		return disattivo;
	}

	public void setDisattivo(Boolean disattivo) {
		this.disattivo = disattivo;
	}

	public Cliente(List<Contrae> contrattazioniCliente, String nomeCliente, String cognomeCliente, String userCliente,
			String passwordCliente, String cfCliente) {
		super();
		this.contrattazioniCliente = contrattazioniCliente;
		this.nomeCliente = nomeCliente;
		this.cognomeCliente = cognomeCliente;
		this.userCliente = userCliente;
		this.passwordCliente = passwordCliente;
		this.cfCliente = cfCliente;
	}

	public Cliente() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public List<Contrae> getContrattazioniCliente() {
		return contrattazioniCliente;
	}

	public void setContrattazioniCliente(List<Contrae> contrattazioniCliente) {
		this.contrattazioniCliente = contrattazioniCliente;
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

	public String getUserCliente() {
		return userCliente;
	}

	public void setUserCliente(String userCliente) {
		this.userCliente = userCliente;
	}

	public String getPasswordCliente() {
		return passwordCliente;
	}

	public void setPasswordCliente(String passwordCliente) {
		this.passwordCliente = passwordCliente;
	}

	public String getCfCliente() {
		return cfCliente;
	}

	public void setCfCliente(String cfCliente) {
		this.cfCliente = cfCliente;
	}
	
}
