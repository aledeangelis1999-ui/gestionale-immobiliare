package it.rf.gestagimm.model;
import java.util.List;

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
public class TipoContratto {
	
	public TipoContratto() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idTipoContratto;
	
	@Column
	private String nomeTipoContratto;
	
	@Column
	private String descrizioneTipoContratto;
	
	@Column
	private Double percentualeContratto;
	
	@ManyToOne
	@JoinColumn(name="idFormat")
	private FormatContratto formatTipoContr;
	
	
	@OneToMany(mappedBy="tipoContrattoC")
	private List<Contratto> elencoTipoContratto;

	public Long getIdTipoContratto() {
		return idTipoContratto;
	}

	public void setIdTipoContratto(Long idTipoContratto) {
		this.idTipoContratto = idTipoContratto;
	}

	public String getNomeTipoContratto() {
		return nomeTipoContratto;
	}

	public void setNomeTipoContratto(String nomeTipoContratto) {
		this.nomeTipoContratto = nomeTipoContratto;
	}

	public String getDescrizioneTipoContratto() {
		return descrizioneTipoContratto;
	}

	public void setDescrizioneTipoContratto(String descrizioneTipoContratto) {
		this.descrizioneTipoContratto = descrizioneTipoContratto;
	}

	public Double getPercentualeContratto() {
		return percentualeContratto;
	}

	public void setPercentualeContratto(Double percentualeContratto) {
		this.percentualeContratto = percentualeContratto;
	}

	public List<Contratto> getElencoTipoContratto() {
		return elencoTipoContratto;
	}

	public void setElencoTipoContratto(List<Contratto> elencoTipoContratto) {
		this.elencoTipoContratto = elencoTipoContratto;
	}
	
	public FormatContratto getFormatTipoContr() {
		return formatTipoContr;
	}

	public void setFormatTipoContr(FormatContratto formatTipoContr) {
		this.formatTipoContr = formatTipoContr;
	}

	public TipoContratto(String nomeTipoContratto, String descrizioneTipoContratto, Double percentualeContratto,
			List<Contratto> elencoTipoContratto, FormatContratto formatTipoContr) {
		super();
		this.nomeTipoContratto = nomeTipoContratto;
		this.descrizioneTipoContratto = descrizioneTipoContratto;
		this.percentualeContratto = percentualeContratto;
		this.elencoTipoContratto = elencoTipoContratto;
		this.formatTipoContr = formatTipoContr;
	}
	
}
