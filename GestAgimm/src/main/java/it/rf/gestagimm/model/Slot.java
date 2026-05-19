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

@Entity
public class Slot {
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column
	private Integer durata;
	public Slot(Integer durata) {
		super();
		this.durata = durata;
	}
	public Long getId() {
		return id;
	}
	public Slot() {}
	public void setId(Long id) {
		this.id = id;
	}
	public Integer getDurata() {
		return durata;
	}
	public void setDurata(Integer durata) {
		this.durata = durata;
	}
	@OneToMany(mappedBy="idSlot")
	public List<Appuntamento> appuntamentiSlot;
}
