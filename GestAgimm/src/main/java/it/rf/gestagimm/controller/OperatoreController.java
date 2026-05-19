package it.rf.gestagimm.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.dto.HomeOperatoreDTO;
import it.rf.gestagimm.dto.OffertaDTO;
import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Collaborazione;
import it.rf.gestagimm.model.Contrae;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Fattura;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Offerta;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.model.StatoOfferta;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.service.*;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/operatore")
public class OperatoreController {

    private final StatoOffertaService statoOffertaService;
    private final StatoContrattoService statoContrattoService;
	private final ClienteService cliServ;
	private final OperatoreService opServ;
	private final AppuntamentoService appuntamentoServ;
	private final ContrattoService contrattoService;
	private final TipoContrattoService tipoContrattoService;
	private final ImmobileService immobileService;
	private final StatoAppuntamentoService statoAppuntamentoService;
	private final ContraeService contraeService;
	private final OffertaService offertaService;
	
	public OperatoreController(ClienteService cliServ, OperatoreService opServ, AppuntamentoService appuntamentoServ, ContrattoService contrattoService,
							   TipoContrattoService tipoContrattoService, ImmobileService immobileService, StatoAppuntamentoService statoAppuntamentoService,
							   ContraeService contraeService, OffertaService offertaService, StatoContrattoService statoContrattoService, StatoOffertaService statoOffertaService){
		this.cliServ = cliServ;
		this.opServ = opServ;
		this.appuntamentoServ = appuntamentoServ;
		this.contrattoService = contrattoService;
		this.tipoContrattoService = tipoContrattoService;
		this.immobileService = immobileService;
		this.statoAppuntamentoService = statoAppuntamentoService;
		this.contraeService = contraeService;
		this.offertaService = offertaService;
		this.statoContrattoService = statoContrattoService;
		this.statoOffertaService = statoOffertaService;
	}
	
	@GetMapping("/login")
	public String login(HttpSession session) {
		System.out.println("siamo qui------------------------------------");
		
	
		
		return "loginOperatore";
	}
	
    @GetMapping("/logout")
    public String logout(HttpSession session){
    	session.invalidate();
    	return "redirect:login";
    }
	
	@GetMapping("/visita")
	public String visitaLanding(HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");

	    
		return "visitaHome";
	}
	
	@GetMapping("/home")
	public String home(HttpSession session, Model m){
		
		Operatore o = (Operatore) session.getAttribute("operatore");

		
		//Lista appuntamenti odierni
		List<HomeOperatoreDTO> appuntamenti = this.appuntamentoServ.getAppuntamentiOdierni(o , LocalDate.now());
		appuntamenti.forEach(c->System.out.println(c.getIdFormat()));

		
		if(appuntamenti.isEmpty()) {
			m.addAttribute("messaggioAppuntamenti", "Nessun appuntamento");
		}
		m.addAttribute("appuntamenti", appuntamenti);
		session.removeAttribute("immobile");
		session.removeAttribute("listaImmobili");
		return "homeOperatore";
	}
	
	@PostMapping("/annulla")
	public String annulla(@RequestParam Long idAppuntamento, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Appuntamento a = this.appuntamentoServ.findById(idAppuntamento).get();
		StatoAppuntamento sa = this.statoAppuntamentoService.findById(4L).get();
		a.setStatoAppuntamento(sa);
		this.appuntamentoServ.save(a);
		return "redirect:home";
	}


	@PostMapping("/termina")
	public String termina(@RequestParam Long idAppuntamento, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Appuntamento a = this.appuntamentoServ.findById(idAppuntamento).get();
		StatoAppuntamento sa = this.statoAppuntamentoService.findById(3L).get();
		a.setStatoAppuntamento(sa);
		this.appuntamentoServ.save(a);
		return "redirect:home";
	}
	
	// ==== GESTIONE CLIENTI ====
	@GetMapping("/gestioneClienti")
	public String gestioneClienti(Model m, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		
		//Lista clienti
		List<Cliente> clienti = this.cliServ.findAll();
		clienti.forEach(c->{
			if(c.getIdCliente()!=1) {
				c.setDisattivo(false);
			}
		});
		clienti.removeIf(
				c->c.getDisattivo()!=null && c.getDisattivo()
				);
		
		m.addAttribute("listaClienti", clienti);
		
		return "gestioneClientiOperatore";
	}
	
	
	
	@PostMapping("/cancella")
	public String delete(@RequestParam String cfCliente) {
		Cliente c = this.cliServ.findByCf(cfCliente).get();
		c.setDisattivo(true);
		this.cliServ.salvaCliente(c);
		return "redirect:gestioneClienti";
	}
	
	
	
	
	
	
	
