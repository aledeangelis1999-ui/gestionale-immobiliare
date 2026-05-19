package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.StatoOfferta;
import it.rf.gestagimm.repository.StatoOffertaRepository;

@Service
public class StatoOffertaService {

    private final StatoOffertaRepository statoOffertaRepository;

	public StatoOffertaService(StatoOffertaRepository statoOffertaRepository) {
		this.statoOffertaRepository = statoOffertaRepository;
	}
	
	public StatoOfferta findById(Long id) {
		return this.statoOffertaRepository.findById(id).get();
	}
	
	public List<StatoOfferta> findAll(){
		return this.statoOffertaRepository.findAll();
	}
	
	public StatoOfferta save(StatoOfferta s) {
		return this.statoOffertaRepository.save(s);
	}
	
}
