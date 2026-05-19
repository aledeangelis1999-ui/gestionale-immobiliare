package it.rf.gestagimm.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.model.CategoriaOperatore;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.FormatContratto;
import it.rf.gestagimm.model.Gestito;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.service.CategoriaOperatoreService;
import it.rf.gestagimm.service.FormatContrattoService;
import it.rf.gestagimm.service.OperatoreService;
import it.rf.gestagimm.service.TipoContrattoService;

@Controller
public class MainController {
	
	@Autowired
	private OperatoreService opServ;
	
	@Autowired
	private CategoriaOperatoreService catOpServ;
	
	@Autowired
	private FormatContrattoService formContrServ;
	
	@Autowired
	private TipoContrattoService tipoContrServ;
	
	
	@GetMapping({"/home", "/admin/home"})
	public String home(Model m) {
		List<Operatore> operatori = this.opServ.findAll();
		List<CategoriaOperatore> categorie = this.catOpServ.findAll();
		
		System.out.println("------------------------------------------");
		operatori.forEach(c->System.out.println(c.getNomeOperatore()));
		m.addAttribute("listaOperatori", operatori);
		m.addAttribute("listaCategorie", categorie);
		return "homeAdmin";
	}
	
	@PostMapping("/inserimento")
	public String inserimento(@RequestParam String nomeOperatore, String cognomeOperatore, String userOperatore, String passwordOperatore, String idCategoria, String cfOperatore, RedirectAttributes redirect) {
		try {
			Optional<CategoriaOperatore> cat = this.catOpServ.getById(Long.parseLong(idCategoria));
			if(cat.isEmpty()) {
				return "redirect:/home";
			}
			this.opServ.save(new Operatore(nomeOperatore, 
					cognomeOperatore, 
					userOperatore,
					passwordOperatore,
					cat.get(),
					new ArrayList<Gestito>(), 
					cfOperatore));
		}catch(DataIntegrityViolationException e){
			redirect.addFlashAttribute("messaggio", "Codice fiscale o user esistente");
			return "redirect:/home";
		}catch(NoSuchElementException e) {
			redirect.addFlashAttribute("messaggio", "Categoria inesistente");
		}
		redirect.addFlashAttribute("messaggio","Utente inserito con successo");
		return "redirect:/home";
	}
	
	@PostMapping("/modifica")
	public String modificaOperatore(@RequestParam String nomeOp, String cognomeOp, String userOp, String idOp, String cfOp, RedirectAttributes redirect) {
		Optional<Operatore> opt = this.opServ.getById(Long.parseLong(idOp));
		if(opt.isEmpty()) {
			return "redirect:/home";
		}
		Operatore c = opt.get();
		try {
			c.setNomeOperatore(nomeOp);
			c.setCognomeOperatore(cognomeOp);
			c.setUsername(userOp);
			c = this.opServ.save(c);
		}catch(DataIntegrityViolationException e) {
			redirect.addFlashAttribute("messaggio", "Username non disponibile");
			return "redirect:/home";
		}
		return "redirect:/home";
	}	
	@GetMapping("/ricerca")
	public String ricerca(@RequestParam String cfRicerca, RedirectAttributes redirect) {
		Optional<Operatore> opt = this.opServ.getByCf(cfRicerca);
		if(opt.isEmpty()) {
			redirect.addFlashAttribute("messaggioRicerca", "Operatore non trovato");
			return "redirect:/home";
		}
		redirect.addFlashAttribute("operatoreTrovato", opt.get());
		return "redirect:/home";
	}
	
	
	@GetMapping("/crea/tipocontratto")
	public String creaFormat(Model m) {
		List<FormatContratto> form = this.formContrServ.findAll();
		m.addAttribute("form", form);
		return "creaTipo";
	}
	@PostMapping("/crea/creaTipo")
	public String creaTipo(@RequestParam Long idFormat, String nomeTipoContratto, Double percentuale, String descTipoContratto ) {
		
		this.tipoContrServ.save(new TipoContratto(nomeTipoContratto, descTipoContratto, percentuale, new ArrayList<Contratto>(), this.formContrServ.findById(idFormat)));
		
		return "redirect:/home";
	}
	

}
