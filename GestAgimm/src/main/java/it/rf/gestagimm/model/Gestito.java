package it.rf.gestagimm.model;
import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.ManyToAny;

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
public class Gestito {
	
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idGestito;
	
	@Column
	private LocalDate dataGestione;
	
	@ManyToOne
	@JoinColumn(name="idOperatore")
	private Operatore operatoreGestito;
	
	@ManyToOne
	@JoinColumn(name="idAppuntamento")
	private Appuntamento appuntamentoGestito;
	
	
	@ManyToOne
	@JoinColumn(name="idContratto")
	private Contratto contrattoGestito;

	public Long getIdGestito() {
		return idGestito;
	}

	public void setIdGestito(Long idGestito) {
		this.idGestito = idGestito;
	}

	public LocalDate getDataGestione() {
		return dataGestione;
	}

	public void setDataGestione(LocalDate dataGestione) {
		this.dataGestione = dataGestione;
	}

	public Operatore getOperatoreGestito() {
		return operatoreGestito;
	}

	public void setOperatoreGestito(Operatore operatoreGestito) {
		this.operatoreGestito = operatoreGestito;
	}

	public Appuntamento getAppuntamentoGestito() {
		return appuntamentoGestito;
	}

	public void setAppuntamentoGestito(Appuntamento appuntamentoGestito) {
		this.appuntamentoGestito = appuntamentoGestito;
	}

	public Contratto getContrattoGestito() {
		return contrattoGestito;
	}

	public void setContrattoGestito(Contratto contrattoGestito) {
		this.contrattoGestito = contrattoGestito;
	}

	public Gestito() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Gestito(LocalDate dataGestione, Operatore operatoreGestito, Appuntamento appuntamentoGestito, Contratto contrattoGestito) {
		super();
		this.dataGestione = dataGestione;
		this.operatoreGestito = operatoreGestito;
		this.appuntamentoGestito = appuntamentoGestito;
		this.contrattoGestito = contrattoGestito;
	}
	
	
}
