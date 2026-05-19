package it.rf.gestagimm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.RequestParam;

import it.rf.gestagimm.dto.OffertaDTO;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Fattura;
import it.rf.gestagimm.model.Offerta;

public interface OffertaRepository extends JpaRepository<Offerta, Long>{
	
	List<Offerta> findByContrattoOfferta(Contratto contrattoOfferta);
	
	@Deprecated
	@Query(value="SELECT	id_offetta as idOffetta,\r\n"
			+ "		data_offerta as dataOfferta,\r\n"
			+ "     importo as importo,\r\n"
			+ "     offerta_accettata as offertaAccettata,\r\n"
			+ "     id_contratto as idContratto,\r\n"
			+ "		cliente.id_cliente as idCliente, \r\n"
			+ "		cliente.nome_cliente as nomeCliente, \r\n"
			+ "		cliente.cognome_cliente as cognomeCliente, \r\n"
			+ "		cliente.cf_cliente as cfCliente \r\n"
			+ "from immobile\r\n"
			+ "join contratto on immobile.id_immobile = contratto.id_immobile\r\n"
			+ "join contrae on contratto.id_contratto = contrae.id_contratto\r\n"
			+ "join cliente on contrae.id_cliente = cliente.id_cliente\r\n"
			+ "join offerta on contratto.id_contratto = offerta.id_contratto\r\n"
			+ "where contratto.id_immobile = :idImmobile", nativeQuery = true)
	List<OffertaDTO> getOfferteByImmobile(@Param("idImmobile") Long idImmobile);
	
	@Query(value="SELECT offerta.*\r\n"
			+ "from immobile 	\r\n"
			+ "join contratto on immobile.id_immobile = contratto.id_immobile\r\n"
			+ "join offerta on offerta.id_contratto = contratto.id_contratto\r\n"
			+ "join contrae on contratto.id_contratto = contrae.id_contratto\r\n"
			+ "join cliente on contrae.id_cliente = cliente.id_cliente		 \r\n"
			+ "where(contratto.id_tipo_contratto=5 or contratto.id_tipo_contratto=6)\r\n"
			+ "and offerta.id_stato_offerta = 1\r\n"
			+ "and immobile.occupato = 0\r\n"
			+ "and immobile.id_immobile = :idImmobile", nativeQuery = true)
	List<Offerta> findOffertaByImmobile(@Param("idImmobile") Long idImmobile);
	
	@Query(value="SELECT 	cliente.id_cliente as idCliente,\r\n"
			+ "		cliente.nome_cliente as nomeCliente,\r\n"
			+ "		cliente.cognome_cliente as cognomeCliente,\r\n"
			+ "		cliente.cf_cliente as cfCliente,\r\n"
			+ "		offerta.id_offetta as idOfferta,\r\n"
			+ "        contratto.id_contratto as idContratto,\r\n"
			+ "		offerta.importo as importo,\r\n"
			+ "		offerta.data_offerta as dataOfferta,\r\n"
			+ "		fattura.data_emissione_fattura as dataEmissioneFattura,\r\n"
			+ "		indirizzo.via as via,\r\n"
			+ "        indirizzo.nome_comune as nomeComune,\r\n"
			+ "		contratto.percentuale_concordata as percentualeConcordata\r\n"
			+ "from contratto\r\n"
			+ "join offerta on contratto.id_contratto = offerta.id_contratto\r\n"
			+ "left join fattura on contratto.id_contratto = fattura.id_contratto\r\n"
			+ "join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "join indirizzo on immobile.id_indirizzo = indirizzo.id_indirizzo\r\n"
			+ "join contrae on contratto.id_contratto = contrae.id_contratto\r\n"
			+ "join cliente on contrae.id_cliente = cliente.id_cliente\r\n"
			+ "where offerta.id_stato_offerta = 2\r\n"
			+ "and fattura.id_fattura is null", nativeQuery = true)
	public List<OffertaDTO> offerteAccettateSenzaFattura();
	
