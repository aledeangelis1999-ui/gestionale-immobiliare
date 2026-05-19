package it.rf.gestagimm.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.dto.HomeOperatoreDTO;
import it.rf.gestagimm.dto.ListaImmobiliDTO;
import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Collaborazione;
import it.rf.gestagimm.model.Contiene;
import it.rf.gestagimm.model.Contrae;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.DestinazioneUso;
import it.rf.gestagimm.model.FasciaOraria;
import it.rf.gestagimm.model.Fattura;
import it.rf.gestagimm.model.Gestito;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Indirizzo;
import it.rf.gestagimm.model.Offerta;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.Pertinenza;
import it.rf.gestagimm.model.Slot;
import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.model.StatoContratto;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.repository.ImmobileRepository;
import it.rf.gestagimm.repository.SlotRepository;
import it.rf.gestagimm.repository.TipoContrattoRepository;
import it.rf.gestagimm.service.*;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/operatore/immobile")
public class ImmobileController {

    private final StatoOffertaService statoOffertaService;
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
	
    public ImmobileController (DestinazioneUsoService destinazioneUsoService, 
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
    					SlotService slotService, StatoContrattoService statoContrattoService, 
    					StatoOffertaService statoOffertaService) {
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
        this.statoOffertaService = statoOffertaService;
    }
    
    // ========== HOME IMMOBILE ==========
    @GetMapping("/home")
	public String home(Model m, HttpSession session) {
    	
  
    	
	    Operatore o = (Operatore) session.getAttribute("operatore");

		return "homeImmobile";
	}
    
    // ========== GESTIONE IMMOBILI ==========
    @GetMapping("/gestione")
    public String gestioneImmobili(Model m, HttpSession session) {
        Operatore o = (Operatore) session.getAttribute("operatore");

    	Cliente c = (Cliente) m.getAttribute("cliente");
    	List<Cliente> clienti = this.cliServ.findAll();
    	if(c == null) {
    		List<ListaImmobiliDTO> immobili = this.immobileService.findImmobiliLista();
    		immobili.removeIf(i->i.getIdImmobile()==1L);
    		m.addAttribute("listaImmobili", immobili);
    	}else {
    		List<ListaImmobiliDTO> immobili = this.immobileService.findDTOByCliente(c.getIdCliente());
    		immobili.removeIf(i->i.getIdImmobile()==1L);
    		m.addAttribute("listaImmobili", immobili);
    	}
    	m.addAttribute("clienti", clienti);
    	return "gestioneImmobili";
    }
    
    @GetMapping("/gestione/ricImmobiliPerProprietario")
    public String ricImmobiliPerProprietario(@RequestParam String cfCliente, RedirectAttributes r, HttpSession session) {
        Operatore o = (Operatore) session.getAttribute("operatore");

    	Optional<Cliente> opt = this.cliServ.findByCf(cfCliente);
    	if(opt.isEmpty()) {
    		r.addFlashAttribute("messaggioRicerca", "Cliente non trovato");
    	}else {
    		r.addFlashAttribute("cliente", opt.get());	
    	}
    	return "redirect:/operatore/immobile/gestione";
    }
    
    // ========== GESTIONE PERTINENZE ==========
    @GetMapping("/gestione/vaiPertinenze")
    public String vaiPertinenze(@RequestParam Long idImmobile, Model r, HttpSession session) {
        Operatore o = (Operatore) session.getAttribute("operatore");

    	List<Contiene> pertinenze = this.contieneServ.findContieneByImmobile(this.immobileService.findById(idImmobile).get());
    	r.addAttribute("pertinenzeImmobile", pertinenze);
    	List<Pertinenza> pert = this.pertinenzaServ.findAll();
    	r.addAttribute("pertinenze", pert);
    	r.addAttribute("immobile", this.immobileService.findById(idImmobile).get());
    	return "gestionePertinenze";
    }
    
    @PostMapping("/gestione/selezionaPertinenza")
	public String inserimentoPertinenza(@RequestParam String idPertinenza, String descrizione, String metriQuadri, String esterno, Long idImmobile, RedirectAttributes r, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");

		Immobile i = this.immobileService.findById(idImmobile).get();//(Immobile) session.getAttribute("immobile");
		Optional <Pertinenza> p = this.pertinenzaServ.findById(Long.parseLong(idPertinenza));
		if(p.isEmpty()) {
			return "";
		}
		try {
			//Insert in contiene
			Contiene c = this.contieneServ.saveContiene(new Contiene(
					Double.parseDouble(metriQuadri),
					Boolean.parseBoolean(esterno),
					true,
					descrizione,
					i,
					p.get()
					));		
		}catch(Exception e) {
			e.printStackTrace();
		}
		r.addAttribute("idImmobile", i.getIdImmobile());
		return "redirect:/operatore/immobile/gestione/vaiPertinenze";
	}
    
    // ========== LISTA IMMOBILI E RICERCA ==========
    @GetMapping("visPert")
    public String visualizzaPertinenze(@RequestParam Long idImmobile, RedirectAttributes r, HttpSession session) {
        Operatore o = (Operatore) session.getAttribute("operatore");

    	List<Contiene> pertinenze = this.contieneServ.findContieneByImmobile(this.immobileService.findById(idImmobile).get());
    	r.addFlashAttribute("pertinenze", pertinenze);
    	return "redirect:lista";
    }
    
