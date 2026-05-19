package it.rf.gestagimm.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.ClienteDTO;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Contrae;

@Service
public class ClienteService {

	@Autowired
	private it.rf.gestagimm.repository.ClienteRepository cliRepo;
	
	public List<Cliente> findAll(){
		return this.cliRepo.findAll();
	}

	public Cliente salvaCliente (Cliente c) throws DataIntegrityViolationException {
		return this.cliRepo.save(c);
	}
	public Cliente salvaCliente (ClienteDTO dto) throws DataIntegrityViolationException {
		return this.cliRepo.save(new Cliente(null, dto.getNome(), dto.getCognome(), null, null, dto.getCf()));
	}
	
	public Optional<Cliente> findById(Long id) {
		return this.cliRepo.findById(id);
	}
	public Optional<Cliente> findByCf(String cf){
		return this.cliRepo.findByCfCliente(cf);
	}
	
	public Cliente findProprietarioImmobile(Long idImmobile) {
		return this.cliRepo.findProprietarioByImmobile(idImmobile);
	}
	
} 
