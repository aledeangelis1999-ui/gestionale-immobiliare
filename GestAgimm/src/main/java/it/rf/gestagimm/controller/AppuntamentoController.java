package it.rf.gestagimm.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.dto.HomeOperatoreDTO;
import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Collaborazione;
import it.rf.gestagimm.model.Contrae;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.FasciaOraria;
import it.rf.gestagimm.model.Fattura;
import it.rf.gestagimm.model.Gestito;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Offerta;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.model.StatoContratto;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.service.*;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("operatore/appuntamenti")
public class AppuntamentoController {

    private final StatoContrattoService statoContrattoService;
	private final AppuntamentoService appuntamentoService;
    private final ClienteService cliServ;
    private final IndirizzoService indirizzoService;
    private final DestinazioneUsoService destinazioneUsoService;
    private final ContieneService contieneServ;
    private final ContrattoService contrattoService;
    private final TipoContrattoService tipoContrattoService;
    private final ContraeService contraeService;
	private final ImmobileService immobileService;
	private final PertinenzaService pertinenzaServ;
	private final GestitoService gestitoService;
	private final StatoAppuntamentoService statoAppuntamentoService;
	private final SlotService slotService;
	
    AppuntamentoController (DestinazioneUsoService destinazioneUsoService, 
    					IndirizzoService indirizzoService, 
    					ClienteService cliServ, 
    					ClienteService clienteService,
    					ContieneService contieneServ,
    					ContrattoService contrattoService,
    					TipoContrattoService tipoContrattoService,
    					ContraeService contraeService,
    					ImmobileService immobileService,
    					PertinenzaService pertinenzaServ,
    					AppuntamentoService appuntamentoService,
    					GestitoService gestitoService,
    					StatoAppuntamentoService statoAppuntamentoService,
    					SlotService slotService, StatoContrattoService statoContrattoService) {
        this.destinazioneUsoService = destinazioneUsoService;
        this.indirizzoService = indirizzoService;
        this.cliServ = cliServ;
        this.contieneServ = contieneServ;
        this.contrattoService = contrattoService;
        this.tipoContrattoService = tipoContrattoService;
        this.contraeService = contraeService;
        this.immobileService = immobileService;
        this.pertinenzaServ = pertinenzaServ;
        this.appuntamentoService = appuntamentoService;
        this.gestitoService = gestitoService;
        this.statoAppuntamentoService = statoAppuntamentoService;
        this.slotService = slotService;
        this.statoContrattoService = statoContrattoService;
    }	
	
    

    
    
    //==== HOME ======
	@GetMapping("/home")
	public String home(Model m, HttpSession session) {
		Operatore o = (Operatore) session.getAttribute("operatore");

		List<Cliente> clienti = this.cliServ.findAll();
		m.addAttribute("clienti", clienti);
		return "homeAppuntamenti";
	}
	
	@GetMapping("/selCliente")
	public String selCliente(@RequestParam Long idCliente, RedirectAttributes redirect, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Optional<Cliente> opt = this.cliServ.findById(idCliente);
		if(opt.isEmpty()) {
			redirect.addFlashAttribute("messaggioRicerca", "Cliente non trovato");
			return "redirect:/operatore/appuntamenti/home";
		}
		redirect.addFlashAttribute("cliente", opt.get());
		
		
		return "redirect:/operatore/appuntamenti/home";
	}
	
