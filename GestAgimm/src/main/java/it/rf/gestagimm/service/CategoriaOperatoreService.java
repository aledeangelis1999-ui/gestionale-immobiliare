package it.rf.gestagimm.service;

import java.lang.StackWalker.Option;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.CategoriaOperatore;
import it.rf.gestagimm.repository.CategoriaOperatoreRepository;


@Service
public class CategoriaOperatoreService {

	@Autowired
	CategoriaOperatoreRepository catOpRepo;
	
	public Optional<CategoriaOperatore> getById(Long id){
		return this.catOpRepo.findById(id);
	}
	
	public List<CategoriaOperatore> findAll(){
		return this.catOpRepo.findAll();
	}
	public CategoriaOperatore save(CategoriaOperatore cat) {
		return this.catOpRepo.save(cat);
	}
}
