package it.rf.gestagimm.model;

import java.time.LocalTime;

import org.springframework.cglib.core.Local;

public final class FasciaOraria {
	
	private LocalTime orario;
	//private Integer minuto;
	private Boolean occupato;
	public LocalTime getOrario() {
		return orario;
	}
	public FasciaOraria(FasciaOraria f){
		this.orario = f.getOrario();
		this.occupato = f.getOccupato();
	}
	
	
	
	public FasciaOraria(LocalTime orario, Boolean occupato) {
		super();
		this.orario = orario;
		this.occupato = occupato;
	}
	public void setOrario(LocalTime orario) {
		this.orario = orario;
	}
	public Boolean getOccupato() {
		return occupato;
	}
	public void setOccupato(Boolean occupato) {
		this.occupato = occupato;
	}
	public FasciaOraria() {
		super();
		// TODO Auto-generated constructor stub
	}
	public FasciaOraria(LocalTime orario, Integer minuto, Boolean occupato) {
		super();
		this.orario = orario;
		this.occupato = occupato;
	}
	
	
}
