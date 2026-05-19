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
public class CategoriaOperatore {
	
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idCategoria;
	
	@Column
	private String descrizioneOperatore;
	
	@OneToMany(mappedBy="catOp")
	private List<Operatore> operatoriCategoria;

	public Long getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(Long idCategoria) {
		this.idCategoria = idCategoria;
	}

	public String getDescrizioneOperatore() {
		return descrizioneOperatore;
	}

	public void setDescrizioneOperatore(String descrizioneOperatore) {
		this.descrizioneOperatore = descrizioneOperatore;
	}

	public List<Operatore> getOperatoriCategoria() {
		return operatoriCategoria;
	}

	public void setOperatoriCategoria(List<Operatore> operatoriCategoria) {
		this.operatoriCategoria = operatoriCategoria;
	}

	public CategoriaOperatore(Long idCategoria, String descrizioneOperatore, List<Operatore> operatoriCategoria) {
		super();
		this.idCategoria = idCategoria;
		this.descrizioneOperatore = descrizioneOperatore;
		this.operatoriCategoria = operatoriCategoria;
	}
	public CategoriaOperatore(String descrizioneOperatore, List<Operatore> operatoriCategoria) {
		super();
		this.descrizioneOperatore = descrizioneOperatore;
		this.operatoriCategoria = operatoriCategoria;
	}
	public CategoriaOperatore() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
