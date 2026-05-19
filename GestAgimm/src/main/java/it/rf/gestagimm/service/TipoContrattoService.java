package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.repository.TipoContrattoRepository;

@Service
public class TipoContrattoService {

	private final TipoContrattoRepository tipoContrattoRepository;
	
	TipoContrattoService(TipoContrattoRepository tipoContrattoRepository){
		this.tipoContrattoRepository = tipoContrattoRepository;
	}
	
	public Optional<TipoContratto> findById(Long id){
		return this.tipoContrattoRepository.findById(id);
	}
	
	public List<TipoContratto> findAll(){
		return this.tipoContrattoRepository.findAll();
	}
	
	public TipoContratto save(TipoContratto t) {
		return this.tipoContrattoRepository.save(t);
	}
	
	
}
