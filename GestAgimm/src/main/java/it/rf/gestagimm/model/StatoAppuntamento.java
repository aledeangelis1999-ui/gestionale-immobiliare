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
public class StatoAppuntamento {
	
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idStatoAppuntamento;
	
	@Column
	private String nomeStatoAppuntamento;

	@OneToMany(mappedBy="statoAppuntamento")
	private List<Appuntamento> appuntamentiStato;
	
	public Long getIdStatoAppuntamento() {
		return idStatoAppuntamento;
	}

	public void setIdStatoAppuntamento(Long idStatoAppuntamento) {
		this.idStatoAppuntamento = idStatoAppuntamento;
	}

	public String getNomeStatoAppuntamento() {
		return nomeStatoAppuntamento;
	}

	public void setNomeStatoAppuntamento(String nomeStatoAppuntamento) {
		this.nomeStatoAppuntamento = nomeStatoAppuntamento;
	}

	public StatoAppuntamento() {
		super();
		// TODO Auto-generated constructor stub
	}

	public StatoAppuntamento(Long idStatoAppuntamento, String nomeStatoAppuntamento) {
		super();
		this.idStatoAppuntamento = idStatoAppuntamento;
		this.nomeStatoAppuntamento = nomeStatoAppuntamento;
	}

	public StatoAppuntamento(String nomeStatoAppuntamento, List<Appuntamento> appuntamentiStato) {
		super();
		this.nomeStatoAppuntamento = nomeStatoAppuntamento;
		this.appuntamentiStato = appuntamentiStato;
	}
	
	
}