    @GetMapping("/filtriRicerca")
	public String ricercaFiltri(@RequestParam String nVani, String metriQuadri, String tipoAnnuncio, String comune,
								@RequestParam(required = false) List<Long> listaPertinenze, RedirectAttributes r, Model m,
								HttpSession session) {
				    Operatore o = (Operatore) session.getAttribute("operatore");

		if(comune.isBlank()) {
			r.addFlashAttribute("messaggioComune", "Inserire comune");
			return"redirect:/operatore/immobile/ricerca";
		}
		
		//Controllo comune
		List<String> nomiComuni = this.indirizzoService.findComuniVendita();
		nomiComuni.forEach(n->System.out.println(n));
		System.out.println("------");
		if(!nomiComuni.contains(comune)) {
			r.addFlashAttribute("messaggioComune", "Comune non trovato");
			return"redirect:/operatore/immobile/ricerca";
		}
		
		List<ListaImmobiliDTO> immobiliTrovati;
		//In base alla scelta o meno di pertinenze
		if(listaPertinenze==null) {
			if(tipoAnnuncio.equals("acquisto")) {
				immobiliTrovati = this.immobileService.findDTOComuneByTipoContrattoNvaniMqNomeComune(Long.parseLong("3"), Integer.parseInt(nVani), 
						Integer.parseInt(metriQuadri), comune);
			}else {
				System.out.println(tipoAnnuncio);
				immobiliTrovati = this.immobileService.findDTOComuneByTipoContrattoNvaniMqNomeComune(Long.parseLong("4"), Integer.parseInt(nVani), 
						Integer.parseInt(metriQuadri), comune);
			}
		}else {
			//In base al contratto
			if(tipoAnnuncio.equals("affitto")) {
				immobiliTrovati = this.immobileService.findDTOComuneByTipoContrattoNvaniMqNomeComunePertinenza(Long.parseLong("3"), Integer.parseInt(nVani), 
																											Integer.parseInt(metriQuadri), comune, 
																											listaPertinenze, listaPertinenze.size());
			}else {
				immobiliTrovati = this.immobileService.findDTOComuneByTipoContrattoNvaniMqNomeComunePertinenza(Long.parseLong("4"), Integer.parseInt(nVani), 
																											Integer.parseInt(metriQuadri), comune, 
																											listaPertinenze, listaPertinenze.size());
			}
		}
		if(immobiliTrovati.isEmpty()) {
			r.addFlashAttribute("messaggioRicerca", "Nessun immobile trovato per i filtri selezionati");
			return"redirect:/operatore/immobile/ricerca";
		}
		
		session.setAttribute("immobiliTrovati", immobiliTrovati);
		
		return "redirect:/operatore/immobile/lista";
	}
	
	@GetMapping("/lista")
	public String listaImmobili(Model m, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		
		return "listaImmobili";
	}
	
	@GetMapping("/ricerca")
	public String ricerca(Model m, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");

		
		List<Pertinenza> pertinenze = this.pertinenzaServ.findAll();
		List<String> nomiComuni = this.indirizzoService.findComuniVendita();
		m.addAttribute("pertinenze", pertinenze);
		m.addAttribute("nomiComuni", nomiComuni);
		return "ricercaAnnuncio";
	}
    
    // ========== CONSULENZA ==========
    //@GetMapping("/consulenza")
    
// ========== APPUNTAMENTO IMMOBILE (GESTIONE) ==========
    @GetMapping("/gestione/vaiAppuntamento")
    public String vaiAppuntamento(@RequestParam Long idImmobile, Model m, HttpSession session) {
        Operatore o = (Operatore) session.getAttribute("operatore");

    	Immobile i = this.immobileService.findById(idImmobile).get();
    	m.addAttribute("immobile", i);
    	System.out.println(i.getIdImmobile());
    	
    	Cliente c = this.cliServ.findProprietarioImmobile(idImmobile);
    	System.out.println("oooooooooooooooooo.....--------------");
    	m.addAttribute("cliente", c);
    	if(m.containsAttribute("disp")) {
        	List<FasciaOraria> disp = (List<FasciaOraria>)m.getAttribute("disp");
        	m.addAttribute("disp", disp);
        	m.addAttribute("selezionato", true);
    	}
    	if(m.containsAttribute("appuntamenti")) {
    		List<HomeOperatoreDTO> appuntamenti = (List<HomeOperatoreDTO>) m.getAttribute("appuntamenti");
    		m.addAttribute("appuntamenti");
    	}
    	List<TipoContratto> tipiContratto = this.tipoContrattoService.findAll();
    	tipiContratto.removeIf(p->p.getIdTipoContratto()!=1L && p.getIdTipoContratto()!=2L);
    	m.addAttribute("tipiContratto", tipiContratto);
    	
    	
    	System.out.println("SIAMO DENTRO IL METODO ");
    	return "appuntamentoImmobile";
    }

	@GetMapping("/gestione/vaiAppuntamento/selData")
	public String selData(@RequestParam LocalDate data, Long idCliente, Long idImmobile, HttpSession session, RedirectAttributes r) {
		//Qui settare appuntamento nella sede;
		System.out.println("-------------");
		System.out.println("---DENTRO SEL DAta");
		//L'immobile 1 Ã¨ l'agenzia
		Immobile i = this.immobileService.findById(idImmobile).get();
		
		
		Operatore o = (Operatore) session.getAttribute("operatore");
		List<FasciaOraria> disp = this.appuntamentoService.getDisponiblitaByImmobile(idCliente, data, i.getIdImmobile());
		System.out.println("---------------------------------");
		System.out.println(disp.size());
		r.addFlashAttribute("disp",disp);
		List<HomeOperatoreDTO> appuntamenti = this.appuntamentoService.getAppuntamentiOdierni(o, data);
		r.addFlashAttribute("appuntamenti",appuntamenti);
		Cliente c = this.cliServ.findById(idCliente).get();
		r.addFlashAttribute("cliente", c);
		r.addFlashAttribute("data", data);
		r.addAttribute("idImmobile", i.getIdImmobile());
		return "redirect:/operatore/immobile/gestione/vaiAppuntamento";
	}
	
