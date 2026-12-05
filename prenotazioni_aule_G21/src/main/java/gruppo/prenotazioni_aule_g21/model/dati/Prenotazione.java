/**
 * @file Prenotazione.java
 * @brief Definizione della classe Prenotazione.
 */
package gruppo.prenotazioni_aule_g21.model.dati;

import java.util.UUID;
import java.time.LocalDateTime;

/**
 * @brief Rappresenta la prenotazione di un'aula universitaria.
 * @invariant L'identificativo, l'aula e il docente non sono nulli.
 * @invariant Il tipo di attività e la denominazione non sono nulli o vuoti.
 * @invariant Inizio e fine non sono nulli e la fine è successiva all'inizio.
 */
public class Prenotazione {

    private UUID id;
    private Aula aula;
    private Docente docente;
    private String tipoAttivita;
    private String denominazione;
    private LocalDateTime inizio;
    private LocalDateTime fine;
    private SerieRicorrente serie;

    /**
     * @brief Costruisce una nuova prenotazione.
     * @param id Identificativo della prenotazione.
     * @param aula Aula prenotata.
     * @param docente Docente responsabile.
     * @param tipoAttivita Tipo di attività.
     * @param denominazione Denominazione dell'attività.
     * @param inizio Data e ora di inizio.
     * @param fine Data e ora di fine.
     * @param serie Serie ricorrente, null per una prenotazione singola.
     * @pre L'identificativo, l'aula e il docente non sono nulli.
     * @pre Il tipo di attività e la denominazione non sono nulli o vuoti.
     * @pre Inizio e fine non sono nulli e la fine è successiva all'inizio.
     * @post La prenotazione è inizializzata con i dati forniti.
     */
    public Prenotazione(UUID id, Aula aula, Docente docente,
            String tipoAttivita, String denominazione,
            LocalDateTime inizio, LocalDateTime fine,
            SerieRicorrente serie) {

        this.id = id;
        this.aula = aula;
        this.docente = docente;
        this.tipoAttivita = tipoAttivita;
        this.denominazione = denominazione;
        this.inizio = inizio;
        this.fine = fine;
        this.serie = serie;
    }

    /**
     * @brief Restituisce l'identificativo della prenotazione.
     * @return Identificativo della prenotazione.
     */
    public UUID getId() {
        return id;
    }

    /**
     * @brief Restituisce l'aula prenotata.
     * @return Aula associata alla prenotazione.
     */
    public Aula getAula() {
        return aula;
    }

    /**
     * @brief Restituisce il docente responsabile.
     * @return Docente associato alla prenotazione.
     */
    public Docente getDocente() {
        return docente;
    }

    /**
     * @brief Restituisce il tipo di attività.
     * @return Tipo di attività della prenotazione.
     */
    public String getTipoAttivita() {
        return tipoAttivita;
    }

    /**
     * @brief Restituisce la denominazione dell'attività.
     * @return Denominazione dell'attività.
     */
    public String getDenominazione() {
        return denominazione;
    }

    /**
     * @brief Restituisce la data e l'ora di inizio.
     * @return Data e ora di inizio della prenotazione.
     */
    public LocalDateTime getInizio() {
        return inizio;
    }

    /**
     * @brief Restituisce la data e l'ora di fine.
     * @return Data e ora di fine della prenotazione.
     */
    public LocalDateTime getFine() {
        return fine;
    }

    /**
     * @brief Restituisce la serie ricorrente.
     * @return Serie associata, oppure null se la prenotazione è singola.
     */
    public SerieRicorrente getSerie() {
        return serie;
    }

    /**
     * @brief Verifica se la prenotazione appartiene a una serie ricorrente.
     * @return true se appartiene a una serie, false altrimenti.
     */
    public boolean isRicorrente() {
        return serie != null;
    }

    /**
     * @brief Verifica la sovrapposizione con un intervallo temporale.
     * @param inizio Data e ora di inizio dell'intervallo.
     * @param fine Data e ora di fine dell'intervallo.
     * @pre Inizio e fine non sono nulli.
     * @pre La fine è successiva all'inizio.
     * @return true se gli intervalli si sovrappongono per una
     * durata positiva, false altrimenti.
     */
    public boolean siSovrappone(LocalDateTime inizio, LocalDateTime fine) {
        throw new UnsupportedOperationException();
    }
}