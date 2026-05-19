package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.FormatContratto;

public interface FormatContrattoRepository extends JpaRepository<FormatContratto, Long>{
	boolean existsByDescFormat(String descFormat);
}
