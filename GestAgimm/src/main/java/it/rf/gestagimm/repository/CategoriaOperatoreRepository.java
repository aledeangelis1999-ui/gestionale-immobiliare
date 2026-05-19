package it.rf.gestagimm.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.CategoriaOperatore;

//import it.rf.gestioneagim.model.CategoriaOperatore;

public interface CategoriaOperatoreRepository extends JpaRepository<CategoriaOperatore, Long>{
	Boolean existsByDescrizioneOperatore(String descrizioneOperatore);
	Optional<CategoriaOperatore> findByDescrizioneOperatore(String descrizioneOperatore);
}
