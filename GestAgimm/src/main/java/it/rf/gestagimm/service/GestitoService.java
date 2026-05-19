package it.rf.gestagimm.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Gestito;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.repository.GestitoRepository;

@Service
public class GestitoService {

	private final GestitoRepository gestitoRepository;
	
	GestitoService(GestitoRepository gestitoRepository){
		this.gestitoRepository = gestitoRepository;
	}
	public List<Gestito> findByAppuntamentoGestito(Appuntamento appuntamentoGestito){
		return this.gestitoRepository.findByAppuntamentoGestito(appuntamentoGestito);
	}
	public List<Gestito> findByContrattoGestito(Contratto contrattoGestito){
		return this.gestitoRepository.findByContrattoGestito(contrattoGestito);
	}
	public List<Gestito> findByDataGestione(LocalDate dataGestione){
		return this.gestitoRepository.findByDataGestione(dataGestione);
	}
	public List<Gestito> findByOperatoreGestito(Operatore operatoreGestito){
		return this.gestitoRepository.findByOperatoreGestito(operatoreGestito);		
	}
	public Optional<Gestito> findById(Long id) {
		return this.gestitoRepository.findById(id);
	}
	public Gestito save(Gestito g) {
		return this.gestitoRepository.save(g);
	}
	
	
}
