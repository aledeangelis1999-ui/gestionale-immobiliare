package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.StatoAppuntamento;

public interface StatoAppuntamentoRepository extends JpaRepository<StatoAppuntamento, Long>{
	boolean existsByNomeStatoAppuntamento(String nomeStatoAppuntamento);
}
