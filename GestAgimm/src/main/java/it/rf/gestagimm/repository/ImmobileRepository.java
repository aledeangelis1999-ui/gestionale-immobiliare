package it.rf.gestagimm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import it.rf.gestagimm.dto.ListaImmobiliDTO;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Pertinenza;

public interface ImmobileRepository extends JpaRepository<Immobile, Long>{
	
	 boolean existsByFoglioAndSubalternoAndParticella(Integer foglio, Integer subalterno, Integer particella);
	
	@Query(value="	 SELECT DISTINCT immobile.*\r\n"
			+ "		 FROM contratto\r\n"
			+ "		 JOIN immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "		 JOIN indirizzo on immobile.id_indirizzo = indirizzo.id_indirizzo\r\n"
			+ "		 JOIN contiene on immobile.id_immobile = contiene.id_immobile\r\n"
			+ "		 WHERE ID_TIPO_CONTRATTO = :tipoContratto\r\n"
			+ "		 AND immobile.n_vani >= :nVani\r\n"
			+ "		 AND immobile.mq_immobile >= :mqImmobile\r\n"
			+ "		 AND indirizzo.nome_comune = :nomeComune\r\n"
			+ "		 AND immobile.occupato = 0\r\n"
			+ "		 AND immobile.id_immobile in (\r\n"
			+ "    SELECT id_immobile\r\n"
			+ "    FROM contiene\r\n"
			+ "    WHERE id_pertinenza IN (:listaPertinenze)\r\n"
			+ "    GROUP BY id_immobile\r\n"
			+ "    HAVING COUNT(DISTINCT id_pertinenza) = :size)", nativeQuery = true)
	List<Immobile> findComuneByTipoContrattoNvaniMqNomeComunePertinenza(@Param("tipoContratto") Long idTipoContratto, @Param("nVani") Integer nVani, 
																			   @Param("mqImmobile") Integer mq, @Param("nomeComune") String nomeComune,
																			   @Param("listaPertinenze") List<Long> listaPertinenze, @Param("size") Integer size);
	
	@Query(value = """
			SELECT DISTINCT
			    contratto.id_tipo_contratto as idTipoContr,
			    indirizzo.nome_comune as comune,
			    indirizzo.via as via,
			    immobile.id_immobile as idImmobile,
			    immobile.descrizione_immobile as descrizione,
			    immobile.mq_immobile as metriQuadri,
			    immobile.n_vani as nVani,
			    immobile.occupato as occupato,
			    contratto.importo as importo
			FROM contratto
			JOIN immobile ON contratto.id_immobile = immobile.id_immobile
			JOIN indirizzo ON immobile.id_indirizzo = indirizzo.id_indirizzo
			JOIN contiene ON immobile.id_immobile = contiene.id_immobile
			WHERE contratto.id_tipo_contratto = :tipoContratto
			AND immobile.n_vani >= :nVani
			AND immobile.mq_immobile >= :mqImmobile
			AND immobile.occupato = 0
			AND indirizzo.nome_comune = :nomeComune
			AND immobile.id_immobile IN (
			    SELECT id_immobile
			    FROM contiene
			    WHERE id_pertinenza IN (:listaPertinenze)
			    GROUP BY id_immobile
			    HAVING COUNT(DISTINCT id_pertinenza) = :size
			)
			""", nativeQuery = true)
			List<ListaImmobiliDTO> findDTOComuneByTipoContrattoNvaniMqNomeComunePertinenza(
			    @Param("tipoContratto") Long idTipoContratto,
			    @Param("nVani") Integer nVani,
			    @Param("mqImmobile") Integer mq,
			    @Param("nomeComune") String nomeComune,
			    @Param("listaPertinenze") List<Long> listaPertinenze,
			    @Param("size") Integer size
			);
	
	@Query(value="	 SELECT DISTINCT immobile.*\r\n"
			+ "		 FROM contratto\r\n"
			+ "		 JOIN immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "		 JOIN indirizzo on immobile.id_indirizzo = indirizzo.id_indirizzo\r\n"
			+ "		 WHERE ID_TIPO_CONTRATTO = :tipoContratto\r\n"
			+ "		 AND immobile.n_vani >= :nVani\r\n"
			+ "		 AND immobile.mq_immobile >= :mqImmobile\r\n"
			+ "		 AND immobile.occupato = 0\r\n"
			+ "		 AND indirizzo.nome_comune = :nomeComune", nativeQuery = true)
	List<Immobile> findComuneByTipoContrattoNvaniMqNomeComune(@Param("tipoContratto") Long idTipoContratto, @Param("nVani") Integer nVani, 
															  @Param("mqImmobile") Integer mq, @Param("nomeComune") String nomeComune);
	

	@Query(value = """
			SELECT DISTINCT
			    contratto.id_tipo_contratto as idTipoContr,
			    indirizzo.nome_comune as comune,
			    indirizzo.via as via,
			    immobile.id_immobile as idImmobile,
			    immobile.descrizione_immobile as descrizione,
			    immobile.mq_immobile as metriQuadri,
			    immobile.n_vani as nVani,
			    immobile.occupato as occupato,
			    contratto.importo as importo
			FROM contratto
			JOIN immobile ON contratto.id_immobile = immobile.id_immobile
			JOIN indirizzo ON immobile.id_indirizzo = indirizzo.id_indirizzo
			WHERE contratto.id_tipo_contratto = :tipoContratto
			AND immobile.n_vani >= :nVani
			AND immobile.mq_immobile >= :mqImmobile
			AND immobile.occupato = 0
			AND indirizzo.nome_comune = :nomeComune
			""", nativeQuery = true)
			List<ListaImmobiliDTO> findDTOComuneByTipoContrattoNvaniMqNomeComune(
			    @Param("tipoContratto") Long idTipoContratto,
			    @Param("nVani") Integer nVani,
			    @Param("mqImmobile") Integer mq,
			    @Param("nomeComune") String nomeComune
			);
	
