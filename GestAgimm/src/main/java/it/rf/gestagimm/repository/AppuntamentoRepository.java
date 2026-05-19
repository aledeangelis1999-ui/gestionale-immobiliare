package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import it.rf.gestagimm.dto.HomeOperatoreDTO;
import it.rf.gestagimm.model.Appuntamento;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;
import java.time.LocalTime;


public interface AppuntamentoRepository extends JpaRepository<Appuntamento, Long>{
	List<Appuntamento> findByDataAppuntamento(LocalDate dataAppuntamento);
	List<Appuntamento> findByOraInizio(Integer oraInizio);
	
	
	
		@Query(value="SELECT appuntamento.*\r\n"
				+ "from appuntamento\r\n"
				+ "join gestito on appuntamento.id_appuntamento = gestito.id_appuntamento\r\n"
				+ "join contratto on gestito.id_contratto = contratto.id_contratto\r\n"
				+ "join contrae on contratto.id_contratto = contrae.id_contrae\r\n"
				+ "join cliente on contrae.id_cliente = cliente.id_cliente\r\n"
				+ "where appuntamento.id_stato_appuntamento = 1\r\n"
				+ "and cliente.id_cliente = :idCliente\r\n"
				+ "order by appuntamento.data_appuntamento\r\n"
				+ "limit 1", nativeQuery = true)
		Optional<Appuntamento> getUltimoAppuntamentoAperto(@Param("idCliente") Long idCliente);
	
		@Query(value="select appuntamento.id_appuntamento as idAppuntamento,\r\n"
				+ "	   appuntamento.ora_inizio as oraInizio,\r\n"
				+ "	   appuntamento.ora_fine as oraFine,\r\n"
				+ "	   cliente.id_cliente as idCliente,\r\n"
				+ "	   immobile.id_immobile as idImmobile,\r\n"
				+ "	   contratto.id_tipo_contratto as idTipoContratto,\r\n"
				+ "    tipo_contratto.nome_tipo_contratto as nomeTipoContratto,\r\n"
				+ "	   tipo_contratto.id_format as idFormat,\r\n"
				+ "	   cliente.nome_cliente as nomeCliente,\r\n"
				+ "       cliente.cognome_cliente as cognomeCliente,\r\n"
				+ "       cliente.cf_cliente as cfCliente,\r\n"
				+ "       indirizzo.via as via,\r\n"
				+ "       indirizzo.nome_comune as nomeComune,\r\n"
				+ "       indirizzo.n_civico as nCivico\r\n"
				+ "from appuntamento\r\n"
				+ "join gestito on appuntamento.id_appuntamento = gestito.id_appuntamento\r\n"
				+ "join contratto on gestito.id_contratto = contratto.id_contratto\r\n"
				+ "join tipo_contratto on contratto.id_tipo_contratto = tipo_contratto.id_tipo_contratto\r\n"
				+ "join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
				+ "join indirizzo on immobile.id_indirizzo = indirizzo.id_indirizzo\r\n"
				+ "join contrae on gestito.id_contratto = contrae.id_contratto\r\n"
				+ "join cliente on contrae.id_cliente = cliente.id_cliente\r\n"
				+ "where gestito.id_operatore = :idOperatore and appuntamento.data_appuntamento = :data \r\n"
				+ "and appuntamento.id_stato_appuntamento = 1"
			, nativeQuery = true)
			List<HomeOperatoreDTO> getAppuntamentiOdierni(@Param("idOperatore") Long idOperatore, @Param("data") LocalDate data);

	

		//Trova tutti gli appuntamenti di un giorno specifico per un operatore e per un immobile
		@Query(value="SELECT appuntamento.*\r\n"
				+ "FROM appuntamento\r\n"
				+ "JOIN gestito \r\n"
				+ "    ON appuntamento.id_appuntamento = gestito.id_appuntamento\r\n"
				+ "JOIN contratto \r\n"
				+ "    ON gestito.id_contratto = contratto.id_contratto\r\n"
				+ "WHERE appuntamento.data_appuntamento = :dataAppuntamento\r\n"
				+ "AND (\r\n"
				+ "        gestito.id_operatore = :idOperatore\r\n"
				+ "        OR contratto.id_immobile = :idImmobile\r\n"
				+ "    )\r\n"
				+ "and appuntamento.id_stato_appuntamento = 1", nativeQuery=true)
		List<Appuntamento> getAppuntamentiByDataAndOperatoreAndImmobile(@Param("idOperatore") Long idOperatore, @Param("idImmobile") Long idImmobile, @Param("dataAppuntamento") LocalDate data);
		
		

