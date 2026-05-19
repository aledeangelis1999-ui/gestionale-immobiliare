package it.rf.gestagimm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import it.rf.gestagimm.model.Indirizzo;

public interface IndirizzoRepository extends JpaRepository<Indirizzo, Long>{
	
	@Query(value="SELECT DISTINCT nome_comune\r\n"
			+ "FROM indirizzo", nativeQuery = true)
	List<String> findComuni();
	
	@Query(value="SELECT DISTINCT indirizzo.nome_comune\r\n"
			+ "from indirizzo\r\n"
			+ "join immobile on indirizzo.id_indirizzo = immobile.id_indirizzo\r\n"
			+ "join contratto on immobile.id_immobile = contratto.id_immobile\r\n"
			+ "where contratto.id_tipo_contratto = 3 \r\n"
			+ "or contratto.id_tipo_contratto = 4", nativeQuery = true)
	List<String> findComuniVendita();
	
}
