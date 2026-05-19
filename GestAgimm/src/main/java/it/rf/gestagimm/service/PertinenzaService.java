package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Pertinenza;
import it.rf.gestagimm.repository.PertinenzaRepository;

@Service
public class PertinenzaService {

	@Autowired
	private PertinenzaRepository pertinenzaRepo;
	
	public Optional<Pertinenza> findById(Long idPertinenza){
		return this.pertinenzaRepo.findById(idPertinenza);
	}
	
	public Pertinenza save(Pertinenza p) {
		return this.pertinenzaRepo.save(p);
	}
	
	public List<Pertinenza> findAll(){
		return this.pertinenzaRepo.findAll();
	}
	
	public void deletePertinenza(Pertinenza p){
		this.pertinenzaRepo.delete(p);
	}
}
