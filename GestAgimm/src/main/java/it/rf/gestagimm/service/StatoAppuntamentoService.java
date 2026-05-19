package it.rf.gestagimm.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.repository.StatoAppuntamentoRepository;

@Service
public class StatoAppuntamentoService {

	private final StatoAppuntamentoRepository statoAppuntamentoRepository;
	
	StatoAppuntamentoService(StatoAppuntamentoRepository statoAppuntamentoRepository){
		this.statoAppuntamentoRepository = statoAppuntamentoRepository;
	}
	
	public Optional<StatoAppuntamento> findById(Long id) {
		return this.statoAppuntamentoRepository.findById(id);
	}
	public StatoAppuntamento save(StatoAppuntamento s) {
		return this.statoAppuntamentoRepository.save(s);
	}
	
}
