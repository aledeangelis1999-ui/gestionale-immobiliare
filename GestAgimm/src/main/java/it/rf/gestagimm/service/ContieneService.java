package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Contiene;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Pertinenza;
import it.rf.gestagimm.repository.ContieneRepository;

@Service
public class ContieneService {
	
	@Autowired
	private ContieneRepository contieneRepo;
	
	public Optional<Contiene> findById(Long id) {
		return this.contieneRepo.findById(id);
	}
	
	public List<Contiene> findContieneByImmobile(Immobile i){
		return this.contieneRepo.findByImmobileContiene(i);
	}
	
	public Contiene saveContiene(Contiene c){
		return this.contieneRepo.save(c);
	}
	public void deleteContiene(Contiene c) throws OptimisticLockingFailureException {
		this.contieneRepo.delete(c);
	}
}
