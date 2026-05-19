package it.rf.gestagimm.startup;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.CategoriaOperatore;
import it.rf.gestagimm.model.Contiene;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.DestinazioneUso;
import it.rf.gestagimm.model.FormatContratto;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Indirizzo;
import it.rf.gestagimm.model.Offerta;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.Pertinenza;
import it.rf.gestagimm.model.Slot;
import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.model.StatoContratto;
import it.rf.gestagimm.model.StatoOfferta;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.repository.CategoriaOperatoreRepository;
import it.rf.gestagimm.repository.DestinazioneRepository;
import it.rf.gestagimm.repository.FormatContrattoRepository;
import it.rf.gestagimm.repository.OperatoreRepository;
import it.rf.gestagimm.repository.ImmobileRepository;
import it.rf.gestagimm.repository.IndirizzoRepository;
import it.rf.gestagimm.repository.PertinenzaRepository;
import it.rf.gestagimm.repository.SlotRepository;
import it.rf.gestagimm.repository.StatoAppuntamentoRepository;
import it.rf.gestagimm.repository.StatoContrattoRepository;
import it.rf.gestagimm.repository.StatoOffertaRepository;
import it.rf.gestagimm.repository.TipoContrattoRepository;


@Component
public class DataSeeder implements CommandLineRunner{

	//Classe per inserire dati possibilmente mancanti nel db in fase di avvio dell'applicazione
	
	//Repositories
	private final TipoContrattoRepository tipoContrattoRepository;
	private final StatoAppuntamentoRepository statoAppuntamentoRepository;
	private final FormatContrattoRepository formatContrattoRepository;
	private final PertinenzaRepository pertinenzaRepository;
	private final IndirizzoRepository indirizzoRepository; //Per l'indirizzo dell'agenzia
	private final ImmobileRepository immobileRepository; //Per l'immobile dell'agenzia
	private final CategoriaOperatoreRepository categoriaOperatoreRepository;
	private final OperatoreRepository operatoreRepository;
	private final SlotRepository slotRepository;
	private final StatoOffertaRepository statoOffertaRepository;
	private final StatoContrattoRepository statoContrattoRepository;
	private final DestinazioneRepository destinazioneUsoRepository;
	
	
	//Liste per i tipi
	private static final List<String> TIPI_CONTRATTO = List.of("Visita vendita proprietario immobile",
																"Visita affitto proprietario",
																"Vendita immobile proprietario",
																"Affitto immobile proprierario",
																"Visita immobile acquirente",
																"Visita immobile conduttore",
																"Acquisto immobile",
																"Affitto immobile conduttore",
																"Appuntamento generico",
																"Inserimento immobile");
	
	private static final List<String> STATI_CONTRATTO = List.of("Aperto",
																 "Chiuso",
																 "Scaduto");
	
	private static final List<String> STATI_APPUNTAMENTO = List.of("Aperto",
																   "In corso",
																   "Chiuso",
																   "Annullato");
	
			
	private static final List<String> PERTINENZE = List.of("Giardino",
														   "Terrazzo",
														   "Veranda");
	
	private static final List<String> FORMAT_CONTRATTO = List.of("Proprietario",
																 "Acquirente",
																 "Generico");
	
	private static final Indirizzo INDIRIZZO_AGENZIA = new Indirizzo("Via foria",
																	 "Campania",
																	 80,
																	 80137,
																	 "Napoli",
																	 "NA",
																	 new ArrayList<Immobile>()
																	);
	
	private static final List<String> DESTINAZIONI_USO = List.of("Abitativa",
																 "Commerciale");
	
	private static final Immobile IMMOBILE_AGENZIA = new Immobile  ("Agenzia immobiliare",
																	0,
																	0,
																	0,
																	0,
																	0,
																	0,
																	0.0,
																	new ArrayList<Contratto> (),
																	null,//Fare dopo set nel metodo
																	new ArrayList<Contiene>(),
																	null,//INDIRIZZO_AGENZIA,
																	false);
	
private static final List<String> CATEGORIE_OPERATORE = List.of("Admin",
							"Agente",
																	"Commerciale");
	
