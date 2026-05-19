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
public class StatoContratto {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column
	private Long idStatoContratto;
	
	@Column
	private String nomeStato;
	
	@Column
	private String descrizione;
	
	
	@OneToMany(mappedBy="statoContratto")
	private List<Contratto> contrattiStato;


	public Long getIdStatoContratto() {
		return idStatoContratto;
	}


	public void setIdStatoContratto(Long idStatoContratto) {
		this.idStatoContratto = idStatoContratto;
	}


	public String getNomeStato() {
		return nomeStato;
	}


	public void setNomeStato(String nomeStato) {
		this.nomeStato = nomeStato;
	}


	public String getDescrizione() {
		return descrizione;
	}


	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}


	public List<Contratto> getContrattiStato() {
		return contrattiStato;
	}


	public void setContrattiStato(List<Contratto> contrattiStato) {
		this.contrattiStato = contrattiStato;
	}


	public StatoContratto(String nomeStato, String descrizione, List<Contratto> contrattiStato) {
		super();
		this.nomeStato = nomeStato;
		this.descrizione = descrizione;
		this.contrattiStato = contrattiStato;
	}


	public StatoContratto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
