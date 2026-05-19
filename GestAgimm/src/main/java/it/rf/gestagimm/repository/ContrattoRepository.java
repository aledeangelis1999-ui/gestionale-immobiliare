package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Immobile;

import java.util.List;


public interface ContrattoRepository extends JpaRepository<Contratto, Long>{
	
	List<Contratto> findByImmobileContratto(Immobile immobileContratto);
	
	@Query(value = "SELECT DISTINCT contratto.*\r\n"
			+ "			from cliente\r\n"
			+ "			join contrae on cliente.id_cliente = contrae.id_cliente\r\n"
			+ "            join contratto on contrae.id_contratto = contratto.id_contratto\r\n"
			+ "            join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "			join gestito on contratto.id_contratto = gestito.id_contratto\r\n"
			+ "			join appuntamento on gestito.id_appuntamento = appuntamento.id_appuntamento\r\n"
			+ "			where cliente.id_cliente = :idCliente\r\n"
			+ "			and appuntamento.id_stato_appuntamento = 1\r\n"
			+ "			and immobile.occupato = 0", nativeQuery = true)
	List<Contratto> findContrattoByVisiteAperte(@Param("idCliente") Long idCliente);
	
	@Query(value="select contratto.* from contratto\r\n"
			+ "join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "JOIN indirizzo on immobile.id_indirizzo = indirizzo.id_indirizzo\r\n"
			+ "left join offerta on contratto.id_contratto = offerta.id_contratto\r\n"
			+ "where (contratto.id_tipo_contratto = 3\r\n"
			+ "or contratto.id_tipo_contratto = 4)\r\n"
			+ "and immobile.id_immobile= :idImmobile\r\n"
			+ "and offerta.id_contratto is null\r\n"
			+ "and immobile.occupato = 0", nativeQuery = true)
	Contratto findContrattoVenditaApertoByImmobile(@Param("idImmobile") Long idImmobile);
	
}