	@GetMapping("/offerta/{idContratto}")
	public String faiOfferta(@PathVariable Long idContratto, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		
		Optional<Contratto> c = this.contrattoService.findById(idContratto);
		if(c.isEmpty()) {
			return "redirect:/home";
		}
		Contratto contr = c.get();
		session.setAttribute("contratto", contr);
		return "offertaAcquirente";
	}
	
	@PostMapping("/offerta/proposta")
	public String proposta(@RequestParam Double importo, HttpSession session) {
		
		Contratto c = (Contratto) session.getAttribute("contratto");
		//Registrazione dell'offerta
		StatoOfferta so = this.statoOffertaService.findById(1L);
		try {
			Offerta o = this.offertaService.save(new Offerta(LocalDate.now(), importo,  c, so));
		}catch(Exception e) {
			e.printStackTrace();
			return "redirect:/home";
		}
		StatoAppuntamento sa = this.statoAppuntamentoService.findById(4L).get();
		List<Appuntamento> app = this.appuntamentoServ.getAppuntamentiApertiByContratto(c.getIdContratto());
		app.forEach(co->co.setStatoAppuntamento(sa));
		app.forEach(co->this.appuntamentoServ.save(co));
		
		
		Operatore o = (Operatore) session.getAttribute("operatore");
		session.removeAttribute("contratto");
		session.removeAttribute("immobile");
//		session.setAttribute("operatore", o);
		
		return "redirect:/operatore/home";
	}
	
	
	@PostMapping("/inserimento")
	public String inserimento(@ModelAttribute Cliente c, RedirectAttributes redirect, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Cliente cl;
		try {
			cl = this.cliServ.salvaCliente(c);
		}catch(DataIntegrityViolationException e){
			redirect.addFlashAttribute("messaggio", "Codice fiscale o user esistente");
			return "redirect:/operatore/gestioneClienti";
		}
		
		redirect.addFlashAttribute("messaggio","Utente inserito con successo");
		redirect.addFlashAttribute("cliente",cl);
		return "redirect:/operatore/gestioneClienti";
	}
	
	@PostMapping("/modifica")
	public String modificaCliente(@RequestParam String nomeCliente, String cognomeCliente, String userCliente, String idCliente, String cfCliente, RedirectAttributes redirect, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Optional<Cliente> opt = this.cliServ.findById(Long.parseLong(idCliente));
		if(opt.isEmpty()) {
			return "redirect:/operatore/gestioneClienti";
		}
		Cliente c = opt.get();
		try {
			c.setNomeCliente(nomeCliente);
			c.setCognomeCliente(cognomeCliente);
			c.setUserCliente(userCliente);
			c = this.cliServ.salvaCliente(c);
		}catch(DataIntegrityViolationException e) {
			redirect.addFlashAttribute("messaggio", "Username non disponibile");
			return "redirect:/operatore/gestioneClienti";
		}
		return "redirect:/operatore/gestioneClienti";
	}
	@GetMapping("/ricerca")
	public String ricerca(@RequestParam String cfRicerca, RedirectAttributes redirect, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Optional<Cliente> opt = this.cliServ.findByCf(cfRicerca);
		if(opt.isEmpty()) {
			redirect.addFlashAttribute("messaggioRicerca", "Cliente non trovato");
			return "redirect:/operatore/gestioneClienti";
		}
		redirect.addFlashAttribute("clienteTrovato", opt.get());
		return "redirect:/operatore/gestioneClienti";
	}
	@GetMapping("/contratti")
	public String contratti(Model m, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");

	    List<Cliente> clienti = this.cliServ.findAll();
	    m.addAttribute("clienti", clienti);
		List<TipoContratto> tipiContratto = this.tipoContrattoService.findAll();
		m.addAttribute("tipiContratto", tipiContratto);
		//List<Cliente> clienti = this.cliServ.findAll();
		return "contratti";
	}
	@GetMapping("/ricercaClienteContratto")
	public String ricercaClienteContratto(@RequestParam String cfCliente, RedirectAttributes redirect, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Optional<Cliente> opt = this.cliServ.findByCf(cfCliente);
		if(opt.isEmpty()) {
			redirect.addFlashAttribute("messaggioRicerca", "Cliente non trovato");
			return "redirect:/operatore/contratti";
		}
		redirect.addFlashAttribute("clienteTrovato", opt.get());
		
		//Cliente proprietario dell'immobile messo in vendita
		//Cliente clienteProprImmobile =   
		
		//Qui si deve fare che o prenota appuntamento oppure modifica contratto??
		
		//Immobili in trattativa
		List<Immobile> immobiliInTrattativa = this.immobileService.findImmobileByVisiteAperte(opt.get().getIdCliente());
		if((immobiliInTrattativa==null) || (immobiliInTrattativa.isEmpty())) {
			redirect.addFlashAttribute("messaggioImmobili", "Nessun immobile in trattativa");
			return "redirect:/operatore/contratti";
		}
		redirect.addFlashAttribute("contratti", this.contrattoService.findContrattoByVisitaAperta(opt.get().getIdCliente()));
		redirect.addFlashAttribute("immobiliInTrattativa", immobiliInTrattativa);
		
		return "redirect:/operatore/contratti";
	}
	
