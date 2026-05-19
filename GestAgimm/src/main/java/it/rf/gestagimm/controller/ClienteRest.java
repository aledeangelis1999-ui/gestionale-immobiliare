package it.rf.gestagimm.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.rf.gestagimm.dto.ClienteDTO;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.service.ClienteService;

@RestController
@RequestMapping("/api/cliente")
public class ClienteRest {

	private final ClienteService cliServ;
	
	public ClienteRest(ClienteService cliServ) {
		this.cliServ = cliServ;
	}
	
	@PostMapping("/save")
	public ResponseEntity<?> save(@RequestBody ClienteDTO c){
		Cliente d = new Cliente();
		d.setNomeCliente(c.getNome());
		d.setCognomeCliente(c.getCognome());
		d.setCfCliente(c.getCf());
		try {
			d  = this.cliServ.salvaCliente(d);
		}catch(DataIntegrityViolationException e) {
			return ResponseEntity.status(409).build();
		}catch(Exception e) {
			return ResponseEntity.status(400).build();
		}
		return ResponseEntity.status(201).body(c);
	}
}
