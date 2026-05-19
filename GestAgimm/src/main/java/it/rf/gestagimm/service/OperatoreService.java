package it.rf.gestagimm.service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.HomeOperatoreDTO;
import it.rf.gestagimm.dto.OperatoreCreateDTO;
import it.rf.gestagimm.dto.OperatoreResponseDTO;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.repository.OperatoreRepository;

@Service
public class OperatoreService {

	@Autowired
	OperatoreRepository opRepo;
	
	@Autowired
	CategoriaOperatoreService catOpServ;

	@Autowired
	org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;
	
	public Optional<Operatore> getById(Long id) {
		return this.opRepo.findById(id);
	}
	
	public Optional<Operatore> getByCf(String cf){
		return this.opRepo.findByCfOperatore(cf);
	}
	
	public Operatore save(Operatore o) throws DataIntegrityViolationException, NoSuchElementException {
		if (o.getPassword() != null && !o.getPassword().isBlank() && !isPasswordEncoded(o.getPassword())) {
			o.setPassword(passwordEncoder.encode(o.getPassword()));
		}
		return this.opRepo.save(o);
	}
	public Operatore save(OperatoreCreateDTO o) throws DataIntegrityViolationException, NoSuchElementException {
		return this.opRepo.save(new Operatore(
				o.getNome(),
				o.getCognome(),
				null,
				null,
				this.catOpServ.getById(o.getIdCategoria()).get(),
				null,
				o.getCf()
				));
	}
	public void deleteOperatroe(Operatore o) {
		this.opRepo.delete(o);
	}
	public List<Operatore> findAll(){
		return this.opRepo.findAll();
	}
	public Boolean existsByUsernameAndPassword(String username, String password) {
		Optional<Operatore> opt = Optional.ofNullable(opRepo.findByUsername(username));
		return opt.isPresent() && passwordEncoder.matches(password, opt.get().getPassword());
	}
	public Optional<Operatore> login(String username, String password) {
		Operatore user = opRepo.findByUsername(username);
		if (user == null) {
			return Optional.empty();
		}
		return passwordEncoder.matches(password, user.getPassword()) ? Optional.of(user) : Optional.empty();
	}
	public List<OperatoreResponseDTO> findAllOperatoriCategorie(){
		return this.opRepo.findAllOperatoriCategorie();
	}

	private boolean isPasswordEncoded(String password) {
		return password != null && (password.startsWith("$2a$") || password.startsWith("$2b$") || password.startsWith("$2y$"));
	}
}
