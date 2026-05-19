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
public class Collaborazione {

	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idCollaborazione;
	
	@Column
	private Double importoCollaborazione;
	
	@ManyToOne
	@JoinColumn(name="idContratto")
	private Contratto contrattoCollaborazione;
	
	@ManyToOne
	@JoinColumn(name="idoperatoreEsterno")
	private OperatoreEsterno opEsterno;

	public Long getIdCollaborazione() {
		return idCollaborazione;
	}

	public void setIdCollaborazione(Long idCollaborazione) {
		this.idCollaborazione = idCollaborazione;
	}

	public Double getImportoCollaborazione() {
		return importoCollaborazione;
	}

	public void setImportoCollaborazione(Double importoCollaborazione) {
		this.importoCollaborazione = importoCollaborazione;
	}

	public Contratto getContrattoCollaborazione() {
		return contrattoCollaborazione;
	}

	public void setContrattoCollaborazione(Contratto contrattoCollaborazione) {
		this.contrattoCollaborazione = contrattoCollaborazione;
	}

	public OperatoreEsterno getOpEsterno() {
		return opEsterno;
	}

	public void setOpEsterno(OperatoreEsterno opEsterno) {
		this.opEsterno = opEsterno;
	}

	public Collaborazione() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Collaborazione(Double importoCollaborazione, Contratto contrattoCollaborazione, OperatoreEsterno opEsterno) {
		super();
		this.importoCollaborazione = importoCollaborazione;
		this.contrattoCollaborazione = contrattoCollaborazione;
		this.opEsterno = opEsterno;
	}
	
	
	
}
