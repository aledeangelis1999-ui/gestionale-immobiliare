package it.rf.gestagimm.model;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Operatore {
	
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idOperatore;
	
	@Column
	private String nomeOperatore;
	
	@Column
	private String cognomeOperatore;
	
	@Column(unique=true)
	private String username;
	
	@Column
	private String password;
	
	public Operatore(String nomeOperatore, String cognomeOperatore, String username, String password,
			CategoriaOperatore catOp, List<Gestito> elencoGestioni, String cfOperatore) {
		super();
		this.nomeOperatore = nomeOperatore;
		this.cognomeOperatore = cognomeOperatore;
		this.username = username;
		this.password = password;
		this.catOp = catOp;
		this.elencoGestioni = elencoGestioni;
		this.cfOperatore = cfOperatore;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@ManyToOne
	@JoinColumn(name="idCategoria")
	private CategoriaOperatore catOp;
	
	@JsonIgnore
	@OneToMany(mappedBy="operatoreGestito")
	private List<Gestito> elencoGestioni;
	
	@Column(unique=true)
	private String cfOperatore;

	public Operatore(String nomeOperatore, String cognomeOperatore, CategoriaOperatore catOp,
			List<Gestito> elencoGestioni, String cfOperatore) {
		super();
		this.nomeOperatore = nomeOperatore;
		this.cognomeOperatore = cognomeOperatore;
		this.catOp = catOp;
		this.elencoGestioni = elencoGestioni;
		this.cfOperatore = cfOperatore;
	}

	public Operatore() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getIdOperatore() {
		return idOperatore;
	}

	public void setIdOperatore(Long idOperatore) {
		this.idOperatore = idOperatore;
	}

	public String getNomeOperatore() {
		return nomeOperatore;
	}

	public void setNomeOperatore(String nomeOperatore) {
		this.nomeOperatore = nomeOperatore;
	}

	public String getCognomeOperatore() {
		return cognomeOperatore;
	}

	public void setCognomeOperatore(String cognomeOperatore) {
		this.cognomeOperatore = cognomeOperatore;
	}

	public CategoriaOperatore getCatOp() {
		return catOp;
	}

	public void setCatOp(CategoriaOperatore catOp) {
		this.catOp = catOp;
	}

	public List<Gestito> getElencoGestioni() {
		return elencoGestioni;
	}

	public void setElencoGestioni(List<Gestito> elencoGestioni) {
		this.elencoGestioni = elencoGestioni;
	}

	public String getCfOperatore() {
		return cfOperatore;
	}

	public void setCfOperatore(String cfOperatore) {
		this.cfOperatore = cfOperatore;
	}
	

}
