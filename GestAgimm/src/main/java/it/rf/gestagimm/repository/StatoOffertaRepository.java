package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.rf.gestagimm.model.StatoOfferta;

public interface StatoOffertaRepository extends JpaRepository<StatoOfferta, Long> {
	boolean existsByDescrizioneStatoOfferta(String descrizioneStatoOfferta);
}