		//Trova tutti gli appuntamenti di un giorno specifico per un operatore e per un immobile
		@Query(value="	SELECT 	appuntamento.id_appuntamento 		as idAppuntamento,\r\n"
				+ "		appuntamento.ora_inizio 			as oraInizio,\r\n"
				+ "		appuntamento.ora_fine 				as oraFine,\r\n"
				+ "		cliente.id_cliente 					as idCliente,\r\n"
				+ "		immobile.id_immobile				as idImmobile,\r\n"
				+ "		contratto.id_tipo_contratto 		as idTipoContratto,\r\n"
				+ "		tipo_contratto.nome_tipo_contratto 	as nomeTipoContratto,\r\n"
				+ "		tipo_contratto.id_format 			as idFormat,\r\n"
				+ "		cliente.nome_cliente 				as nomeCliente,\r\n"
				+ "		cliente.cognome_cliente 			as cognomeCliente,\r\n"
				+ "		cliente.cf_cliente 					as cfCliente,\r\n"
				+ "		indirizzo.via 						as via,\r\n"
				+ "		indirizzo.nome_comune 				as nomeComune,\r\n"
				+ "		indirizzo.n_civico 					as nCivico\r\n"
				+ "FROM appuntamento\r\n"
				+ "JOIN gestito \r\n"
				+ "    ON appuntamento.id_appuntamento = gestito.id_appuntamento\r\n"
				+ "JOIN contratto \r\n"
				+ "    ON gestito.id_contratto = contratto.id_contratto\r\n"
				+ "JOIN tipo_contratto\r\n"
				+ "	ON contratto.id_tipo_contratto = tipo_contratto.id_tipo_contratto\r\n"
				+ "JOIN immobile\r\n"
				+ "	ON contratto.id_immobile = immobile.id_immobile\r\n"
				+ "JOIN indirizzo\r\n"
				+ "	ON immobile.id_indirizzo = indirizzo.id_indirizzo\r\n"
				+ "JOIN contrae\r\n"
				+ "	ON contrae.id_contratto = contratto.id_contratto\r\n"
				+ "JOIN cliente\r\n"
				+ "	ON contrae.id_cliente = cliente.id_cliente\r\n"
				+ "WHERE appuntamento.data_appuntamento = '2026-05-13'\r\n"
				+ "AND (\r\n"
				+ "        gestito.id_operatore = 2\r\n"
				+ "        OR contratto.id_immobile = 1\r\n"
				+ "    )\r\n"
				+ "and appuntamento.id_stato_appuntamento = 1", nativeQuery=true)
		List<HomeOperatoreDTO> getDTOAppuntamentiByDataAndOperatoreAndImmobile(@Param("idOperatore") Long idOperatore, @Param("idImmobile") Long idImmobile, @Param("dataAppuntamento") LocalDate data);
				
		
		//Trova tutti gli appuntamenti in un giorno specifico per un immobile
		@Query(value="select appuntamento.*\r\n"
				+ "from appuntamento\r\n"
				+ "join gestito on appuntamento.id_appuntamento=gestito.id_appuntamento\r\n"
				+ "join contratto on gestito.id_contratto = contratto.id_contratto\r\n"
				+ "join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
				+ "where immobile.id_immobile = :idImmobile\r\n"
				+ "and appuntamento.data_appuntamento = :dataAppuntamento and appuntamento.id_stato_appuntamento = 1", nativeQuery = true)
		List<Appuntamento> getAppuntamentiByDataAndImmobile(@Param("idImmobile") Long idImmobile, @Param("dataAppuntamento") LocalDate dataAppuntamento);
		
		//Trova tutti gli appuntamenti di un operatore per data
		@Query(value="select appuntamento.*\r\n"
				+ "from appuntamento\r\n"
				+ "join gestito on appuntamento.id_appuntamento=gestito.id_appuntamento\r\n"
				+ "where gestito.id_operatore= :idOperatore \r\n"
				+ "and appuntamento.data_appuntamento= :dataAppuntamento and appuntamento.id_stato_appuntamento = 1", nativeQuery = true)
		List<Appuntamento> getAppuntamentoByOperatoreAndData(@Param("idOperatore") Long idOperatore, @Param("dataAppuntamento") LocalDate dataAppuntamento);
		
