package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.FormatContratto;
import it.rf.gestagimm.repository.FormatContrattoRepository;

@Service
public class FormatContrattoService {

	@Autowired
	private FormatContrattoRepository formContrRepo;
	
	public FormatContratto findById(Long id) {
		return this.formContrRepo.findById(id).get();
	}
	
	public List<FormatContratto> findAll(){
		return this.formContrRepo.findAll();
	}
	
	
}
