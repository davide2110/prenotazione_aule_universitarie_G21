/**
 * @file GestorePrenotazioni.java
 * @brief Definizione della classe GestorePrenotazioni.
 */
package gruppo.prenotazioni_aule_g21.model.prenotazioni;

import java.util.List;
import java.util.UUID;
import java.time.LocalDate;
import java.time.LocalDateTime;
import gruppo.prenotazioni_aule_g21.model.dati.Aula;
import gruppo.prenotazioni_aule_g21.model.dati.Prenotazione;
import gruppo.prenotazioni_aule_g21.model.dati.SerieRicorrente;
import gruppo.prenotazioni_aule_g21.model.archivio.Archivio;

/**
 * @brief Gestisce le prenotazioni delle aule universitarie.
 * @invariant L'archivio non è nullo.
 */
public class GestorePrenotazioni {

    private Archivio archivio;

    /**
     * @brief Costruisce il gestore delle prenotazioni.
     * @param archivio Archivio condiviso dell'applicazione.
     * @pre archivio non è nullo.
     * @post Il gestore è associato all'archivio fornito.
     */
    public GestorePrenotazioni(Archivio archivio) {
        this.archivio = archivio;
    }

    /**
     * @brief Cerca le aule disponibili nell'intervallo indicato.
     * @param inizio Data e ora di inizio.
     * @param fine Data e ora di fine.
     * @pre Inizio e fine non sono nulli.
     * @pre La fine è successiva all'inizio.
     * @return Elenco delle aule disponibili, vuoto se nessuna
     * aula è disponibile.
     * @post L'archivio non viene modificato.
     */
    public List<Aula> cercaAuleDisponibili(LocalDateTime inizio,
            LocalDateTime fine) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Inserisce una prenotazione singola.
     * @param codiceAula Codice identificativo dell'aula.
     * @param emailDocente Email del docente responsabile.
     * @param tipoAttivita Tipo di attività.
     * @param denominazione Denominazione dell'attività.
     * @param inizio Data e ora di inizio.
     * @param fine Data e ora di fine.
     * @pre L'aula e il docente sono presenti nell'archivio.
     * @pre Il tipo di attività e la denominazione sono valorizzati.
     * @pre Inizio e fine non sono nulli.
     * @pre La fine è successiva all'inizio.
     * @post In assenza di conflitti, la prenotazione è registrata.
     * @post In caso di errore, l'archivio rimane invariato.
     */
    public void inserisciPrenotazioneSingola(String codiceAula,
            String emailDocente, String tipoAttivita,
            String denominazione, LocalDateTime inizio,
            LocalDateTime fine) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Inserisce una serie di prenotazioni settimanali.
     * @param codiceAula Codice identificativo dell'aula.
     * @param emailDocente Email del docente responsabile.
     * @param tipoAttivita Tipo di attività.
     * @param denominazione Denominazione dell'attività.
     * @param inizio Data e ora di inizio.
     * @param fine Data e ora di fine.
     * @param dataTermine Data di termine della ricorrenza.
     * @pre L'aula e il docente sono presenti nell'archivio.
     * @pre Il tipo di attività e la denominazione sono valorizzati.
     * @pre Inizio, fine e dataTermine non sono nulli.
     * @pre La fine è successiva all'inizio.
     * @pre La data di termine non precede la data di inizio.
     * @post In assenza di conflitti, tutte le occorrenze
     * settimanali fino alla data di termine inclusa sono registrate.
     * @post In caso di conflitto o errore, nessuna occorrenza
     * viene registrata.
     */
    public void inserisciPrenotazioneRicorrente(String codiceAula,
            String emailDocente, String tipoAttivita,
            String denominazione, LocalDateTime inizio,
            LocalDateTime fine, LocalDate dataTermine) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce tutte le prenotazioni registrate.
     * @return Elenco delle prenotazioni ordinato per data
     * e ora di inizio, vuoto se non sono presenti prenotazioni.
     * @post L'archivio non viene modificato.
     */
    public List<Prenotazione> getPrenotazioni() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce le serie ricorrenti registrate.
     * @return Elenco delle serie ricorrenti,
     * vuoto se non sono presenti serie.
     * @post L'archivio non viene modificato.
     */
    public List<SerieRicorrente> getSerieRicorrenti() {
        return archivio.getSerieRicorrenti();
    }

    /**
     * @brief Cancella una singola prenotazione.
     * @param id Identificativo della prenotazione.
     * @pre La prenotazione è presente nell'archivio.
     * @post La prenotazione è rimossa dall'archivio.
     * @post Le altre prenotazioni rimangono inalterate.
     * @post L'eventuale serie rimasta vuota viene rimossa.
     */
    public void cancellaPrenotazione(UUID id) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce le prenotazioni future di una serie.
     * @param idSerie Identificativo della serie ricorrente.
     * @param momento Momento di riferimento.
     * @pre La serie è presente nell'archivio.
     * @pre momento non è nullo.
     * @return Elenco delle prenotazioni della serie con inizio
     * strettamente successivo al momento indicato, ordinato
     * per data e ora di inizio.
     * @post L'archivio non viene modificato.
     */
    public List<Prenotazione> getPrenotazioniFuture(UUID idSerie,
            LocalDateTime momento) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Cancella le prenotazioni future di una serie.
     * @param idSerie Identificativo della serie ricorrente.
     * @param momento Momento di riferimento.
     * @pre La serie è presente nell'archivio.
     * @pre momento non è nullo.
     * @return Numero di prenotazioni cancellate.
     * @post Sono rimosse soltanto le prenotazioni della serie
     * con inizio strettamente successivo al momento indicato.
     * @post L'eventuale serie rimasta vuota viene rimossa.
     */
    public int cancellaPrenotazioniFuture(UUID idSerie,
            LocalDateTime momento) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Filtra le prenotazioni per aula.
     * @param codiceAula Codice identificativo dell'aula.
     * @return Elenco delle prenotazioni associate all'aula,
     * ordinato per data e ora di inizio e vuoto se non
     * sono presenti risultati.
     * @post L'archivio non viene modificato.
     */
    public List<Prenotazione> filtraPerAula(String codiceAula) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Filtra le prenotazioni per docente.
     * @param emailDocente Email del docente responsabile.
     * @return Elenco delle prenotazioni associate al docente,
     * ordinato per data e ora di inizio e vuoto se non
     * sono presenti risultati.
     * @post L'archivio non viene modificato.
     */
    public List<Prenotazione> filtraPerDocente(String emailDocente) {
        throw new UnsupportedOperationException();
    }

    private void verificaConflitti(Prenotazione prenotazione,
            List<Prenotazione> altrePrenotazioni) {
        throw new UnsupportedOperationException();
    }
}