	@GetMapping("stipulaContratto")
	public String stipulaContratto(@RequestParam Long idCliente, Long idContratto, Long idImmobile, RedirectAttributes m, HttpSession s, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		//Poi passare alla jsp cliente immobile 
		s.setAttribute("immobile", this.immobileService.findById(idImmobile).get());
		s.setAttribute("cliente", this.cliServ.findById(idCliente).get());
		s.setAttribute("contratto", this.contrattoService.findById(idContratto).get());
	
		return "redirect:/operatore/stipula";
	}
	
	@GetMapping("/stipula")
	public String stipula (Model m, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		
		return "stipula";
	}
	
	@GetMapping("/stipulaAlt")
	public String sipulaAlt(@RequestParam String cfCliente, Long idImmobile, Long idTipoContr,
							Model m) {
		System.out.println("---DENTRO STIPULA ALT");
		System.out.println(cfCliente);
		System.out.println(idImmobile);
		System.out.println(idTipoContr);
		Optional<Cliente> opt = this.cliServ.findByCf(cfCliente);
		if(opt.isEmpty()) {
			System.out.println("cliente vuoto");
			return "redirect:/operatore/home";
		}
		
		Optional<Immobile> optI = this.immobileService.findById(idImmobile);
		if(optI.isEmpty()) {
			System.out.println("immobile vuoto");
			return "redirect:/operatore/home";
		}
		
		Optional<TipoContratto> optT = this.tipoContrattoService.findById(idTipoContr);
		if(optT.isEmpty()) {
			System.out.println("tipo vuoto");
			return "redirect:/operatore/home";
		}
		
		System.out.println("ARRIVATO QUI");
		
		Immobile i = optI.get();
		Cliente c = opt.get();
		TipoContratto t = optT.get();
		
		
		m.addAttribute("cliente", c);
		m.addAttribute("immobile", i);
		m.addAttribute("tipoContratto", t);
		
		return "StipulaAlternativo";
	}
	@PostMapping("/confermaContrattoAlt")
	public String confermaContrattoAlt(HttpSession session, @RequestParam LocalDate dataFine, @RequestParam Double percentualeConcordata, @RequestParam Integer importo, 
									   @RequestParam Long idCliente, @RequestParam Long idImmobile, @RequestParam Long idTipoContratto) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		
		Contratto c;
		Contratto contrPrec = (Contratto) session.getAttribute("contratto");

		Immobile i = this.immobileService.findById(idImmobile).get();
		TipoContratto tcPrec = this.tipoContrattoService.findById(idTipoContratto).get();
		TipoContratto tc;
		Cliente cl = this.cliServ.findById(idCliente).get();
		
