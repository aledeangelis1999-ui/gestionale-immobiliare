package it.rf.gestagimm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Contrae;
import it.rf.gestagimm.model.Contratto;


public interface ContraeRepository extends JpaRepository<Contrae, Long> {

	List<Contrae> findByContrattoContrae(Contratto contrattoContrae);
	
	List<Contrae> findByClienteContrae(Cliente clienteContrae);
}