	@Query(value = "SELECT DISTINCT immobile.*\r\n"
			+ "			from cliente\r\n"
			+ "			join contrae on cliente.id_cliente = contrae.id_cliente\r\n"
			+ "            join contratto on contrae.id_contratto = contratto.id_contratto\r\n"
			+ "            join immobile on contratto.id_immobile = immobile.id_immobile \r\n"
			+ "			join gestito on contratto.id_contratto = gestito.id_contratto\r\n"
			+ "			join appuntamento on gestito.id_appuntamento = appuntamento.id_appuntamento\r\n"
			+ "			where cliente.id_cliente = :idCliente\r\n"
			+ "			and appuntamento.id_stato_appuntamento = 1\r\n"
			+ "			and immobile.occupato = 0"
			+ "			and contratto.id_tipo_contratto!=9", nativeQuery = true)
	List<Immobile> findImmobileByVisiteAperte(@Param("idCliente") Long idCliente);
	
	@Query(value="select immobile.* from immobile\r\n"
			+ "join contratto on immobile.id_immobile = contratto.id_immobile\r\n"
			+ "join contrae on contratto.id_contratto = contrae.id_contratto\r\n"
			+ "where contrae.id_cliente = :idCliente\r\n"
			+ "and contratto.id_tipo_contratto = 10", nativeQuery = true)
	List<Immobile> findByCliente(@Param("idCliente") Long idCliente);
	
	@Query(value="SELECT immobile.*\r\n"
			+ "from immobile\r\n"
			+ "join contratto on immobile.id_immobile = contratto.id_immobile	\r\n"
			+ "join contrae on contratto.id_contratto = contrae.id_contratto	\r\n"
			+ "join cliente on contrae.id_cliente = cliente.id_cliente			\r\n"
			+ "where(contratto.id_tipo_contratto=4 or contratto.id_tipo_contratto=3)\r\n"
			+ "and cliente.id_cliente = :idCliente\r\n"
			+ "and immobile.occupato = 0\r\n"
			+ "and immobile.id_immobile in (select contratto.id_immobile\r\n"
			+ "							 from contratto\r\n"
			+ "                             join offerta on contratto.id_contratto = offerta.id_contratto\r\n"
			+ "                             where offerta.id_stato_offerta = 1)", nativeQuery = true)
	List<Immobile> findImmobiliConOffertaByProprietario(@Param("idCliente") Long idCliente);
	
	@Query(value="SELECT	contratto.id_tipo_contratto as idTipoContr,\r\n"
			+ "		immobile.id_immobile as idImmobile,\r\n"
			+ "		indirizzo.nome_comune as comune,\r\n"
			+ "		indirizzo.via as via,\r\n"
			+ "        immobile.descrizione_immobile as descrizione,\r\n"
			+ "        immobile.mq_immobile as metriQuadri,\r\n"
			+ "        immobile.n_vani as nvVani,\r\n"
			+ "        immobile.occupato as occupato,\r\n"
			+ "        cliente.id_cliente as idCliente,\r\n"
			+ "        cliente.nome_cliente as nomeCliente,\r\n"
			+ "        cliente.cognome_cliente as cognomeCliente,\r\n"
			+ "        cliente.cf_cliente as cfCliente\r\n"
			+ "from	cliente\r\n"
			+ "join contrae on contrae.id_cliente = cliente.id_cliente\r\n"
			+ "join contratto on contrae.id_contratto = contratto.id_contratto\r\n"
			+ "join tipo_contratto on contratto.id_tipo_contratto = tipo_contratto.id_tipo_contratto\r\n"
			+ "join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "join indirizzo on immobile.id_indirizzo = indirizzo.id_indirizzo\r\n"
			+ "where cliente.cf_cliente is not null\r\n"
			+ "and (contratto.id_tipo_contratto = 4 or contratto.id_tipo_contratto = 3)"
			+ "        ", nativeQuery = true)
	List<ListaImmobiliDTO> findImmobiliLista(); 
	@Query(value="SELECT contratto.id_tipo_contratto as idTipoContr, "
			+ "		immobile.id_immobile as idImmobile,\r\n"
			+ "		indirizzo.nome_comune as comune,\r\n"
			+ "		indirizzo.via as via,\r\n"
			+ "        immobile.descrizione_immobile as descrizione,\r\n"
			+ "        immobile.mq_immobile as metriQuadri,\r\n"
			+ "        immobile.n_vani as nvVani,\r\n"
			+ "        immobile.occupato as occupato,\r\n"
			+ "        cliente.id_cliente as idCliente,\r\n"
			+ "        cliente.nome_cliente as nomeCliente,\r\n"
			+ "        cliente.cognome_cliente as cognomeCliente,\r\n"
			+ "        cliente.cf_cliente as cfCliente\r\n"
			+ "from	cliente\r\n"
			+ "join contrae on contrae.id_cliente = cliente.id_cliente\r\n"
			+ "join contratto on contrae.id_contratto = contratto.id_contratto\r\n"
			+ "join tipo_contratto on contratto.id_tipo_contratto = tipo_contratto.id_tipo_contratto\r\n"
			+ "join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "join indirizzo on immobile.id_indirizzo = indirizzo.id_indirizzo\r\n"
			+ "where cliente.id_cliente = :idCliente\r\n"
			+ "and (contratto.id_tipo_contratto = 3 or contratto.id_tipo_contratto = 4)", nativeQuery = true)
	List<ListaImmobiliDTO> findDTOByCliente(@Param("idCliente") Long idCliente);
	
}
