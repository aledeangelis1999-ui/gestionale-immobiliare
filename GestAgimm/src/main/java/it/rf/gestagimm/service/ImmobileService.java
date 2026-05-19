package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.ListaImmobiliDTO;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.repository.ImmobileRepository;

@Service
public class ImmobileService {

	@Autowired
	private ImmobileRepository immobileRepo;
	
	public List<Immobile> findImmobileByVisiteAperte(Long idCliente){
		return this.immobileRepo.findImmobileByVisiteAperte(idCliente);
	}
	
	public List<Immobile> findComuneByTipoContrattoNvaniMqNomeComunePertinenza(Long idTipoContratto, Integer nVani, 
																			   Integer mq, String nomeComune,
																			   List<Long> listaPertinenze, Integer size){
		return this.immobileRepo.findComuneByTipoContrattoNvaniMqNomeComunePertinenza(idTipoContratto, nVani,mq, nomeComune,listaPertinenze, size);
	}
	
	
	public List<ListaImmobiliDTO> findDTOComuneByTipoContrattoNvaniMqNomeComunePertinenza(Long idTipoContratto, Integer nVani, 
			   Integer mq, String nomeComune,
			   List<Long> listaPertinenze, Integer size){
return this.immobileRepo.findDTOComuneByTipoContrattoNvaniMqNomeComunePertinenza(idTipoContratto, nVani,mq, nomeComune,listaPertinenze, size);
}

	
	public List<ListaImmobiliDTO> findImmobiliLista(){
		return this.immobileRepo.findImmobiliLista();
	}
	
	public List<ListaImmobiliDTO> findDTOByCliente(Long idCliente){
		return this.immobileRepo.findDTOByCliente(idCliente);
	}
	
	public List<Immobile> findComuneByTipoContrattoNvaniMqNomeComune(Long idTipoContratto, Integer nVani, Integer mq, String nomeComune){
		return this.immobileRepo.findComuneByTipoContrattoNvaniMqNomeComune(idTipoContratto, nVani,mq, nomeComune);
	}
	public List<ListaImmobiliDTO> findDTOComuneByTipoContrattoNvaniMqNomeComune(Long idTipoContratto, Integer nVani, Integer mq, String nomeComune){
		return this.immobileRepo.findDTOComuneByTipoContrattoNvaniMqNomeComune(idTipoContratto, nVani,mq, nomeComune);
	}
	
	public Optional<Immobile> findById(Long id) {
		return this.immobileRepo.findById(id);
	}
	public List<Immobile> findAll(){
		return this.immobileRepo.findAll();
	}
	public Immobile saveImmobile(Immobile i) throws DataIntegrityViolationException  {
		return this.immobileRepo.save(i); 
	}
	public void delete(Immobile i) throws OptimisticLockingFailureException{
		this.immobileRepo.delete(i);
	}
	public List<Immobile> findByCliente(Long idCliente){
		return this.immobileRepo.findByCliente(idCliente);
	}
	public List<Immobile> findImmobiliConOffertaByProprietario(Long idCliente){
		return this.immobileRepo.findImmobiliConOffertaByProprietario(idCliente);
	}
	
}
