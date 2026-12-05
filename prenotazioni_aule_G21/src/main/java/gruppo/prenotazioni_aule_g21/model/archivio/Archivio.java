/**
 * @file Archivio.java
 * @brief Definizione della classe Archivio.
 */
package gruppo.prenotazioni_aule_g21.model.archivio;

import java.util.List;
import java.util.UUID;
import gruppo.prenotazioni_aule_g21.model.dati.Aula;
import gruppo.prenotazioni_aule_g21.model.dati.Docente;
import gruppo.prenotazioni_aule_g21.model.dati.Prenotazione;
import gruppo.prenotazioni_aule_g21.model.dati.SerieRicorrente;
import gruppo.prenotazioni_aule_g21.model.dati.DatiArchivio;
import gruppo.prenotazioni_aule_g21.model.persistenza.PersistenzaFile;

/**
 * @brief Gestisce l'archivio delle aule, dei docenti e delle prenotazioni.
 * @invariant I codici delle aule e le email dei docenti sono univoci.
 * @invariant Gli identificativi delle prenotazioni e delle serie sono univoci.
 * @invariant Ogni prenotazione fa riferimento a entità presenti nell'archivio.
 * @invariant Ogni serie ricorrente contiene almeno una prenotazione.
 */
public class Archivio {

    private PersistenzaFile persistenza;
    private DatiArchivio dati;

    /**
     * @brief Costruisce l'archivio e carica i dati salvati.
     * @param persistenza Componente di persistenza.
     * @pre persistenza non è nullo.
     * @post L'archivio contiene i dati caricati dal file oppure
     * è vuoto se il file non esiste.
     */
    public Archivio(PersistenzaFile persistenza) {
        this.persistenza = persistenza;
        this.dati = persistenza.carica();
    }

    /**
     * @brief Restituisce le aule registrate.
     * @return Elenco non modificabile delle aule.
     */
    public List<Aula> getAule() {
        return dati.getAule();
    }

    /**
     * @brief Restituisce i docenti registrati.
     * @return Elenco non modificabile dei docenti.
     */
    public List<Docente> getDocenti() {
        return dati.getDocenti();
    }

    /**
     * @brief Restituisce le prenotazioni registrate.
     * @return Elenco non modificabile delle prenotazioni.
     */
    public List<Prenotazione> getPrenotazioni() {
        return dati.getPrenotazioni();
    }

    /**
     * @brief Restituisce le serie ricorrenti registrate.
     * @return Elenco non modificabile delle serie ricorrenti.
     */
    public List<SerieRicorrente> getSerieRicorrenti() {
        return dati.getSerieRicorrenti();
    }

    /**
     * @brief Aggiunge un'aula all'archivio.
     * @param aula Aula da aggiungere.
     * @pre aula non è nulla.
     * @pre Il codice dell'aula non è già presente.
     * @post L'aula è registrata e l'archivio è salvato.
     */
    public void aggiungiAula(Aula aula) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Sostituisce un'aula esistente.
     * @param codice Codice dell'aula da sostituire.
     * @param nuovaAula Aula contenente i nuovi dati.
     * @pre L'aula da sostituire è presente nell'archivio.
     * @pre nuovaAula non è nulla.
     * @pre Il nuovo codice non appartiene a un'altra aula.
     * @post L'aula è sostituita, i riferimenti nelle prenotazioni
     * sono aggiornati e l'archivio è salvato.
     */
    public void sostituisciAula(String codice, Aula nuovaAula) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Rimuove un'aula dall'archivio.
     * @param codice Codice dell'aula da rimuovere.
     * @pre L'aula è presente nell'archivio.
     * @pre Non esistono prenotazioni associate all'aula.
     * @post L'aula è rimossa e l'archivio è salvato.
     */
    public void rimuoviAula(String codice) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Aggiunge un docente all'archivio.
     * @param docente Docente da aggiungere.
     * @pre docente non è nullo.
     * @pre L'email del docente non è già presente.
     * @post Il docente è registrato e l'archivio è salvato.
     */
    public void aggiungiDocente(Docente docente) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Sostituisce un docente esistente.
     * @param email Email del docente da sostituire.
     * @param nuovoDocente Docente contenente i nuovi dati.
     * @pre Il docente da sostituire è presente nell'archivio.
     * @pre nuovoDocente non è nullo.
     * @pre La nuova email non appartiene a un altro docente.
     * @post Il docente è sostituito, i riferimenti nelle prenotazioni
     * sono aggiornati e l'archivio è salvato.
     */
    public void sostituisciDocente(String email, Docente nuovoDocente) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Rimuove un docente dall'archivio.
     * @param email Email del docente da rimuovere.
     * @pre Il docente è presente nell'archivio.
     * @pre Non esistono prenotazioni associate al docente.
     * @post Il docente è rimosso e l'archivio è salvato.
     */
    public void rimuoviDocente(String email) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Aggiunge una prenotazione singola all'archivio.
     * @param prenotazione Prenotazione da aggiungere.
     * @pre prenotazione non è nulla.
     * @pre L'identificativo non è già presente.
     * @pre L'aula e il docente sono presenti nell'archivio.
     * @pre La prenotazione non appartiene a una serie ricorrente.
     * @pre Non esistono conflitti con le prenotazioni registrate.
     * @post La prenotazione è registrata e l'archivio è salvato.
     */
    public void aggiungiPrenotazione(Prenotazione prenotazione) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Aggiunge una serie ricorrente e le relative prenotazioni.
     * @param serie Serie ricorrente da aggiungere.
     * @param prenotazioni Prenotazioni appartenenti alla serie.
     * @pre serie non è nulla e il suo identificativo non è già presente.
     * @pre La lista delle prenotazioni non è nulla o vuota.
     * @pre Le prenotazioni appartengono alla serie indicata.
     * @pre Gli identificativi delle prenotazioni sono univoci
     * e non sono già presenti nell'archivio.
     * @pre Le aule e i docenti sono presenti nell'archivio.
     * @pre Non esistono conflitti tra le prenotazioni della serie
     * o con quelle già registrate.
     * @post La serie e tutte le sue prenotazioni sono registrate
     * e l'archivio è salvato.
     */
    public void aggiungiSerie(SerieRicorrente serie,
            List<Prenotazione> prenotazioni) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Rimuove le prenotazioni indicate dall'archivio.
     * @param identificativi Identificativi delle prenotazioni da rimuovere.
     * @pre identificativi non è nullo.
     * @pre Le prenotazioni indicate sono presenti nell'archivio.
     * @post Le prenotazioni indicate e le eventuali serie rimaste
     * senza prenotazioni sono rimosse e l'archivio è salvato.
     */
    public void rimuoviPrenotazioni(List<UUID> identificativi) {
        throw new UnsupportedOperationException();
    }
}