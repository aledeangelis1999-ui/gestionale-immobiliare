package it.rf.gestagimm.service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.HomeOperatoreDTO;
import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.FasciaOraria;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.repository.AppuntamentoRepository;
import jakarta.annotation.PostConstruct;

@Service
public class AppuntamentoService {

	private final AppuntamentoRepository appuntamentoRepository;
	
	private static List<FasciaOraria> fasciaOraria = new ArrayList<FasciaOraria>();
	
	AppuntamentoService(AppuntamentoRepository appuntamentoRepository){
		this.appuntamentoRepository = appuntamentoRepository;
	}
	
	public List<HomeOperatoreDTO> getDTOAppuntamentiByDataAndOperatoreAndImmobile(Long idOperatore, Long idImmobile, LocalDate data){
		return this.appuntamentoRepository.getDTOAppuntamentiByDataAndOperatoreAndImmobile(idOperatore, idImmobile, data);
	}
	
	@PostConstruct
	public final void fasciaOraria() {
		LocalTime ora = LocalTime.of(9, 0, 0);
		for(int i = 0; i<37; i++) {
			fasciaOraria.add(new FasciaOraria(ora, false));
			ora = ora.plusMinutes(15);
		}
	}
	public Optional<Appuntamento> getUltimoAppuntamentoAperto(Long idCliente) {
		return this.appuntamentoRepository.getUltimoAppuntamentoAperto(idCliente);
	}
	public List<FasciaOraria> getDisponiblitaByImmobile(Long idOperatore, LocalDate dataPrenotazione, Long idImmobile){
		
		List<FasciaOraria> disponibilita = new ArrayList<FasciaOraria>();
		
		//Copia fascia
		for(FasciaOraria f : fasciaOraria) {
			disponibilita.add(new FasciaOraria(f));
		}
		
		List<Appuntamento> appuntamenti = this.appuntamentoRepository.getAppuntamentiByDataAndOperatoreAndImmobile(idOperatore, Long.parseLong("1"), dataPrenotazione);
		appuntamenti.removeIf(a->a.getOraFine()==null);

		int wall = 0;
		for(int i = 0; i < disponibilita.size(); i++) {
			for(int j = wall; j<appuntamenti.size(); j++) {
				if(disponibilita.get(i).getOrario().equals(appuntamenti.get(j).getOraInizio())) {
					//Calcolo durata;
					Long minuti = ChronoUnit.MINUTES.between(appuntamenti.get(j).getOraInizio(), appuntamenti.get(j).getOraFine());
					//Rimuovere tutti gli appuntamenti per durata in minuti
					for(int k = 0; k<minuti/15;k++) {
						disponibilita.remove(i);
					}
					wall++;
				}
			}
		}
		return disponibilita;
	}
		
	
	
