package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.DestinazioneUso;
import it.rf.gestagimm.repository.DestinazioneRepository;

@Service
public class DestinazioneUsoService {

	@Autowired
	private DestinazioneRepository destinazioneRepo;
	
	public DestinazioneUso salvaDestinazioneUso(DestinazioneUso d) {
		return this.destinazioneRepo.save(d);
	}
	
	public Optional<DestinazioneUso> findById(Long id){
		return this.destinazioneRepo.findById(id);
	}
	
	public List<DestinazioneUso> findAll(){
		return this.destinazioneRepo.findAll();
	}
	
	public void deleteDestinazioneUso(DestinazioneUso d) {
		this.destinazioneRepo.delete(d);
	}
	
}
