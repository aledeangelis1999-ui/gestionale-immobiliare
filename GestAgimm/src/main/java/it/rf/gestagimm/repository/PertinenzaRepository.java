package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.Pertinenza;

public interface PertinenzaRepository extends JpaRepository<Pertinenza, Long>{
	boolean existsByNomePertinenza(String nomePertinenza);
}
