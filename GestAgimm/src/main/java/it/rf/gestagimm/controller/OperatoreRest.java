package it.rf.gestagimm.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import it.rf.gestagimm.service.FatturaService;
import it.rf.gestagimm.service.OperatoreService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.rf.gestagimm.dto.FatturaCreateDTO;
import it.rf.gestagimm.dto.FatturaResponseDTO;
import it.rf.gestagimm.dto.OperatoreCreateDTO;
import it.rf.gestagimm.dto.OperatoreResponseDTO;
import it.rf.gestagimm.model.Fattura;

@RestController
@RequestMapping("/api/operatore")
public class OperatoreRest {

    private final FatturaService fatturaService;

    private final OperatoreService operatoreService;
    
    
    

    OperatoreRest(OperatoreService operatoreService, FatturaService fatturaService) {
        this.operatoreService = operatoreService;
        this.fatturaService = fatturaService;
    }
	
	@GetMapping("/findAll")
	public ResponseEntity<List<OperatoreResponseDTO>> findAll(){
		List<OperatoreResponseDTO> op = this.operatoreService.findAllOperatoriCategorie();
		op.forEach(o->System.out.println(o.getNomeCategoria()));
		return new ResponseEntity<List<OperatoreResponseDTO>>(op, HttpStatusCode.valueOf(200));
	}
	
	@PostMapping("/save")
	public ResponseEntity<?> save(@Valid
								  @RequestBody OperatoreCreateDTO dto,
						   		  BindingResult br){
		if(br.hasErrors()) {
			
			Map<String, String> errori = new HashMap<String, String>();
			
			br.getFieldErrors().forEach(e->{
				errori.put(e.getField(), e.getDefaultMessage());
			});
			
			return ResponseEntity.status(HttpStatus.valueOf(400)).body(errori);
		}
		
		try {
			this.operatoreService.save(dto);
			return new ResponseEntity<OperatoreCreateDTO>(dto, HttpStatusCode.valueOf(201));
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.valueOf(500)).build();
		}
	}
	
	@PostMapping("/salvaFattura")
	public ResponseEntity<?> saveFattura(@Valid
										 @RequestBody FatturaCreateDTO dto){
		FatturaResponseDTO f;
		try{
			f = this.fatturaService.save(dto);
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.valueOf(500)).build();
		}
		return ResponseEntity.status(HttpStatus.valueOf(201)).body(f);
	}
	
	
}
