package it.rf.gestagimm.model;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Table(name="destinazioneUso")
@Entity
public class DestinazioneUso {

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idDestinazioneUso;
	
	@Column
	private String nomeDestinazione;
	
	@OneToMany(mappedBy="destinazioneUsoImmobile")
	private List<Immobile> immobiliDestinazione;

	public Long getIdDestinazioneUso() {
		return idDestinazioneUso;
	}

	public void setIdDestinazioneUso(Long idDestinazioneUso) {
		this.idDestinazioneUso = idDestinazioneUso;
	}

	public String getNomeDestinazione() {
		return nomeDestinazione;
	}

	public void setNomeDestinazione(String nomeDestinazione) {
		this.nomeDestinazione = nomeDestinazione;
	}

	public List<Immobile> getImmobiliDestinazione() {
		return immobiliDestinazione;
	}

	public void setImmobiliDestinazione(List<Immobile> immobiliDestinazione) {
		this.immobiliDestinazione = immobiliDestinazione;
	}

	public DestinazioneUso() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DestinazioneUso(String nomeDestinazione, List<Immobile> immobiliDestinazione) {
		super();
		this.nomeDestinazione = nomeDestinazione;
		this.immobiliDestinazione = immobiliDestinazione;
	}

	
	
}
