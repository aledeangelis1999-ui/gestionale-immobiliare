package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.Contiene;
import it.rf.gestagimm.model.Immobile;

import java.util.List;


public interface ContieneRepository extends JpaRepository<Contiene, Long>{
	
	List<Contiene> findByImmobileContiene(Immobile immobileContiene);
}
