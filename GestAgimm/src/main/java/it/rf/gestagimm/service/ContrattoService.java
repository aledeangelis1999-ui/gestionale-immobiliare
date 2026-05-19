package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.repository.ContrattoRepository;

@Service
public class ContrattoService {

    private final ContrattoRepository contrattoRepository;

	ContrattoService(ContrattoRepository contrattoRepository){
		this.contrattoRepository = contrattoRepository;
	}
	
	public Contratto findContrattoVenditaApertoByImmobile(Long idImmobile) {
		return this.contrattoRepository.findContrattoVenditaApertoByImmobile(idImmobile);
	}
	
	public Optional<Contratto> findById(Long id) {
		return this.contrattoRepository.findById(id);
	}
	
	public List<Contratto> findContrattoByVisitaAperta(Long idCliente){
		return this.contrattoRepository.findContrattoByVisiteAperte(idCliente);
	}
	
	public Contratto save(Contratto c) {
		return this.contrattoRepository.save(c);
	}
	
	public List<Contratto> findAll() {
		return this.contrattoRepository.findAll();
	}
	
	public List<Contratto> findByImmobile(Immobile i){
		return this.contrattoRepository.findByImmobileContratto(i);
	}
	
}
