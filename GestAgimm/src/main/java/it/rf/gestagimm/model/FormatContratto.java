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
public class FormatContratto {
	
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idFormat;
	
	@Column
	private String descFormat;
	
	@OneToMany(mappedBy="formatTipoContr")
	private List<TipoContratto> tipiContratto;

	public FormatContratto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FormatContratto(String descFormat, List<TipoContratto> tipiContratto) {
		super();
		this.descFormat = descFormat;
		this.tipiContratto = tipiContratto;
	}

	public Long getIdFormat() {
		return idFormat;
	}

	public void setIdFormat(Long idFormat) {
		this.idFormat = idFormat;
	}

	public String getDescFormat() {
		return descFormat;
	}

	public void setDescFormat(String descFormat) {
		this.descFormat = descFormat;
	}

	public List<TipoContratto> getTipiContratto() {
		return tipiContratto;
	}

	public void setTipiContratto(List<TipoContratto> tipiContratto) {
		this.tipiContratto = tipiContratto;
	}
	
}
