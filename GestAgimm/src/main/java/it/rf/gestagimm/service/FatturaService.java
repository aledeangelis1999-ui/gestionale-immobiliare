package it.rf.gestagimm.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.FatturaCreateDTO;
import it.rf.gestagimm.dto.FatturaResponseDTO;
import it.rf.gestagimm.model.Fattura;
import it.rf.gestagimm.repository.ContrattoRepository;
import it.rf.gestagimm.repository.FatturaRepository;

@Service
public class FatturaService {

    private final FatturaRepository fatturaRepository;
    private final ContrattoRepository contrRepo;
	
	public FatturaService(FatturaRepository fatturaRepository,
						  ContrattoRepository contrattoRepository) {
		this.fatturaRepository = fatturaRepository;
		this.contrRepo = contrattoRepository;
	}
	
	public Fattura findById(Long id) {
		return this.fatturaRepository.findById(id).get();
	}
	
	public Fattura save(Fattura f) {
		return this.fatturaRepository.save(f);
	}
	
	public List<Fattura> findAll(){
		return this.fatturaRepository.findAll();
	}
	
	public FatturaResponseDTO save(FatturaCreateDTO dto) {
		Fattura f = this.fatturaRepository.save(new Fattura(
					dto.getImporto(),
					true,
					dto.getDataSaldoFattura(),
					LocalDate.now(),
					this.contrRepo.findById(dto.getIdContratto()).get()
				));
		return new FatturaResponseDTO(
				f.getIdFattura(),
				dto.getImporto(),
				true,
				f.getDataSaldoFattura(),
				f.getDataEmissioneFattura(),
				f.getContrattoFattura().getIdContratto()
				);
	}
}
