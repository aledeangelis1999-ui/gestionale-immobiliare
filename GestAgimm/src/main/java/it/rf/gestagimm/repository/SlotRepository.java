package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.Slot;

public interface SlotRepository extends JpaRepository<Slot, Long>{
	boolean existsByDurata(Integer durata);
}