	@GetMapping("/selData")
	public String selData(@RequestParam LocalDate data, Long idCliente, HttpSession session, RedirectAttributes r) {
		//Qui settare appuntamento nella sede;
		
		//L'immobile 1 Ã¨ l'agenzia
		Immobile i = this.immobileService.findById(1L).get();
		
		
		
		
		Operatore o = (Operatore) session.getAttribute("operatore");
		List<FasciaOraria> disp = this.appuntamentoService.getDisponiblitaByImmobile(idCliente, data, i.getIdImmobile());
		r.addFlashAttribute("disp",disp);
		List<HomeOperatoreDTO> appuntamenti = this.appuntamentoService.getDTOAppuntamentiByDataAndOperatoreAndImmobile(o.getIdOperatore() ,i.getIdImmobile(), data);
		r.addFlashAttribute("appuntamenti",appuntamenti);
		Cliente c = this.cliServ.findById(idCliente).get();
		r.addFlashAttribute("cliente", c);
		r.addFlashAttribute("data", data);
		
		return "redirect:/operatore/appuntamenti/home";
	}
	
	@PostMapping("/selOrario")
	public String selOrario(@RequestParam LocalTime orario, Integer durata, LocalDate data, Long idCliente, RedirectAttributes r,
							HttpSession session) {
		LocalTime oraFine = orario.plusMinutes(durata);
		Boolean occupato = this.appuntamentoService.isOccupato(data, orario, oraFine);
		Operatore o = (Operatore) session.getAttribute("operatore");
		if(occupato) {
			r.addFlashAttribute("messaggioOra", "Orario non disponibile");
		}else {
			
			//Salvataggio dell'appuntamento
			
			//Tipo contratto 9 Ã¨ appuntamento generico
			
			
			//Immobile 1 Ã¨ agenzia
			
	    	Immobile i = this.immobileService.findById(1L).get();
	    	Cliente c = this.cliServ.findById(idCliente).get();
	    	TipoContratto tc = this.tipoContrattoService.findById(9L).get();
	    	
	    	StatoContratto st = this.statoContrattoService.findById(1L);
	    	Contratto contr = this.contrattoService.save(new Contratto(
	    			LocalDate.now(),
	    			null,
	    			new ArrayList<Fattura>(),
	    			new ArrayList<Offerta>(),
	    			tc,
	    			new ArrayList<Contrae>(),
	    			i,
	    			new ArrayList<Collaborazione>(),
	    			st
	    			));
	    	
	    	//Insert in contrae
	    	Contrae contrae = this.contraeService.save(new Contrae(contr, c));
	    	
	    	//Poi infine insert in gestito e appuntamento
	    	
	    	//Appuntamento
	    	//LocalTime oraFine = this.appuntamentoService.calcolaOraFine(oraInizio, durata);
	    	Appuntamento a = this.appuntamentoService.save(new Appuntamento(
	    			data,
	    			orario,
	    			oraFine,
	    			null, //Note ancora da aggiungere in form
	    			new ArrayList<Gestito>(),
	    			this.statoAppuntamentoService.findById(Long.parseLong("1")).get()
	    			));
	    	
	    	//Gestito
	    	
	    	//Chiusure di tutti gli appuntamenti aperti del cliente
	    	List<Appuntamento> appuntamenti = this.appuntamentoService.getAppuntamentoApertoByCliente(c.getIdCliente());
	    	appuntamenti.forEach(app->{
	    		//Stato annullato
	    		StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("4")).get();
	    		app.setStatoAppuntamento(sa);
	    		this.appuntamentoService.save(app);
	    	});
	    	
	    	Gestito g = this.gestitoService.save(new Gestito(data, o, a, contr));
			
			return "redirect:/operatore/home";
		}
		
		Immobile i = this.immobileService.findById(1L).get();
		List<FasciaOraria> disp = this.appuntamentoService.getDisponiblitaByImmobile(idCliente, data, i.getIdImmobile());
		r.addFlashAttribute("data", data);
		r.addFlashAttribute("disp", disp);
		r.addFlashAttribute("cliente", this.cliServ.findById(idCliente).get());
		List<HomeOperatoreDTO> appuntamenti = this.appuntamentoService.getAppuntamentiOdierni(o, data);
		r.addFlashAttribute("appuntamenti",appuntamenti);
		
		return "redirect:/operatore/appuntamenti/home";
	}
	
	
	
}
