package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.DestinazioneUso;

public interface DestinazioneRepository extends JpaRepository<DestinazioneUso, Long>{
	boolean existsByNomeDestinazione(String nomeDestinazione);
}
