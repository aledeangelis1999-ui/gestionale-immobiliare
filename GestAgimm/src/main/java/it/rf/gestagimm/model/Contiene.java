package it.rf.gestagimm.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Contiene {

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idContiene;
	
	@Column
	private Double metriQuadri;
	
	@Column
	private Boolean esterno;
	
	@Column
	private Boolean legittimo;
	
	@Column
	private String descrizioneContiene;
	
	@ManyToOne
	@JoinColumn(name="idImmobile")
	private Immobile immobileContiene;
	
	@ManyToOne
	@JoinColumn(name="idPertinenza")
	private Pertinenza pertinenzaContiene;

	public Contiene(Double metriQuadri, Boolean esterno, Boolean legittimo, String descrizioneContiene,
			Immobile immobileContiene, Pertinenza pertinenzaContiene) {
		super();
		this.metriQuadri = metriQuadri;
		this.esterno = esterno;
		this.legittimo = legittimo;
		this.descrizioneContiene = descrizioneContiene;
		this.immobileContiene = immobileContiene;
		this.pertinenzaContiene = pertinenzaContiene;
	}

	public Contiene() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getIdContiene() {
		return idContiene;
	}

	public void setIdContiene(Long idContiene) {
		this.idContiene = idContiene;
	}

	public Double getMetriQuadri() {
		return metriQuadri;
	}

	public void setMetriQuadri(Double metriQuadri) {
		this.metriQuadri = metriQuadri;
	}

	public Boolean getEsterno() {
		return esterno;
	}

	public void setEsterno(Boolean esterno) {
		this.esterno = esterno;
	}

	public Boolean getLegittimo() {
		return legittimo;
	}

	public void setLegittimo(Boolean legittimo) {
		this.legittimo = legittimo;
	}

	public String getDescrizioneContiene() {
		return descrizioneContiene;
	}

	public void setDescrizioneContiene(String descrizioneContiene) {
		this.descrizioneContiene = descrizioneContiene;
	}

	public Immobile getImmobileContiene() {
		return immobileContiene;
	}

	public void setImmobileContiene(Immobile immobileContiene) {
		this.immobileContiene = immobileContiene;
	}

	public Pertinenza getPertinenzaContiene() {
		return pertinenzaContiene;
	}

	public void setPertinenzaContiene(Pertinenza pertinenzaContiene) {
		this.pertinenzaContiene = pertinenzaContiene;
	}
	
	

	
	
	
	
}
