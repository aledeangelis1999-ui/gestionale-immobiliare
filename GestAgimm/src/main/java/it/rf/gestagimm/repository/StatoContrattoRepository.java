package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.StatoContratto;

public interface StatoContrattoRepository extends JpaRepository<StatoContratto, Long>{
	boolean existsByDescrizione(String descrizione);
}