	@Query(value="SELECT 	cliente.id_cliente as idCliente,\r\n"
			+ "		cliente.nome_cliente as nomeCliente,\r\n"
			+ "		cliente.cognome_cliente as cognomeCliente,\r\n"
			+ "		cliente.cf_cliente as cfCliente,\r\n"
			+ "		offerta.id_offetta as idOfferta,\r\n"
			+ "        contratto.id_contratto as idContratto,\r\n"
			+ "		offerta.importo as importo,\r\n"
			+ "		offerta.data_offerta as dataOfferta,\r\n"
			+ "		fattura.data_emissione_fattura as dataEmissioneFattura,\r\n"
			+ "		indirizzo.via as via,\r\n"
			+ "        indirizzo.nome_comune as nomeComune,\r\n"
			+ "		contratto.percentuale_concordata as percentualeConcordata\r\n"
			+ "from contratto\r\n"
			+ "join offerta on contratto.id_contratto = offerta.id_contratto\r\n"
			+ "left join fattura on contratto.id_contratto = fattura.id_contratto\r\n"
			+ "join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "join indirizzo on immobile.id_indirizzo = indirizzo.id_indirizzo\r\n"
			+ "join contrae on contratto.id_contratto = contrae.id_contratto\r\n"
			+ "join cliente on contrae.id_cliente = cliente.id_cliente\r\n"
			+ "where offerta.id_stato_offerta = 2\r\n"
			+ "and fattura.id_fattura is null \r\n"
			+ "and cliente.id_cliente = :idCliente", nativeQuery = true)
	public List<OffertaDTO> getOfferteAccettateSenzaFatturaByCliente(@Param("idCliente") Long idCliente);
	@Query(value="SELECT\r\n"
			+ "    acq.id_cliente                  AS idCliente,\r\n"
			+ "    acq.nome_cliente                AS nomeCliente,\r\n"
			+ "    acq.cognome_cliente             AS cognomeCliente,\r\n"
			+ "    acq.cf_cliente                  AS cfCliente,\r\n"
			+ "    o.id_offetta                    AS idOfferta,\r\n"
			+ "    con_visita.id_contratto         AS idContratto,\r\n"
			+ "    o.importo                       AS importo,\r\n"
			+ "    o.data_offerta                  AS dataOfferta,\r\n"
			+ "    f.data_emissione_fattura        AS dataEmissioneFattura,\r\n"
			+ "    ind.via                         AS via,\r\n"
			+ "    ind.nome_comune                 AS nomeComune,\r\n"
			+ "    tc.percentuale_contratto        AS percentuale\r\n"
			+ "FROM cliente prop\r\n"
			+ "JOIN contrae cr_prop       ON cr_prop.id_cliente           = prop.id_cliente\r\n"
			+ "JOIN contratto con_vendita ON con_vendita.id_contratto      = cr_prop.id_contratto\r\n"
			+ "                          AND con_vendita.id_tipo_contratto  = 3\r\n"	//La condizione ulteriore sulla join permette di prendere solo il contratto vendita
			+ "JOIN immobile i            ON i.id_immobile                 = con_vendita.id_immobile\r\n"	//E l'utilizzo dell'alias permette di trattare 	
			+ "JOIN indirizzo ind         ON ind.id_indirizzo              = i.id_indirizzo\r\n"			//Ogni occorrenza dell'alias come una tabella diversa
			+ "JOIN contratto con_visita  ON con_visita.id_immobile        = i.id_immobile\r\n"
			+ "                          AND con_visita.id_tipo_contratto   = 5\r\n"
			+ "JOIN tipo_contratto tc     ON tc.id_tipo_contratto          = con_visita.id_tipo_contratto\r\n"
			+ "JOIN offerta o             ON o.id_contratto                = con_visita.id_contratto\r\n"
			+ "JOIN stato_offerta so      ON so.id_stato_offerta           = o.id_stato_offerta\r\n"
			+ "JOIN contrae cr_acq        ON cr_acq.id_contratto           = con_visita.id_contratto\r\n"
			+ "JOIN cliente acq           ON acq.id_cliente                = cr_acq.id_cliente\r\n"
			+ "LEFT JOIN fattura f        ON f.id_contratto                = con_visita.id_contratto\r\n"
			+ "WHERE so.nome_stato_offerta = 'Accettata'\r\n"
			+ "  AND prop.cf_cliente = :cfCliente\r\n"
			+ "\r\n"
			+ "UNION\r\n"		//Siccome sarebbe troppo complesso utilizzare altre condizioni si utilizza una union per unire i due casi
			+ "\r\n"
			+ "SELECT\r\n"
			+ "    acq.id_cliente,\r\n"
			+ "    acq.nome_cliente,\r\n"
			+ "    acq.cognome_cliente,\r\n"
			+ "    acq.cf_cliente,\r\n"
			+ "    o.id_offetta,\r\n"
			+ "    con_visita.id_contratto,\r\n"
			+ "    o.importo,\r\n"
			+ "    o.data_offerta,\r\n"
			+ "    f.data_emissione_fattura,\r\n"
			+ "    ind.via,\r\n"
			+ "    ind.nome_comune,\r\n"
			+ "    tc.percentuale_contratto\r\n"
			+ "FROM cliente prop\r\n"
			+ "JOIN contrae cr_prop       ON cr_prop.id_cliente           = prop.id_cliente\r\n"
			+ "JOIN contratto con_affitto ON con_affitto.id_contratto      = cr_prop.id_contratto\r\n"
			+ "                          AND con_affitto.id_tipo_contratto  = 4\r\n"
			+ "JOIN immobile i            ON i.id_immobile                 = con_affitto.id_immobile\r\n"
			+ "JOIN indirizzo ind         ON ind.id_indirizzo              = i.id_indirizzo\r\n"
			+ "JOIN contratto con_visita  ON con_visita.id_immobile        = i.id_immobile\r\n"
			+ "                          AND con_visita.id_tipo_contratto   = 6\r\n"
			+ "JOIN tipo_contratto tc     ON tc.id_tipo_contratto          = con_visita.id_tipo_contratto\r\n"
			+ "JOIN offerta o             ON o.id_contratto                = con_visita.id_contratto\r\n"
			+ "JOIN stato_offerta so      ON so.id_stato_offerta           = o.id_stato_offerta\r\n"
			+ "JOIN contrae cr_acq        ON cr_acq.id_contratto           = con_visita.id_contratto\r\n"
			+ "JOIN cliente acq           ON acq.id_cliente                = cr_acq.id_cliente\r\n"
			+ "LEFT JOIN fattura f        ON f.id_contratto                = con_visita.id_contratto\r\n"
			+ "WHERE so.nome_stato_offerta = 'Accettata'\r\n"
			+ "  AND prop.cf_cliente = :cfCliente", nativeQuery = true)
	public List<OffertaDTO> findOfferteAccettateByProprietario(@Param("cfCliente") String cfCliente);
	
}