	@PostMapping("/gestione/vaiAppuntamento/selOrario")
	public String selOrario(@RequestParam LocalTime orario, Long idTipoContratto, Integer durata, LocalDate data, Long idImmobile,Long idCliente, RedirectAttributes r,
							HttpSession session) {
		LocalTime oraFine = orario.plusMinutes(durata);
		System.out.println("--+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-++-+-+-+-+-+-+-+");
		
		Boolean occupato = this.appuntamentoService.isOccupato(data, orario, oraFine);
		Operatore o = (Operatore) session.getAttribute("operatore");
		if(occupato) {
			r.addFlashAttribute("messaggioOra", "Orario non disponibile");
			
		}else {
			
			//Salvataggio dell'appuntamento
			
			//Tipo contratto 9 Ã¨ appuntamento generico
			
			
			
	    	Immobile i = this.immobileService.findById(idImmobile).get();
	    	r.addFlashAttribute("idImmobile", i.getIdImmobile());
	    	Cliente c = this.cliServ.findById(idCliente).get();
	    	TipoContratto tc = this.tipoContrattoService.findById(idTipoContratto).get();
	    	
	    	System.out.println("-----------------------------------");
	    	System.out.println("TIPO CONTRATTO: ");
	    	System.out.println(tc.getIdTipoContratto());
	    	
	    	//FATTO
	    	StatoContratto st = this.statoContrattoService.findById(1L);
	    	Contratto contr = this.contrattoService.save(new Contratto(
	    			LocalDate.now(),
	    			null,
	    			null,
	    			new ArrayList<Fattura>(),
	    			new ArrayList<Offerta>(),
	    			tc,
	    			new ArrayList<Contrae>(),
	    			i,
	    			new ArrayList<Collaborazione>(),
	    			st
	    			));
	    	System.out.println("ID CONTRATTO: "+contr.getIdContratto());
	    	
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
	    	
	    	//Chiusure di tutte le visite aperte sull'immobile del cliente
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
		r.addAttribute("idImmobile", i.getIdImmobile());
		
		return "redirect:/operatore/immobile/gestione/vaiAppuntamento";
	}
    
    // ========== VENDITA - CLIENTE ==========
    
    
	
	
	
    // ========== CONSULENZA ==========
    @GetMapping("/consulenza")
	public String consulenza(HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		return "consulenza";
    }
    
    
    @GetMapping("/consulenza/censimento")
    public String censimentoVero(Model m, HttpSession session) {
        Operatore o = (Operatore) session.getAttribute("operatore");

	    List<Cliente> clienti =	this.cliServ.findAll();
	    m.addAttribute("clienti", clienti);
		List<DestinazioneUso> detinazioni = destinazioneUsoService.findAll();
		m.addAttribute("destinazioni", detinazioni);

		//Pertinenze immobile
		Immobile i = (Immobile) session.getAttribute("immobile");
		if(!m.containsAttribute("cliente")) {
			Cliente c = (Cliente) session.getAttribute("cliente");
			m.addAttribute("cliente", c);
			session.removeAttribute("cliente");
		}
		
		
		m.addAttribute("immobile", i);
		session.removeAttribute("immobile");
		
	    return "censimento";
    }
    
    @GetMapping("/consulenza/censimento/selCliente")
    public String selCliente(@RequestParam Long idCliente, RedirectAttributes r, HttpSession session) {
        Operatore o = (Operatore) session.getAttribute("operatore");

    	Cliente c = this.cliServ.findById(idCliente).get();
    	r.addFlashAttribute("cliente", c);
    	//List<TipoContratto> tipiContratto = this.tipoContrattoService.findAll();
    	//rimozione dei tipiContratto non per proprietari
    	//tipiContratto.removeIf(tc -> tc.getFormatTipoContr().getIdFormat() != 1L);
    	List<DestinazioneUso> dest = this.destinazioneUsoService.findAll();
    	r.addFlashAttribute("destinazioni", dest);
    	//tipiContratto.forEach(tc->System.out.println(tc.getNomeTipoContratto()));
    	//r.addFlashAttribute("tipiContratto", tipiContratto);
    	r.addFlashAttribute("cliTrov", c);
    	return "redirect:/operatore/immobile/consulenza/censimento";
    }
    
    
    
    
    
    
    // ========== CENSIMENTO IMMOBILE ==========
    @GetMapping("/censimento")
	public String censimentoImmobile(Model m, HttpSession session){
	    Operatore o = (Operatore) session.getAttribute("operatore");


    	System.out.println("--------------------");
    	List<Pertinenza> pertinenze = pertinenzaServ.findAll();
		List<DestinazioneUso> detinazioni = destinazioneUsoService.findAll();
		m.addAttribute("pertinenze", pertinenze);
		m.addAttribute("destinazioni", detinazioni);

		//Pertinenze immobile
		Immobile i = (Immobile) session.getAttribute("immobile");
		Cliente c = (Cliente) session.getAttribute("cliente");
		System.out.println("oioioioioioioioioioioioioio");
		System.out.println(c.getCfCliente());
		
		m.addAttribute("immobile", i);
		m.addAttribute("cliente", c);
		
		session.removeAttribute("immobile");
		session.removeAttribute("cliente");
		
		if(i!=null) {
			List<Contiene> pertinenzeImmobile = this.contieneServ.findContieneByImmobile(i);
			m.addAttribute("pertinenzeImmobile", pertinenzeImmobile);
		}
		return "censimentoImmobile";
	}
   
    @PostMapping("/consulenza/censimentoImmobile")
	public String confImm2(@RequestParam 	Long idCliente,
										String descrizioneImmobile, String idPertinenza, 
										String idDestinazione, String idIndirizzo, 
										String mqImmobile, String nVani, 
										String nBagni, String foglio, 
										String subalterno, String particella, 
										String pianoImmobile, String regione,
										String comune, String provincia,
										Integer cap,  Integer civico,
										String via, HttpSession session,
										RedirectAttributes r) {
		Operatore o = (Operatore) session.getAttribute("operatore");
    	//Tipo contratto inserimento immobile
		Cliente temp = this.cliServ.findById(idCliente).get();
    	TipoContratto tc = this.tipoContrattoService.findById(10L).get();
    	r.addFlashAttribute("cliente", temp);
    	r.addFlashAttribute("cliTrov", temp);
		//Destinazione uso
		Optional<DestinazioneUso> destUso = this.destinazioneUsoService.findById(Long.parseLong(idDestinazione));
		if(destUso.isEmpty()) {
			return "";
		}
		Indirizzo ind;
		try {
			ind = this.indirizzoService.save(new Indirizzo(
					via, regione, civico, cap, comune,
					provincia, null
					));
		}catch(Exception e) {
			r.addFlashAttribute("errore","Dati inseriti non validi");
			return "redirect:censimento";
		}

		
		
		Immobile i;
		try {
			//Insert immobile
			i = this.immobileService.saveImmobile(new Immobile(
					descrizioneImmobile,
					Integer.parseInt(foglio),
					Integer.parseInt(particella),
					Integer.parseInt(subalterno),
					Integer.parseInt(nVani),
					Integer.parseInt(nBagni),
					Integer.parseInt(pianoImmobile),
					Double.parseDouble(mqImmobile),
					new ArrayList<Contratto> (),
					destUso.get(),
					new ArrayList<Contiene>(),
					ind,
					false
					));
			session.setAttribute("immobile", i);
			//Il salvataggio nel try Ã¨ solo per non far arrabbiare il compilatore
			//session.setAttribute("immobile", i);
			//FATTO
			StatoContratto st = this.statoContrattoService.findById(1L);
	    	Contratto contr = this.contrattoService.save(new Contratto(
	    			LocalDate.now(),
	    			null,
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
	    	Contrae contrae = this.contraeService.save(new Contrae(contr, this.cliServ.findById(idCliente).get()));
	    	
	    	System.out.println("-----------------SIAMO NEL CENSIMENTO");
	    	System.out.println("L'ID DEL CLIENTE E "+idCliente);
	    	System.out.println("IL CLIENTE A CUI VIENE ASSOCIATO IL CONTRATTO"+contr.getIdContratto());
	    	System.out.println("E': "+this.cliServ.findById(idCliente).get().getCfCliente());
	    	//ATTENZIONE!!!!
	    	//N.B Ã¨ sbagliato:
	    	//Mi dovrei prendere l'ultimo appuntamento aperto del cliente
	    	Optional<Appuntamento> ap = this.appuntamentoService.getUltimoAppuntamentoAperto(idCliente);
	    	Appuntamento a;
	    	if(ap.isPresent()) {
	    		a = ap.get();
	    	}else {
		    	a = this.appuntamentoService.save(new Appuntamento(
		    			LocalDate.now(),
		    			LocalTime.now(),
		    			null,
		    			null,
		    			new ArrayList<Gestito>(),
		    			this.statoAppuntamentoService.findById(3L).get()
		    			));
	    	}

	    	
	    	//L'appuntamento giÃ  ce lo abbiamo in verita
	    	
	    	//Gestito
	    	Gestito g = this.gestitoService.save(new Gestito(LocalDate.now(), o, a, contr));
			
		}catch(DataIntegrityViolationException e) {
			r.addFlashAttribute("errore","Foglio, subalterno e particella giÃ  presenti");
			return "redirect:censimento";
			
		}catch(Exception e) {
			e.printStackTrace();
			r.addFlashAttribute("errore","Dati inseriti non validi");
			return "redirect:censimento";
		}
		Cliente c = this.cliServ.findById(idCliente).get();
    	List<Appuntamento> appuntamenti = this.appuntamentoService.getAppuntamentoApertoByCliente(c.getIdCliente());
    	appuntamenti.forEach(app->{
    		//Stato annullato
    		StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("4")).get();
    		app.setStatoAppuntamento(sa);
    		this.appuntamentoService.save(app);
    	});
		
    	//Posso rimandare alla jsp che giÃ  ho
    	//Devo capire quale Ã¨
    	session.setAttribute("cliente", c);
    	System.out.println("----------------------------------------------------");
    	System.out.println("SIAMO QUI LO ABBIAMO FATTO");
    	
		return"redirect:/operatore/immobile/consulenza/censimento";
	}
    
    
    
    
    
    
    // ========== APPUNTAMENTO IMMOBILE (GESTIONE) ==========
	public String confImm(@RequestParam 	Long idCliente,
											String descrizioneImmobile, String idPertinenza, 
											String idDestinazione, String idIndirizzo, 
											String mqImmobile, String nVani, 
											String nBagni, String foglio, 
											String subalterno, String particella, 
											String pianoImmobile, HttpSession session,
											RedirectAttributes r) {
		Operatore o = (Operatore) session.getAttribute("operatore");
    	//Tipo contratto inserimento immobile
    	TipoContratto tc = this.tipoContrattoService.findById(10L).get();
    	
		//Destinazione uso
		Optional<DestinazioneUso> destUso = this.destinazioneUsoService.findById(Long.parseLong(idDestinazione));
		if(destUso.isEmpty()) {
			return "";
		}
		Immobile i;
		try {
			//Insert immobile
			i = this.immobileService.saveImmobile(new Immobile(
					descrizioneImmobile,
					Integer.parseInt(foglio),
					Integer.parseInt(particella),
					Integer.parseInt(subalterno),
					Integer.parseInt(nVani),
					Integer.parseInt(nBagni),
					Integer.parseInt(pianoImmobile),
					Double.parseDouble(mqImmobile),
					new ArrayList<Contratto> (),
					destUso.get(),
					new ArrayList<Contiene>(),
					indirizzoService.findById(Long.parseLong("1")).get(),
					false
					));
			r.addFlashAttribute("immobile", i);
			//Il salvataggio nel try Ã¨ solo per non far arrabbiare il compilatore
			session.setAttribute("immobile", i);
			//FATTO
			StatoContratto st = this.statoContrattoService.findById(1L);
	    	Contratto contr = this.contrattoService.save(new Contratto(
	    			LocalDate.now(),
	    			null,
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
	    	Contrae contrae = this.contraeService.save(new Contrae(contr, this.cliServ.findById(idCliente).get()));
	    	
	    	System.out.println("-----------------SIAMO NEL CENSIMENTO");
	    	System.out.println("L'ID DEL CLIENTE E "+idCliente);
	    	System.out.println("IL CLIENTE A CUI VIENE ASSOCIATO IL CONTRATTO"+contr.getIdContratto());
	    	System.out.println("E': "+this.cliServ.findById(idCliente).get().getCfCliente());
	    	//ATTENZIONE!!!!
	    	//N.B Ã¨ sbagliato:
	    	//Mi dovrei prendere l'ultimo appuntamento aperto del cliente
	    	Optional<Appuntamento> ap = this.appuntamentoService.getUltimoAppuntamentoAperto(idCliente);
	    	Appuntamento a;
	    	if(ap.isPresent()) {
	    		a = ap.get();
	    	}else {
		    	a = this.appuntamentoService.save(new Appuntamento(
		    			LocalDate.now(),
		    			LocalTime.now(),
		    			null,
		    			null,
		    			new ArrayList<Gestito>(),
		    			this.statoAppuntamentoService.findById(3L).get()
		    			));
	    	}

	    	
	    	//L'appuntamento giÃ  ce lo abbiamo in verita
	    	
	    	//Gestito
	    	Gestito g = this.gestitoService.save(new Gestito(LocalDate.now(), o, a, contr));
			
		}catch(DataIntegrityViolationException e) {
			e.printStackTrace();
		}catch(Exception e) {
			e.printStackTrace();
		}
		Cliente c = this.cliServ.findById(idCliente).get();
    	List<Appuntamento> appuntamenti = this.appuntamentoService.getAppuntamentoApertoByCliente(c.getIdCliente());
    	appuntamenti.forEach(app->{
    		//Stato annullato
    		StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("4")).get();
    		app.setStatoAppuntamento(sa);
    		this.appuntamentoService.save(app);
    	});
		
		return"redirect:consulenza/censimento";
	}
    
    
	
	
// ========== VENDITA - CLIENTE ==========
    @GetMapping("/vendita/cliente")
    public String clienteVendita(Model m, HttpSession session) {
        Operatore o = (Operatore) session.getAttribute("operatore");


    	Cliente c = (Cliente) m.getAttribute("cliente");
    	m.addAttribute("cliente", c);
    	return "inserimentoClienteVenditaImmobile";
    }
    
    @PostMapping("/vendita/inserimentoCliente")
	public String inserimentoCliente(@ModelAttribute Cliente c, RedirectAttributes redirect, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Cliente cl;
		
		try {
			cl = this.cliServ.salvaCliente(c);
		}catch(DataIntegrityViolationException e){
			redirect.addFlashAttribute("messaggio", "Codice fiscale o user esistente");
			return "redirect:/operatore/immobile/vendita/cliente";
		}
		
		redirect.addFlashAttribute("messaggio","Utente inserito con successo");
		redirect.addFlashAttribute("cliente",cl);
		return "redirect:/operatore/immobile/vendita/cliente";
	}
    
    @GetMapping("/vendita/ricercaCliente")
	public String ricerca(@RequestParam String cfRicerca, RedirectAttributes redirect, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Optional<Cliente> opt = this.cliServ.findByCf(cfRicerca);
		if(opt.isEmpty()) {
			redirect.addFlashAttribute("messaggioRicerca", "Cliente non trovato");
			return "redirect:/operatore/immobile/vendita/cliente";
		}
		System.out.println("Ha trovato");
		redirect.addFlashAttribute("cliente", opt.get());
		return "redirect:/operatore/immobile/vendita/cliente";
	}
	
	@GetMapping("/vendita/conferma")
	public String confermaCliente(HttpSession session, Model m, @RequestParam String idCliente) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
		System.out.println("DENTRO");
		Cliente c  = this.cliServ.findById(Long.parseLong(idCliente)).get();
		session.setAttribute("clienteVendita",c);
		return "redirect:/operatore/immobile/censimento";
	}
    
    // ========== VENDITA - APPUNTAMENTO ==========
    @PostMapping("/vendita/selezionaData")
	public String selezionaData(@RequestParam LocalDate date, HttpSession session, RedirectAttributes m) {
		System.out.println("----------------------------------------");
		System.out.println("DATA");
		System.out.println(date);
	    Immobile i = (Immobile) session.getAttribute("immobile");
	    Operatore o = (Operatore) session.getAttribute("operatore");
	    //List<FasciaOraria> disponibilita = this.appuntamentoService.getDisponiblitaByImmobile(o.getIdOperatore(), date, i.getIdImmobile());
	    //List<Slot> slot = this.slotService.findAll();
	    List<Appuntamento> appuntamenti = this.appuntamentoService.findByData(date);
	    //m.addFlashAttribute("slot", slot);
		ArrayList<HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>>>  dispon = appuntamentoService
				.calcolaIntervalliAndDisponibilita(appuntamentoService
						.getDisponiblitaByImmobile(o.getIdOperatore(), LocalDate.now(), Long.parseLong("1")));
		//Qui ho completato di settare le disponibilita
		//Stampa
		dispon.forEach(t -> t.forEach((k, u) ->{
			//Intervallo
			k.forEach(j->System.out.println(" INTERVALLO: "+j.getOrario()));
			
			//Orari disponibili
			u.forEach(f -> System.out.println(" ORARI DISPONIBILI: "+f.getOrario()));
		}));
		
		m.addFlashAttribute("dispon", dispon);
		m.addFlashAttribute("appuntamenti", appuntamenti);
	    m.addFlashAttribute("date", date);
	    return "redirect:/operatore/immobile/vendita/appuntamento";
	}
    
    @PostMapping("/vendita/selezionaOra")
    public String conferma(@RequestParam LocalDate date, LocalTime oraInizio, String noteAppuntamento, HttpSession session, Integer durata, RedirectAttributes r) {
    	
    	Immobile i = (Immobile) session.getAttribute("immobile");
    	Cliente c = (Cliente) session.getAttribute("clienteVendita");
    	
     	//Chiudi gli appuntamenti precedenti dove l'id stato Ã¨ 1
    	
    	
    	 LocalTime oraFine = this.appuntamentoService.calcolaOraFine(oraInizio, durata);
    	//Siccome Ã¨ cambiata la gestione dobbiamo fare il controllo sulla data a priori
    	if(this.appuntamentoService.isOccupato(date, oraInizio, oraFine)){
    		r.addFlashAttribute("messaggioDisponibilita", "Non disponibile");
    		return "redirect:/operatore/immobile/vendita/appuntamento";
    	}
    	
    	StatoAppuntamento stat = this.statoAppuntamentoService.findById(3L).get();
    	List<Appuntamento> prec = this.appuntamentoService.getAppuntamentoApertoByCliente(c.getIdCliente());
    	prec.forEach(a->a.setStatoAppuntamento(stat));
    	prec.forEach(a->this.appuntamentoService.save(a));
    	
    	//Qui inseriamo la data del contratto, o meglio facciamo l'insert in contratto relativo a 
    	//cliente
    	//immobile
    	//con la data
    	
    	//FATTO
    	StatoContratto st = this.statoContrattoService.findById(1L);
    	Contratto contr = this.contrattoService.save(new Contratto(
    			LocalDate.now(),
    			null,
    			null,
    			new ArrayList<Fattura>(),
    			new ArrayList<Offerta>(),
    			this.tipoContrattoService.findById(Long.parseLong("1")).get(),
    			new ArrayList<Contrae>(),
    			i,
    			new ArrayList<Collaborazione>(),
    			st
    			));
    	
    	//Insert in contrae
    	Contrae contrae = this.contraeService.save(new Contrae(contr, c));
    	
    	//Poi infine insert in gestito e appuntamento
    	
    	//Appuntamento
    	
    	//Per assegnargli ora fine devi fare un calcolo
    	//LocalTime oraFine = this.appuntamentoService.calcolaOraFine(oraInizio, durata);
    	
    	Appuntamento a = this.appuntamentoService.save(new Appuntamento(
    			date,
    			oraInizio,
    			oraFine,
    			noteAppuntamento,
    			new ArrayList<Gestito>(),
    			this.statoAppuntamentoService.findById(Long.parseLong("1")).get()
    			));
    	
    	//Gestito
    	Operatore o = (Operatore) session.getAttribute("operatore");
    	
   
    	
    	Gestito g = this.gestitoService.save(new Gestito(date, o, a, contr));
    	return "redirect:/operatore/home";
    }
    
    @GetMapping("/vendita/appuntamento")
    public String appuntamentoSupervisioneVendita(HttpSession session, Model m) {
		//Cliente
    	System.out.println("--------------------------------------------");
		Cliente cl = (Cliente) session.getAttribute("clienteVendita");
		System.out.println(cl.getCfCliente());
		//List<FasciaOraria> disponbilita = (List<FasciaOraria>) m.getAttribute("disponibilita");
		//List<FasciaOraria>
    	/*LocalTime ora = LocalTime.of(9, 0, 0);
		for(int i = 0; i<32; i++) {
			//f.add(new FasciaOraria(ora, false));
			ora = ora.plusMinutes(15);
		}*/
		
    	//List<Slot> slot = this.slotService.findAll();
    	//System.out.println(slot.size());
    	//m.addAttribute("slot", slot);
		//return "appuntamentoClienteVenditaSupervisione";
		Operatore o = (Operatore) session.getAttribute("operatore");
		//Immobile i = immobileService.findById(Long.parseLong("1")).get();
		//ArrayList<HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>>>  dispon = appuntamentoService
		//		.calcolaIntervalliAndDisponibilita(appuntamentoService
		//				.getDisponiblitaByImmobile(o.getIdOperatore(), LocalDate.now(), Long.parseLong("1")));
		//m.addAttribute("dispon", dispon);
    	return "testAppuntamento";
    }
    
    // ========== ACQUIRENTE - CLIENTE ==========
	
	@GetMapping("/prenotaAppuntamento")
	public String prenotaAppuntamento(@RequestParam Long idImmobile, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		
		Immobile i = this.immobileService.findById(idImmobile).get();
		session.setAttribute("immobileAppuntamento", i);
		
		//Sarebbe buono anche salvarsi il contratto
		Contratto c = this.contrattoService.findContrattoVenditaApertoByImmobile(idImmobile);
		session.setAttribute("contratto", c);
		
		//Registrazione del cliente
		return"redirect:/operatore/immobile/acquisto/cliente";
		
	}
	
	@GetMapping("/acquisto/cliente")
	public String censimentoAcquirenteCliente(Model m, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		return "registrazione";
	}
	
	@PostMapping("/acquisto/inserimentoClienteAcquirente")
	public String registrazioneClienteString(@ModelAttribute Cliente c , RedirectAttributes redirect, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		Cliente cl;
		try {
			cl = this.cliServ.salvaCliente(c);
		}catch(DataIntegrityViolationException e){
			redirect.addFlashAttribute("messaggio", "Codice fiscale o user esistente");
			return "redirect:/operatore/immobile/vendita/cliente";
		}
		
		redirect.addFlashAttribute("messaggio","Utente inserito con successo");
		redirect.addFlashAttribute("cliente",cl);
		
		return "registrazione";
	}
	
	@GetMapping("/acquisto/ricercaClienteAcquirente")
	public String ricercaClienteAcquirente(@RequestParam String cfRicerca, RedirectAttributes redirect, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		
			Optional<Cliente> opt = this.cliServ.findByCf(cfRicerca);
			if(opt.isEmpty()) {
				redirect.addFlashAttribute("messaggioRicerca", "Cliente non trovato");
				return "redirect:/operatore/immobile/acquisto/cliente";
			}
			
			Immobile i = (Immobile) session.getAttribute("immobileAppuntamento");
			System.out.println("---------------"+i.getIdImmobile());
			try{
			Cliente proprietario = this.cliServ.findProprietarioImmobile(i.getIdImmobile());
			if(proprietario.getIdCliente()==opt.get().getIdCliente()) {
				redirect.addFlashAttribute("messaggioRicerca", "Il cliente selezionato Ã¨ il proprietario dell'immobile");
				return "redirect:/operatore/immobile/acquisto/cliente";
			}
			
			session.setAttribute("clienteVendita", opt.get());
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		//Controllo che il cliente non sia il proprietario stesso dell'immobile
			
		return "redirect:/operatore/immobile/appuntamento";
	}

	@GetMapping("/acquisto/confermaCliente")
	public String confermaClienteCliente(HttpSession session, Model m, @RequestParam String idCliente) {
	    Operatore o = (Operatore) session.getAttribute("operatore");

		Cliente c  = this.cliServ.findById(Long.parseLong(idCliente)).get();
		session.setAttribute("clienteVendita",c);
		return "redirect:/operatore/immobile/appuntamento";
	}
	
	//Una volta giunti qui bisogna effettivamente prenotare l'appuntamento per il cliente selezionato
	
	@GetMapping("/appuntamento")
	public String appuntamento(Model m, HttpSession session) {
	    Operatore o = (Operatore) session.getAttribute("operatore");


		return "confermaAppuntamentoAcquirente";
	}
	
	//Selezione della data
	//Conferma dell'orario
	@PostMapping("/confermaDataAcquirente")
	public String confermaData(@RequestParam LocalDate date, LocalTime oraInizio, Integer durata,  String noteAppuntamento, HttpSession session, LocalTime dataFine,
							   RedirectAttributes r) {
    	Immobile i = (Immobile) session.getAttribute("immobileAppuntamento");
    	Cliente c = (Cliente) session.getAttribute("clienteVendita");
    	
    	//Chiusura eventuali visite aperte
    	/*List<Appuntamento> app = this.appuntamentoService.getAppuntamentoApertoByCliente(c.getIdCliente());
    	app.forEach(a->{
    		StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("3")).get();
    		a.setStatoAppuntamento(sa);
    		this.appuntamentoService.save(a);
    	});*/
    	
    	//Qui inseriamo la data del contratto, o meglio facciamo l'insert in contratto relativo a 
    	//cliente
    	//immobile
    	//con la data
    	LocalTime oraFine = oraInizio.plusMinutes(durata);
    	if(this.appuntamentoService.isOccupato(date, oraInizio, oraFine)) {
    		r.addFlashAttribute("messOra", "Orario non disponibile");
    		return "redirect:/operatore/immobile/appuntamento";
    	}
    	//In base al tipo di contratto dell'immobile dobbiamo smistare il tipo da inserire nel contratto
    	
    	TipoContratto tc;
    	Contratto contrattoImmobile = (Contratto) session.getAttribute("contratto");
    	
    	if(contrattoImmobile.getTipoContrattoC().getIdTipoContratto()==3) {
    		//Vendita
    		tc = this.tipoContrattoService.findById(5L).get();
    		
    	}else {
    		//Affitto
    		tc = this.tipoContrattoService.findById(6L).get();
    	}
    	//FATTO
    	StatoContratto st = this.statoContrattoService.findById(1L);
    	Contratto contr = this.contrattoService.save(new Contratto(
    			LocalDate.now(),
    			null,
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
    			date,
    			oraInizio,
    			oraFine,
    			noteAppuntamento,
    			new ArrayList<Gestito>(),
    			this.statoAppuntamentoService.findById(Long.parseLong("1")).get()
    			));
    	
    	//Gestito
    	Operatore o = (Operatore) session.getAttribute("operatore");
    	
    	//Chiusure di tutte le visite aperte sull'immobile
    	
    	//Deve essere di tutte le visite aperte
    	List<Appuntamento> appuntamenti = this.appuntamentoService.getAppuntamentoApertoByCliente(c.getIdCliente());
    	System.out.println("-------QUI SIAMO NELLA CHIUSURA DELL'APPUNTAMENTO--------");
    	System.out.println("DIMENSIONE LISTA(DOVREBBE ESSERE UNO): "+appuntamenti.size());
    	appuntamenti.forEach(app->{
    		//Stato annullato
    		StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("4")).get();
    		app.setStatoAppuntamento(sa);
    		this.appuntamentoService.save(app);
    	});
    	
    	Gestito g = this.gestitoService.save(new Gestito(date, o, a, contr));
		session.removeAttribute("cliente");
		session.removeAttribute("contratto");
		session.removeAttribute("immobile");
		return "redirect:/operatore/home";
	}
	@PostMapping("/selezionaDataAcquirente")
	public String selezionaDataAcquirente(@RequestParam LocalDate date, HttpSession session, RedirectAttributes m) {
		Operatore o = (Operatore) session.getAttribute("operatore");
		Immobile i = (Immobile) session.getAttribute("immobileAppuntamento");
		List<Appuntamento> app = this.appuntamentoService.findByDataAndImmobile(date, i);
		m.addFlashAttribute("app", app);
	    List<FasciaOraria> disponibilita = this.appuntamentoService.getDisponiblitaByImmobile(o.getIdOperatore(), date, i.getIdImmobile());
	    m.addFlashAttribute("disponibilita", disponibilita);    
		m.addFlashAttribute("date", date);
		return "redirect:/operatore/immobile/appuntamento";
	}
	
	// ========== TEST ==========
	@GetMapping("/test/appuntamento")
	public String testAppuntamento(HttpSession session, Model m) {
		Operatore o = (Operatore) session.getAttribute("operatore");
		//Immobile i = immobileService.findById(Long.parseLong("1")).get();
		ArrayList<HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>>>  dispon = appuntamentoService
				.calcolaIntervalliAndDisponibilita(appuntamentoService
						.getDisponiblitaByImmobile(o.getIdOperatore(), LocalDate.now(), Long.parseLong("1")));
		
		m.addAttribute("dispon", dispon);
		return "testAppuntamento";
	}
	
	@PostMapping("prenotalo")
	public String testPrenota(@RequestParam LocalDate date, LocalTime oraInizio, String noteAppuntamento, HttpSession session, LocalTime oraFine) {
		
		Immobile i = this.immobileService.findById(Long.parseLong("1")).get();
				//(Immobile) session.getAttribute("immobileAppuntamento");
    	Cliente c = (Cliente) session.getAttribute("clienteVendita");
    	
    	//Chiusura eventuali visite aperte
    	/*List<Appuntamento> app = this.appuntamentoService.getAppuntamentoApertoByCliente(c.getIdCliente());
    	app.forEach(a->{
    		StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("3")).get();
    		a.setStatoAppuntamento(sa);
    		this.appuntamentoService.save(a);
    	});*/
    	
    	//Qui inseriamo la data del contratto, o meglio facciamo l'insert in contratto relativo a 
    	//cliente
    	//immobile
    	//con la data
    	
    	
    	//In base al tipo di contratto dell'immobile dobbiamo smistare il tipo da inserire nel contratto
    	
    	//TipoContratto tc;
    	Contratto contrattoImmobile = (Contratto) session.getAttribute("contratto");
    	/*if(contrattoImmobile.getTipoContrattoC().getIdTipoContratto()==3) {
    		//Vendita
    		tc = this.tipoContrattoService.findById(Long.parseLong("5")).get();
    		
    	}else {
    		//Affitto
    		tc = this.tipoContrattoService.findById(Long.parseLong("6")).get();
    	}*/
    	Optional<TipoContratto> tcc = this.tipoContrattoService.findById(Long.parseLong("1"));
    	TipoContratto tc = tcc.get();	
    	StatoContratto st = this.statoContrattoService.findById(1L);
    	//FATTO
    	Contratto contr = this.contrattoService.save(new Contratto(
    			LocalDate.now(),
    			null,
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
    			date,
    			oraInizio,
    			oraFine,
    			noteAppuntamento,
    			new ArrayList<Gestito>(),
    			this.statoAppuntamentoService.findById(Long.parseLong("1")).get()
    			));
    	System.out.println("----dentro  metodo prenota");
    	System.out.println(a.getIdAppuntamento());
    	//Gestito
    	Operatore o = (Operatore) session.getAttribute("operatore");
    	
    	//Chiusure di tutte le visite aperte sull'immobile del cliente
    	List<Appuntamento> appuntamenti = this.appuntamentoService.getAppuntamentoApertoByClienteAndImobile(c.getIdCliente(), i.getIdImmobile());
    	appuntamenti.forEach(app->{
    		//Stato annullato
    		StatoAppuntamento sa = this.statoAppuntamentoService.findById(Long.parseLong("4")).get();
    		app.setStatoAppuntamento(sa);
    		this.appuntamentoService.save(app);
    	});
    	
    	Gestito g = this.gestitoService.save(new Gestito(date, o, a, contr));
		session.removeAttribute("cliente");
		session.removeAttribute("contratto");
		session.removeAttribute("immobile");
		
		return "redirect:/operatore/home";
	}
	
}
