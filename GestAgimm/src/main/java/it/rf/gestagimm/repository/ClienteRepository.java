package it.rf.gestagimm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import it.rf.gestagimm.model.Cliente;

//import it.rf.gestioneagim.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
	
	public Optional<Cliente> findByCfCliente(String cfCliente);
	
	public Optional<Cliente> findByUserCliente(String userCliente);
	
	public boolean existsByUserCliente(String userCliente);
	
	@Deprecated
	@Query(value="SELECT cliente.*\r\n"
			+ "from cliente\r\n"
			+ "join contrae on cliente.id_cliente = contrae.id_cliente\r\n"
			+ "join contratto on contrae.id_contratto = contratto.id_contratto\r\n"
			+ "join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "where (contratto.id_tipo_contratto = 3\r\n"
			+ "or contratto.id_tipo_contratto = 4)\r\n"
			+ "and immobile.id_immobile = :idImmobile \r\n"
			+ "and immobile.occupato = 0", nativeQuery = true)
	public Cliente findProprietarioImmobile(@Param("idImmobile") Long idImmobile);
	
	@Query(value="select cliente.* from contrae\r\n"
			+ "join cliente on contrae.id_cliente = cliente.id_cliente\r\n"
			+ "join contratto on contrae.id_contratto = contratto.id_contratto\r\n"
			+ "join immobile on contratto.id_immobile = immobile.id_immobile\r\n"
			+ "where immobile.id_immobile = :idImmobile\r\n"
			+ "and contratto.id_tipo_contratto=10\r\n", nativeQuery = true)
	Cliente findProprietarioByImmobile(@Param("idImmobile") Long idImmobile);
	
}
