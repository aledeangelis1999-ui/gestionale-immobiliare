package it.rf.gestagimm.model;

import java.time.LocalDate;
import java.time.LocalTime;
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
public class Appuntamento {

	@Id
	@Column
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idAppuntamento;
	
	@Column
	private LocalDate dataAppuntamento;
	
	@Column
	private LocalTime oraInizio;
	
	@Column
	private LocalTime oraFine;
	
	@Column
	private String noteAppuntamento;
	
	@OneToMany(mappedBy="appuntamentoGestito")
	private List<Gestito> elencoGestioniAppuntamenti;
	
	@ManyToOne
	@JoinColumn(name="idStatoAppuntamento")
	private StatoAppuntamento statoAppuntamento;
	
	@ManyToOne
	@JoinColumn(name="id")
	private Slot idSlot;
	
	public Long getIdAppuntamento() {
		return idAppuntamento;
	}

	public void setIdAppuntamento(Long idAppuntamento) {
		this.idAppuntamento = idAppuntamento;
	}

	public LocalDate getDataAppuntamento() {
		return dataAppuntamento;
	}

	public void setDataAppuntamento(LocalDate dataAppuntamento) {
		this.dataAppuntamento = dataAppuntamento;
	}

	public LocalTime getOraInizio() {
		return oraInizio;
	}

	public void setOraInizio(LocalTime oraInizio) {
		this.oraInizio = oraInizio;
	}

	public LocalTime getOraFine() {
		return oraFine;
	}

	public void setOraFine(LocalTime oraFine) {
		this.oraFine = oraFine;
	}

	public String getNoteAppuntamento() {
		return noteAppuntamento;
	}

	public void setNoteAppuntamento(String noteAppuntamento) {
		this.noteAppuntamento = noteAppuntamento;
	}

	public List<Gestito> getElencoGestioniAppuntamenti() {
		return elencoGestioniAppuntamenti;
	}

	public void setElencoGestioniAppuntamenti(List<Gestito> elencoGestioniAppuntamenti) {
		this.elencoGestioniAppuntamenti = elencoGestioniAppuntamenti;
	}

	public Appuntamento() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Appuntamento(Long idAppuntamento, LocalDate dataAppuntamento, LocalTime oraInizio, LocalTime oraFine,
			String noteAppuntamento, List<Gestito> elencoGestioniAppuntamenti) {
		super();
		this.idAppuntamento = idAppuntamento;
		this.dataAppuntamento = dataAppuntamento;
		this.oraInizio = oraInizio;
		this.oraFine = oraFine;
		this.noteAppuntamento = noteAppuntamento;
		this.elencoGestioniAppuntamenti = elencoGestioniAppuntamenti;
	}
	public Appuntamento(LocalDate dataAppuntamento, LocalTime oraInizio, LocalTime oraFine,
			String noteAppuntamento, List<Gestito> elencoGestioniAppuntamenti) {
		super();
		this.dataAppuntamento = dataAppuntamento;
		this.oraInizio = oraInizio;
		this.oraFine = oraFine;
		this.noteAppuntamento = noteAppuntamento;
		this.elencoGestioniAppuntamenti = elencoGestioniAppuntamenti;
	}

	public StatoAppuntamento getStatoAppuntamento() {
		return statoAppuntamento;
	}

	public void setStatoAppuntamento(StatoAppuntamento statoAppuntamento) {
		this.statoAppuntamento = statoAppuntamento;
	}

	public Appuntamento(LocalDate dataAppuntamento, LocalTime oraInizio, LocalTime oraFine, String noteAppuntamento,
			List<Gestito> elencoGestioniAppuntamenti, StatoAppuntamento statoAppuntamento) {
		super();
		this.dataAppuntamento = dataAppuntamento;
		this.oraInizio = oraInizio;
		this.oraFine = oraFine;
		this.noteAppuntamento = noteAppuntamento;
		this.elencoGestioniAppuntamenti = elencoGestioniAppuntamenti;
		this.statoAppuntamento = statoAppuntamento;
	}
	
	
}