		@Query(value="SELECT distinct appuntamento.* \r\n"
				+ "FROM appuntamento\r\n"
				+ "join gestito on appuntamento.id_appuntamento = gestito.id_appuntamento\r\n"
				+ "join contratto on gestito.id_contratto =contratto.id_contratto\r\n"
				+ "where contratto.id_contratto = :idContratto", nativeQuery = true)
		Appuntamento getAppuntamentoByContratto(@Param("idContratto") Long idContratto );
		
		@Query(value="SELECT DISTINCT appuntamento.*\r\n"
				+ "from cliente\r\n"
				+ "join contrae on cliente.id_cliente=contrae.id_cliente\r\n"
				+ "join contratto on contrae.id_contratto = contratto.id_contratto\r\n"
				+ "join gestito on contratto.id_contratto = gestito.id_contratto\r\n"
				+ "join appuntamento on gestito.id_appuntamento = appuntamento.id_appuntamento\r\n"
				+ "where appuntamento.id_stato_appuntamento = 1\r\n"
				+ "and cliente.id_cliente = :idCliente", nativeQuery = true)
		List<Appuntamento> getAppuntamentoApertoByCliente(@Param("idCliente") Long idCliente);
		
		@Query(value = "SELECT DISTINCT appuntamento.*\r\n"
				+ "				from cliente\r\n"
				+ "				join contrae on cliente.id_cliente=contrae.id_cliente\r\n"
				+ "				join contratto on contrae.id_contratto = contratto.id_contratto\r\n"
				+ "                join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
				+ "				join gestito on contratto.id_contratto = gestito.id_contratto\r\n"
				+ "				join appuntamento on gestito.id_appuntamento = appuntamento.id_appuntamento\r\n"
				+ "				where appuntamento.id_stato_appuntamento = 1\r\n"
				+ "				and cliente.id_cliente = :idCliente\r\n"
				+ "             and immobile.id_immobile = :idImmobile", nativeQuery = true)
		List<Appuntamento> getAppuntamentoApertoByClienteAndImobile(@Param("idCliente") Long idCliente, @Param("idImmobile") Long idImmobile); 
		
		@Query(value = "SELECT appuntamento.*\r\n"
				+ "from immobile\r\n"
				+ "join contratto on immobile.id_immobile = contratto.id_immobile\r\n"
				+ "join gestito on contratto.id_contratto = gestito.id_contratto\r\n"
				+ "join appuntamento on gestito.id_appuntamento = appuntamento.id_appuntamento\r\n"
				+ "where appuntamento.id_stato_appuntamento = 1\r\n"
				+ "and immobile.id_immobile = :idImmobile", nativeQuery = true)
		List<Appuntamento> getAppuntamentiApertiByImmobile(@Param("idImmobile") Long idImmobile);
		
		@Query(value = "SELECT appuntamento.*\r\n"
				+ "from immobile\r\n"
				+ "join contratto on immobile.id_immobile = contratto.id_immobile\r\n"
				+ "join gestito on contratto.id_contratto = gestito.id_contratto\r\n"
				+ "join appuntamento on gestito.id_appuntamento = appuntamento.id_appuntamento\r\n"
				+ "where appuntamento.id_stato_appuntamento = 1\r\n"
				+ "and immobile.id_immobile = :idImmobile", nativeQuery = true)
		List<Appuntamento> isImmobileOccupato(@Param("idImmobile") Long idImmobile);
		
		@Query(value = "SELECT COUNT(*) \r\n"
				+ "FROM appuntamento \r\n"
				+ "WHERE data_appuntamento = :data\r\n"
				+ "AND ora_inizio < :oraFine "
				+ "AND ora_fine > :oraInizio "
				+ "AND appuntamento.id_stato_appuntamento=1", nativeQuery = true)
		Integer isOccupato(@Param("data") LocalDate dataAppuntamento, @Param("oraInizio") LocalTime oraInizio, @Param("oraFine") LocalTime oraFine);
		
		@Query(value="SELECT appuntamento.* \r\n"
					+ "FROM appuntamento\r\n"
					+ "join gestito on appuntamento.id_appuntamento=gestito.id_appuntamento\r\n"
					+ "join contratto on gestito.id_contratto=contratto.id_contratto\r\n"
					+ "where appuntamento.id_stato_appuntamento=1\r\n"
					+ "and contratto.id_contratto = :idContratto;", nativeQuery = true)
		List<Appuntamento> getAppuntamentiApertiByContratto(@Param("idContratto") Long idContratto);
		
}
