/**
 * @file GestoreDocenti.java
 * @brief Definizione della classe GestoreDocenti.
 */
package gruppo.prenotazioni_aule_g21.model.docenti;

import java.util.List;
import gruppo.prenotazioni_aule_g21.model.dati.Docente;
import gruppo.prenotazioni_aule_g21.model.archivio.Archivio;

/**
 * @brief Gestisce le operazioni relative ai docenti universitari.
 * @invariant L'archivio non è nullo.
 */
public class GestoreDocenti {

    private Archivio archivio;

    /**
     * @brief Costruisce il gestore dei docenti.
     * @param archivio Archivio condiviso dell'applicazione.
     * @pre archivio non è nullo.
     * @post Il gestore è associato all'archivio fornito.
     */
    public GestoreDocenti(Archivio archivio) {
        this.archivio = archivio;
    }

    /**
     * @brief Inserisce un nuovo docente.
     * @param docente Docente da inserire.
     * @pre docente non è nullo.
     * @pre L'email del docente non è già presente nell'archivio.
     * @post Il docente è registrato nell'archivio.
     */
    public void inserisciDocente(Docente docente) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Modifica i dati di un docente esistente.
     * @param email Email del docente da modificare.
     * @param nuovoDocente Docente contenente i nuovi dati.
     * @pre Il docente da modificare è presente nell'archivio.
     * @pre nuovoDocente non è nullo.
     * @pre La nuova email non appartiene a un altro docente.
     * @post I dati del docente sono aggiornati.
     * @post Le associazioni con le prenotazioni sono mantenute.
     */
    public void modificaDocente(String email, Docente nuovoDocente) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Cancella un docente esistente.
     * @param email Email del docente da cancellare.
     * @pre Il docente è presente nell'archivio.
     * @pre Non esistono prenotazioni associate al docente,
     * comprese quelle pregresse.
     * @post Il docente è rimosso dall'archivio.
     */
    public void cancellaDocente(String email) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce tutti i docenti registrati.
     * @return Elenco dei docenti ordinato per cognome e nome,
     * vuoto se non sono presenti docenti.
     * @post L'archivio non viene modificato.
     */
    public List<Docente> getDocenti() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Cerca i docenti per cognome.
     * @param cognome Cognome da ricercare.
     * @return Elenco dei docenti corrispondenti,
     * vuoto se non sono presenti risultati.
     * @post L'archivio non viene modificato.
     */
    public List<Docente> cercaPerCognome(String cognome) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Cerca un docente per email istituzionale.
     * @param email Email da ricercare.
     * @return Elenco contenente al massimo un docente,
     * vuoto se l'email non è presente.
     * @post L'archivio non viene modificato.
     */
    public List<Docente> cercaPerEmail(String email) {
        throw new UnsupportedOperationException();
    }
}