package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.TipoContratto;

public interface TipoContrattoRepository extends JpaRepository<TipoContratto, Long>{
	boolean existsByNomeTipoContratto(String nomeTipoContratto);
}
