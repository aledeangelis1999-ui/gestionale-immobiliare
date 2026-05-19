package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Slot;
import it.rf.gestagimm.repository.SlotRepository;

@Service
public class SlotService {

	@Autowired
	SlotRepository slotRepo;
	
	public List<Slot> findAll(){
		return this.slotRepo.findAll();
	}
}
