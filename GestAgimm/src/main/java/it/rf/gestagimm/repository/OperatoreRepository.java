package it.rf.gestagimm.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import it.rf.gestagimm.dto.OperatoreResponseDTO;
import it.rf.gestagimm.model.Operatore;

public interface OperatoreRepository extends JpaRepository<Operatore, Long>{
	
	public Optional<Operatore> findByCfOperatore(String cfOperatore);
    public Operatore findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByUsernameAndPassword(String username, String password);
    public Optional<Operatore> findByUsernameAndPassword(String username, String password);
    
    @Query(value="SELECT operatore.id_operatore as idOperatore,\r\n"
    		+ "			operatore.nome_operatore as nome,\r\n"
    		+ "        	operatore.cognome_operatore as cognome,\r\n"
    		+ "        	operatore.cf_operatore as cf,\r\n"
    		+ "        	operatore.id_categoria as idCategoria,\r\n"
    		+ "        	categoria_operatore.descrizione_operatore as nomeCategoria\r\n"
    		+ "	  from	operatore\r\n"
    		+ "   join categoria_operatore on operatore.id_categoria = categoria_operatore.id_categoria", nativeQuery = true)
    public List<OperatoreResponseDTO> findAllOperatoriCategorie();

}