	private static final List<Integer> SLOT = List.of(15,
													  30,
													  45,
													  60,
													  75,
													  90);
	
	private static final List<String> STATO_OFFERTA = List.of("In corso",
															  "Accettata",
															  "Rifiutata");
	
	public DataSeeder  (TipoContrattoRepository tipoContrattoRepository,
						StatoAppuntamentoRepository statoAppuntamentoRepository,
						FormatContrattoRepository formatContrattoRepository, 
						PertinenzaRepository pertinenzaRepository,
						IndirizzoRepository indirizzoRepository, 
						ImmobileRepository immobileRepository,
						CategoriaOperatoreRepository categoriaOperatoreRepository, 
				OperatoreRepository operatoreRepository,
				SlotRepository slotRepository,
				StatoOffertaRepository statoOffertaRepository,
				StatoContrattoRepository statoContrattoRepository,
				DestinazioneRepository destinazioneRepository) {
		super();
		this.tipoContrattoRepository = tipoContrattoRepository;
		this.statoAppuntamentoRepository = statoAppuntamentoRepository;
		this.formatContrattoRepository = formatContrattoRepository;
		this.pertinenzaRepository = pertinenzaRepository;
		this.indirizzoRepository = indirizzoRepository;
		this.immobileRepository = immobileRepository;
		this.categoriaOperatoreRepository = categoriaOperatoreRepository;
		this.operatoreRepository = operatoreRepository;
		this.slotRepository = slotRepository;
		this.statoOffertaRepository = statoOffertaRepository;
		this.statoContrattoRepository = statoContrattoRepository;
		this.destinazioneUsoRepository = destinazioneRepository;
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		//Tutti i metodi di inizializzazione
		destinazioniUsoInit();
		statiContrattoInit();
		indirizzoInit();
		slotInit();
		formatContrInit();
		pertinenzaInit();
		statoOffertaInit();
		statoAppuntamentoInit();
		tipoContrInit();
		catOpRepoInit();
		immobileInit();
		adminUserInit();
	}
	
	private void tipoContrInit() {
		
		TIPI_CONTRATTO.forEach(t->{
			if(!tipoContrattoRepository.existsByNomeTipoContratto(t)) {
					if(t.equals("Vendita immobile proprietario")) {
						tipoContrattoRepository.save(new TipoContratto(t, t, 4.0, new ArrayList<Contratto>(), this.formatContrattoRepository.findById(1L).get()));
					}else if(t.equals("Affitto immobile proprietario")) {
						tipoContrattoRepository.save(new TipoContratto(t, t, 5.0, new ArrayList<Contratto>(), this.formatContrattoRepository.findById(1L).get()));
					}else if(t.equals("Acquisto immobile")) {
						tipoContrattoRepository.save(new TipoContratto(t, t, 5.0, new ArrayList<Contratto>(), this.formatContrattoRepository.findById(2L).get()));
					}else if(t.equals("Affitto immobile conduttore")) {
						tipoContrattoRepository.save(new TipoContratto(t, t, 4.0, new ArrayList<Contratto>(), this.formatContrattoRepository.findById(2L).get()));
					}else if(t.equals("Inserimento immobile") || t.equals("Appuntamento generico")) {
						tipoContrattoRepository.save(new TipoContratto(t, t, 4.0, new ArrayList<Contratto>(), this.formatContrattoRepository.findById(3L).get()));
					}else if(t.equals("Visita immobile conduttore")){
						tipoContrattoRepository.save(new TipoContratto(t, t, 0.0, new ArrayList<Contratto>(), this.formatContrattoRepository.findById(2L).get()));	
					}else if(t.equals("Visita immobile acquirente")) {
						tipoContrattoRepository.save(new TipoContratto(t, t, 0.0, new ArrayList<Contratto>(), this.formatContrattoRepository.findById(2L).get()));
					}else {
						//Queste sono le visite per il proprietario
						tipoContrattoRepository.save(new TipoContratto(t, t, 0.0, new ArrayList<Contratto>(), this.formatContrattoRepository.findById(1L).get()));
					}
				}
		});
	}
	