		//Annullamento di tutte le visite relative all'immobile
		List<Appuntamento> app = this.appuntamentoServ.getAppuntamentiApertiByImmobile(i.getIdImmobile());
		app.forEach(a->{
			//Stato annullato
			StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("4")).get();
			a.setStatoAppuntamento(sa);
			this.appuntamentoServ.save(a);
		});
		
		//Chiusura visite del cliente
		List<Appuntamento> appCliente = this.appuntamentoServ.getAppuntamentoApertoByCliente(cl.getIdCliente());
		appCliente.forEach(appc->{
			StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("4")).get();
			appc.setStatoAppuntamento(sa);
			this.appuntamentoServ.save(appc);		
		});

		//Gestione tipoContratto
		if(tcPrec.getIdTipoContratto()==3) {
			//Vendita proprietario
			tc = this.tipoContrattoService.findById(4L).get();
		} else {
			//Affitto proprietario
			tc = this.tipoContrattoService.findById(3L).get();
		}
		
		//Inserire il tipo contratto in base al tipo contratto precedente
		try {
			//FATTO
			c = this.contrattoService.save(new Contratto(LocalDate.now(), importo, dataFine, percentualeConcordata,  new ArrayList<Fattura>(), new ArrayList<Offerta>(), 
														 tc, new ArrayList<Contrae>(), i,
														 new ArrayList<Collaborazione>(),
														 this.statoContrattoService.findById(1L)));
		}catch(Exception e) {
			e.printStackTrace();
			return "";
		}
		System.out.println("SIAMO IN CONTRAE saeee-----------------------------------");
		//Insert in contrae
		Contrae contrae = this.contraeService.save(new Contrae(c, cl));
		
		session.removeAttribute("cliente");
		session.removeAttribute("contratto");
		session.removeAttribute("immobile");
		
		return "redirect:/operatore/home";
	}
	
	@PostMapping("/confermaContratto")
	public String confermaContratto(HttpSession session, @RequestParam LocalDate dataFine, @RequestParam Double percentualeConcordata, @RequestParam Integer importo) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		
		Contratto c;
		Contratto contrPrec = (Contratto) session.getAttribute("contratto");

		Immobile i = (Immobile) session.getAttribute("immobile");
		TipoContratto tcPrec = contrPrec.getTipoContrattoC();
		TipoContratto tc;
		Cliente cl = (Cliente) session.getAttribute("cliente");
		
		//Annullamento di tutte le visite relative all'immobile
		List<Appuntamento> app = this.appuntamentoServ.getAppuntamentiApertiByImmobile(i.getIdImmobile());
		app.forEach(a->{
			//Stato annullato
			StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("4")).get();
			a.setStatoAppuntamento(sa);
			this.appuntamentoServ.save(a);
		});
		
		//Chiusura visite del cliente
		List<Appuntamento> appCliente = this.appuntamentoServ.getAppuntamentoApertoByCliente(cl.getIdCliente());
		appCliente.forEach(appc->{
			StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("4")).get();
			appc.setStatoAppuntamento(sa);
			this.appuntamentoServ.save(appc);		
		});

		//Gestione tipoContratto
		if(tcPrec.getIdTipoContratto()==1) {
			//Vendita proprietario
			tc = this.tipoContrattoService.findById(Long.parseLong("3")).get();
		} else if(tcPrec.getIdTipoContratto()==2) {
			//Affitto proprietario
			tc = this.tipoContrattoService.findById(Long.parseLong("4")).get();
		}else if(tcPrec.getIdTipoContratto()==5) {
			//Acquisto
			tc = this.tipoContrattoService.findById(Long.parseLong("7")).get();
			i.setOccupato(true);
			this.immobileService.saveImmobile(i);
			
		}else { //if(tcPrec.getIdTipoContratto()==6) {
			//Affitto conduttore
			tc = this.tipoContrattoService.findById(Long.parseLong("8")).get();
			i.setOccupato(true);
			this.immobileService.saveImmobile(i);
		}
		
		//Inserire il tipo contratto in base al tipo contratto precedente
		try {
			//FATTO
			c = this.contrattoService.save(new Contratto(LocalDate.now(), importo, dataFine, percentualeConcordata,  new ArrayList<Fattura>(), new ArrayList<Offerta>(), 
														 tc, new ArrayList<Contrae>(), i,
														 new ArrayList<Collaborazione>(),
														 this.statoContrattoService.findById(1L)));
		}catch(Exception e) {
			e.printStackTrace();
			return "";
		}
		System.out.println("SIAMO IN CONTRAE saeee-----------------------------------");
		//Insert in contrae
		Contrae contrae = this.contraeService.save(new Contrae(c, cl));
		
		session.removeAttribute("cliente");
		session.removeAttribute("contratto");
		session.removeAttribute("immobile");
		
		return "redirect:/operatore/home";
	}
	
	@GetMapping("/accetta/{idImmobile}")
	public String accettaOfferta(@PathVariable Long idImmobile) {
		//Offerte sull'immobile
		List<Offerta> offerte = this.offertaService.findOfferteByImmobile(idImmobile);
		
		return "accettaOfferta";
	}
	
	// ==== FATTURE ====
	
	@GetMapping("/fattura")
	public String homeFatt(HttpSession session, Model m){
	    Operatore o = (Operatore) session.getAttribute("operatore");

	    System.out.println("ok");
	    List<OffertaDTO> offerte = this.offertaService.offerteAccettateSenzaFattura();
	    m.addAttribute("clienti", this.cliServ.findAll());
	   
	    m.addAttribute("offerte", offerte);
	    return "fattureHome";
	}
	
	@PostMapping("/salvaFattura")
	public String salvaFattura(@RequestParam Long idContratto) {
		
		
		return "redirect:fattura";
	}
	
	@PostMapping("/ricercaClienteFattura")
	public String ricercaClienteFattura(@RequestParam String cfRicerca, HttpSession session, RedirectAttributes redirect) {
		Operatore o = (Operatore) session.getAttribute("operatore");

		Optional<Cliente> opt = this.cliServ.findByCf(cfRicerca);
		if(opt.isEmpty()) {
			redirect.addFlashAttribute("messaggioRicerca", "Cliente non trovato");
			return "redirect:fattura";
		}
		redirect.addFlashAttribute("clienteTrovato", opt.get());
		redirect.addFlashAttribute("offerteCliente", this.offertaService.findOfferteAccettateByProprietario(cfRicerca));
		return "redirect:fattura";
		
	}
	
}
