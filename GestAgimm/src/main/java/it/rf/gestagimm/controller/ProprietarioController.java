package it.rf.gestagimm.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Offerta;
import it.rf.gestagimm.model.StatoOfferta;
import it.rf.gestagimm.service.*;
import jakarta.servlet.http.HttpSession;
import it.rf.gestagimm.model.Operatore;

@Controller
@RequestMapping("operatore/proprietari")
public class ProprietarioController {

    private final StatoOffertaService statoOffertaService;

    private final OffertaService offertaService;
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
	
    ProprietarioController (DestinazioneUsoService destinazioneUsoService, 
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
    					SlotService slotService, OffertaService offertaService, StatoOffertaService statoOffertaService) {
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
        this.offertaService = offertaService;
        this.statoOffertaService = statoOffertaService;
    }
	
	
	@GetMapping("/home")
	public String home(Model m, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


	    List<Cliente> clienti = this.cliServ.findAll();
	    m.addAttribute("clienti", clienti);
		return "gestioneProprietari";
	}
	
	@GetMapping("/ricerca")
	public String ricerca(@RequestParam String cfCliente, RedirectAttributes r, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");

	    
	   
	    
		
		Optional<Cliente> opt = this.cliServ.findByCf(cfCliente);
		if(opt.isEmpty()) {
			r.addFlashAttribute("messRic", "Cliente non trovato");
		}else {
			Cliente c = opt.get();
			r.addFlashAttribute("cliente", c);
			List<Immobile> immobiliOfferte = this.immobileService.findImmobiliConOffertaByProprietario(c.getIdCliente());
			if(immobiliOfferte.isEmpty()) {
				r.addFlashAttribute("messImm", "Nessun immobile in trattativa");
			}
			r.addFlashAttribute("immobili", immobiliOfferte);
			System.out.println("---------------------------");
			immobiliOfferte.forEach(p->System.out.println(p.getIdImmobile()));
		}
		
		
		return "redirect:home";
	}
	
	@GetMapping("/vediOfferte")
	public String vediOfferte(@RequestParam Long idImmobile, Long idCliente, RedirectAttributes r, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		List<Offerta> offerte = this.offertaService.findOfferteByImmobile(idImmobile);
		r.addFlashAttribute("offerte", offerte);
		Cliente c = this.cliServ.findById(idCliente).get();
		r.addFlashAttribute("cliente", c);
		List<Immobile> immobiliOfferte = this.immobileService.findImmobiliConOffertaByProprietario(c.getIdCliente());
		if(immobiliOfferte.isEmpty()) {
			r.addFlashAttribute("messImm","Nessuna offerta sugli immobili");
		}
		r.addFlashAttribute("immobili", immobiliOfferte);
		r.addFlashAttribute("idImmobile", idImmobile);
		return "redirect:home";
	}
	
	@PostMapping("/rifiuta")
	public String vediOfferte(@RequestParam Long idOfferta, Long idImmobile, Long idCliente, RedirectAttributes r, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");



		Cliente c = this.cliServ.findById(idCliente).get();
		r.addFlashAttribute("cliente", c);
		List<Immobile> immobiliOfferte = this.immobileService.findImmobiliConOffertaByProprietario(c.getIdCliente());
		r.addFlashAttribute("immobili", immobiliOfferte);
		//Modifica stato offerta
		StatoOfferta so = this.statoOffertaService.findById(3L);
		Offerta of = this.offertaService.findById(idOfferta);
		of.setStatoOfferta(so);
		this.offertaService.save(of);
		List<Offerta> offerte = this.offertaService.findOfferteByImmobile(idImmobile);
		System.out.println("-----------DIMENSIONE DI LISTA DELLE OFFERTE: "+offerte.size());
		r.addFlashAttribute("offerte", offerte);
		return "redirect:home";
	}
	
	@PostMapping("/accetta")
	public String accettaOfferta(@RequestParam Long idOfferta, Long idImmobile, Long idCliente, RedirectAttributes r, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");



		Cliente c = this.cliServ.findById(idCliente).get();
		r.addFlashAttribute("cliente", c);

		StatoOfferta so = this.statoOffertaService.findById(2L);
		Offerta of = this.offertaService.findById(idOfferta);
		of.setStatoOfferta(so);
		this.offertaService.save(of);
		Immobile i = of.getContrattoOfferta().getImmobileContratto();
		i.setOccupato(true);
		this.immobileService.saveImmobile(i);
		List<Offerta> offerte = this.offertaService.findOfferteByImmobile(idImmobile);
		r.addFlashAttribute("offerte", offerte);
		List<Immobile> immobiliOfferte = this.immobileService.findImmobiliConOffertaByProprietario(c.getIdCliente());
		r.addFlashAttribute("immobili", immobiliOfferte);
		return "redirect:home";
		
	}
	
}
