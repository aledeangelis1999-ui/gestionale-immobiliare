package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Indirizzo;
import it.rf.gestagimm.repository.IndirizzoRepository;

@Service
public class IndirizzoService {

	@Autowired
	private IndirizzoRepository indirizzoRepo;
	
	public List<String> findComuni(){
		return this.indirizzoRepo.findComuni();
	}
	
	public List<String> findComuniVendita(){
		return this.indirizzoRepo.findComuniVendita();
	}
	
	public Optional<Indirizzo> findById(Long id) {
		return this.indirizzoRepo.findById(id);
	}
	
	public Indirizzo save(Indirizzo i) {		
		return this.indirizzoRepo.save(i);
	}
	
	public void deleteIndirizzo(Indirizzo i) {
		this.indirizzoRepo.delete(i);
	}
}
