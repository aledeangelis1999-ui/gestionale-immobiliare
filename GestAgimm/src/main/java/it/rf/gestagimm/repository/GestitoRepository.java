package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Gestito;
import it.rf.gestagimm.model.Operatore;

import java.util.List;
import java.time.LocalDate;



public interface GestitoRepository extends JpaRepository<Gestito, Long>{
	
	List<Gestito> findByAppuntamentoGestito(Appuntamento appuntamentoGestito);
	List<Gestito> findByContrattoGestito(Contratto contrattoGestito);
	List<Gestito> findByDataGestione(LocalDate dataGestione);
	List<Gestito> findByOperatoreGestito(Operatore operatoreGestito);
	//List<Gestito> 
	
}
