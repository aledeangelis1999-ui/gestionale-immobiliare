package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Contrae;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.repository.ContraeRepository;

@Service
public class ContraeService {

	private final ContraeRepository contraeRepository;
	
	ContraeService(ContraeRepository contraeRepository){
		this.contraeRepository = contraeRepository;
	}
	
	public Optional<Contrae> findById(Long id){
		return this.contraeRepository.findById(id);
	}
	
	public List<Contrae> findByContratto(Contratto c){
		return this.contraeRepository.findByContrattoContrae(c);
	}
	
	public List<Contrae> findByCliente(Cliente c){
		return this.contraeRepository.findByClienteContrae(c);
	}
	
	public Contrae save(Contrae c) {
		return this.contraeRepository.save(c);
	}

}
