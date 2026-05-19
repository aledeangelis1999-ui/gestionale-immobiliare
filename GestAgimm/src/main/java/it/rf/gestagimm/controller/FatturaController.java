package it.rf.gestagimm.controller;

import java.util.List;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import it.rf.gestagimm.dto.OffertaDTO;
import it.rf.gestagimm.model.Offerta;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.service.OffertaService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/operatore/fattura")
public class FatturaController {
	/*
    private final OffertaService offertaService;

    FatturaController(OffertaService offertaService) {
        this.offertaService = offertaService;
    }
	
	@GetMapping("")
	public String home(HttpSession session, Model m){
	    Operatore o = (Operatore) session.getAttribute("operatore");

	     System.out.println("bastard");
	    List<OffertaDTO> offerte = this.offertaService.offerteAccettateSenzaFattura();
	    m.addAttribute("offerte", offerte);
	    return "fattureHome";
	}
*/
}
