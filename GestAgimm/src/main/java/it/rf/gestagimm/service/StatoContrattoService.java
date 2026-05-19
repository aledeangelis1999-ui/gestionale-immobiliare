package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.StatoContratto;
import it.rf.gestagimm.repository.StatoContrattoRepository;

@Service
public class StatoContrattoService {

    private final StatoContrattoRepository statoContrattoRepository;

	public StatoContrattoService(StatoContrattoRepository statoContrattoRepository) {
		this.statoContrattoRepository = statoContrattoRepository;
	}
	
	public StatoContratto findById(Long id) {
		return this.statoContrattoRepository.findById(id).get();
	}
	
	public List<StatoContratto> findAll(){
		return this.statoContrattoRepository.findAll();
	}
	
	public StatoContratto save(StatoContratto s) {
		return this.statoContrattoRepository.save(s);
	}
	
	
}