	/**	
	 * Calcola intervalli e relative fasce disponibili
	 * @param fascia Lista di fasce orarie su cui effettuare il calcolo.
	 * @return Array di mappe che hanno come chiave un array che rappresenta l'intervallo e come valore un array di fasce orarie che rappresenta gli orari disponibili,
	 * o null se non c'è disponibilità.
	 */
	public ArrayList<HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>>>  calcolaIntervalliAndDisponibilita(List<FasciaOraria> fascia) {
		Boolean creato=false;
		Integer nSlot = -1;
		//In realtà è un array di una mappa
		
		ArrayList<HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>>> tabellaF = new ArrayList<HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>>>();
		
		//Stampa fasce disponibili
		for (int i = 1; i<fascia.size(); i++) {
			final int index = i;
			if(!fascia.get(i).getOccupato()) {
				//La fascia è libera, possiamo generare un nuovo slot.
				//Il problema è che se è sempre libera mi genera un oggetto ogni volta
				if(!creato) {
					nSlot++;
					ArrayList<FasciaOraria> list = new ArrayList<FasciaOraria>();
					ArrayList<FasciaOraria> interval = new ArrayList<FasciaOraria>();
					HashMap<ArrayList<FasciaOraria>, ArrayList<FasciaOraria>> tabellaDisp = new HashMap<ArrayList<FasciaOraria>,  ArrayList<FasciaOraria>>();
					list.add(fascia.get(i-1));
					tabellaDisp.put(list ,interval);
					tabellaF.add(tabellaDisp);
				}
				creato = true;
			}else {
				if(creato) {
					tabellaF.get(nSlot).forEach((t, u) ->{
						t.add(fascia.get(index-1));
					});
				}
				creato = false;
			}
		}
		
		//Non c'è spazio
		if(nSlot==-1) {
			return null;
		}
		tabellaF.get(nSlot).forEach((t, u) ->{
			t.add(new FasciaOraria(LocalTime.of(18, 0), false));
		});
		
		//Qui ho completato di settare le disponibilita
		tabellaF.forEach(t -> t.forEach((k, u) -> {
			//La chiave è l'array ora devo generare fasce per ogni intervallo
			LocalTime j = k.get(0).getOrario();
			while(j.isBefore(k.get(1).getOrario())) {
				u.add(new FasciaOraria(j, false));
				j = j.plusMinutes(15);
			}
		}));
		return tabellaF;
	}
	
	
	public LocalTime calcolaOraFine(LocalTime oraInizio, Integer durata) {
		
		//Dividi la durata per 15
		Integer slot = durata/15;
		
		//Questi sono gli slot in cui avanzerà l'ora inizio
		for(int i = 0; i<slot; i++) {
			oraInizio = oraInizio.plusMinutes(15);
		}
		return oraInizio;
	}
	
	public List<Appuntamento> findByData(LocalDate date){
		return this.appuntamentoRepository.findByDataAppuntamento(date);
	}
	public Optional<Appuntamento> findById(Long id) {
		return this.appuntamentoRepository.findById(id);
	}
	public Appuntamento save(Appuntamento a) {
		return this.appuntamentoRepository.save(a);
	}
	public List<Appuntamento> findByOraInizio(Integer oraInizio){
		return this.appuntamentoRepository.findByOraInizio(oraInizio);
	}
	public List<HomeOperatoreDTO> getAppuntamentiOdierni(Operatore o, LocalDate data){
		return this.appuntamentoRepository.getAppuntamentiOdierni(o.getIdOperatore(), data);
	}
	public List<Appuntamento> findByOperatoreAndDataAndImmobile(Operatore o, LocalDate data, Immobile i){
		return this.appuntamentoRepository.getAppuntamentiByDataAndOperatoreAndImmobile(o.getIdOperatore(), i.getIdImmobile(), data);
	}
	public List<Appuntamento> findByDataAndImmobile(LocalDate data, Immobile i){
		return this.appuntamentoRepository.getAppuntamentiByDataAndImmobile(i.getIdImmobile(), data);
	}
	public List<Appuntamento> findByOperatoreAndData(LocalDate data, Operatore o){
		return this.appuntamentoRepository.getAppuntamentoByOperatoreAndData(o.getIdOperatore(), data);
	}
	public Appuntamento getAppuntamentoByContratto(Long idContratto){
		return this.appuntamentoRepository.getAppuntamentoByContratto(idContratto);
	}
	public List<Appuntamento> getAppuntamentoApertoByCliente(Long idCliente){
		return this.appuntamentoRepository.getAppuntamentoApertoByCliente(idCliente);
	}
	public List<Appuntamento> getAppuntamentiApertiByImmobile(Long idImmobile){
		return this.appuntamentoRepository.getAppuntamentiApertiByImmobile(idImmobile);
	}
	public List<Appuntamento> getAppuntamentoApertoByClienteAndImobile(Long idCliente, Long idImmobile){
		return this.appuntamentoRepository.getAppuntamentoApertoByClienteAndImobile(idCliente, idImmobile);
	}
	public Boolean isOccupato(LocalDate dataAppuntamento, LocalTime oraInizio, LocalTime oraFine) {
		Integer count = this.appuntamentoRepository.isOccupato(dataAppuntamento, oraInizio, oraFine);
		if(count==0) {
			return false;
		}
		return true;
	}
	
	public List<Appuntamento> getAppuntamentiApertiByContratto(Long idContratto){
		return this.appuntamentoRepository.getAppuntamentiApertiByContratto(idContratto);
	}
}
