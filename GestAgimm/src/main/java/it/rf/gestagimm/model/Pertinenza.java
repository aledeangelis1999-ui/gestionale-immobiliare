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
public class Pertinenza {

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idPertinenza;
	
	@Column
	private String nomePertinenza;
	
	@OneToMany(mappedBy="pertinenzaContiene")
	private List<Contiene> elencoContienePertinenza;

	public Long getIdPertinenza() {
		return idPertinenza;
	}

	public void setIdPertinenza(Long idPertinenza) {
		this.idPertinenza = idPertinenza;
	}

	public String getNomePertinenza() {
		return nomePertinenza;
	}

	public void setNomePertinenza(String nomePertinenza) {
		this.nomePertinenza = nomePertinenza;
	}

	public List<Contiene> getElencoContienePertinenza() {
		return elencoContienePertinenza;
	}

	public void setElencoContienePertinenza(List<Contiene> elencoContienePertinenza) {
		this.elencoContienePertinenza = elencoContienePertinenza;
	}

	public Pertinenza(String nomePertinenza, List<Contiene> elencoContienePertinenza) {
		super();
		this.nomePertinenza = nomePertinenza;
		this.elencoContienePertinenza = elencoContienePertinenza;
	}

	public Pertinenza() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