	private void catOpRepoInit() {
		CATEGORIE_OPERATORE.forEach(c->{
			if(!this.categoriaOperatoreRepository.existsByDescrizioneOperatore(c)) {
				this.categoriaOperatoreRepository.save(new CategoriaOperatore(c, new ArrayList<Operatore>()));
			}
		});
	}
	
	private void formatContrInit() {
		FORMAT_CONTRATTO.forEach(f->{
			if(!this.formatContrattoRepository.existsByDescFormat(f)) {
				this.formatContrattoRepository.save(new FormatContratto(f, new ArrayList<TipoContratto>()));
			}
		});
	}
	
	private void pertinenzaInit() {
		PERTINENZE.forEach(p->{
			if(!this.pertinenzaRepository.existsByNomePertinenza(p)) {
				this.pertinenzaRepository.save(new Pertinenza(p, new ArrayList<Contiene>()));
			}
		});
	}
	
	private void immobileInit() {
		if(!this.immobileRepository.existsByFoglioAndSubalternoAndParticella(IMMOBILE_AGENZIA.getFoglio(),IMMOBILE_AGENZIA.getSubalterno(), IMMOBILE_AGENZIA.getParticella())) {
			IMMOBILE_AGENZIA.setDestinazioneUsoImmobile(this.destinazioneUsoRepository.findById(2L).get());
	        Indirizzo indirizzoSalvato =
	                this.indirizzoRepository.findById(1L).get();

	        IMMOBILE_AGENZIA.setIndirizzoImmobile(indirizzoSalvato);
			
			this.immobileRepository.save(IMMOBILE_AGENZIA);
		}
	}

	private void adminUserInit() {
		CategoriaOperatore adminCategory = this.categoriaOperatoreRepository.findByDescrizioneOperatore("Admin")
				.orElseGet(() -> this.categoriaOperatoreRepository.save(new CategoriaOperatore("Admin", new ArrayList<>())));

		if (!this.operatoreRepository.existsByUsername("admin")) {
			String encodedPassword = new BCryptPasswordEncoder().encode("Admin123!");
			Operatore admin = new Operatore("Admin", "User", "admin", encodedPassword, adminCategory, new ArrayList<>(), "ADMINCF001");
			this.operatoreRepository.save(admin);
		}
	}
	
	private void indirizzoInit() {
		if(!this.indirizzoRepository.existsById(1L)) {
			this.indirizzoRepository.save(INDIRIZZO_AGENZIA);
		}
	}
	
	private void slotInit() {
		SLOT.forEach(s->{
			if(!this.slotRepository.existsByDurata(s)) {
				this.slotRepository.save(new Slot(s));
			}
		});
	}
	
	private void statoAppuntamentoInit() {
		STATI_APPUNTAMENTO.forEach(s->{
			if(!this.statoAppuntamentoRepository.existsByNomeStatoAppuntamento(s)) {
				this.statoAppuntamentoRepository.save(new StatoAppuntamento(s, new ArrayList<Appuntamento>()));
			}
		});
	}
	
	private void statoOffertaInit() {
		STATO_OFFERTA.forEach(s->{
			if(!this.statoOffertaRepository.existsByDescrizioneStatoOfferta(s)) {
				this.statoOffertaRepository.save(new StatoOfferta(s, s, new ArrayList<Offerta>()));
			}
		});
	}
	
	private void destinazioniUsoInit() {
		DESTINAZIONI_USO.forEach(d->{
			if(!this.destinazioneUsoRepository.existsByNomeDestinazione(d)) {
				this.destinazioneUsoRepository.save(new DestinazioneUso(d, new ArrayList<Immobile>()));
			}
		});
	}
	
	private void statiContrattoInit() {
		STATI_CONTRATTO.forEach(s->{
			if(!this.statoContrattoRepository.existsByDescrizione(s)) {
				this.statoContrattoRepository.save(new StatoContratto(s, s, new ArrayList<Contratto>()));
			}
		});
	}
}
