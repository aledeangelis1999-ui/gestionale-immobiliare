package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.OffertaDTO;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Offerta;
import it.rf.gestagimm.repository.OffertaRepository;

@Service
public class OffertaService {

	private final OffertaRepository offertaRepository;
	
	public OffertaService(OffertaRepository offertaRepository) {
		this.offertaRepository = offertaRepository;
	}
	
	
	public Offerta save(Offerta o) {
		return this.offertaRepository.save(o);
	}
	
	public Offerta findById(Long id) {
		return this.offertaRepository.findById(id).get();
	}
	
	public List<Offerta> findByContratto(Contratto c){
		return  this.offertaRepository.findByContrattoOfferta(c);
	}
	
	public List<OffertaDTO> findOfferteAccettateByProprietario(String cfCliente){
		return this.offertaRepository.findOfferteAccettateByProprietario(cfCliente);
	}
	
	public List<Offerta> findOfferteByImmobile(Long idImmobile){
		return this.offertaRepository.findOffertaByImmobile(idImmobile);
	}
	public List<OffertaDTO> offerteAccettateSenzaFattura(){
		return this.offertaRepository.offerteAccettateSenzaFattura();
	}
	public List<OffertaDTO> getOfferteAccettateSenzaFatturaByCliente(Long idCliente){
		return this.offertaRepository.getOfferteAccettateSenzaFatturaByCliente(idCliente);
	}
}
