/**
 * @file GestoreAule.java
 * @brief Definizione della classe GestoreAule.
 */
package gruppo.prenotazioni_aule_g21.model.aule;

import java.util.List;
import gruppo.prenotazioni_aule_g21.model.dati.Aula;
import gruppo.prenotazioni_aule_g21.model.archivio.Archivio;

/**
 * @brief Gestisce le operazioni relative alle aule universitarie.
 * @invariant L'archivio non è nullo.
 */
public class GestoreAule {

    private Archivio archivio;

    /**
     * @brief Costruisce il gestore delle aule.
     * @param archivio Archivio condiviso dell'applicazione.
     * @pre archivio non è nullo.
     * @post Il gestore è associato all'archivio fornito.
     */
    public GestoreAule(Archivio archivio) {
        this.archivio = archivio;
    }

    /**
     * @brief Inserisce una nuova aula.
     * @param aula Aula da inserire.
     * @pre aula non è nulla.
     * @pre Il codice dell'aula non è già presente nell'archivio.
     * @post L'aula è registrata nell'archivio.
     */
    public void inserisciAula(Aula aula) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Modifica i dati di un'aula esistente.
     * @param codice Codice dell'aula da modificare.
     * @param nuovaAula Aula contenente i nuovi dati.
     * @pre L'aula da modificare è presente nell'archivio.
     * @pre nuovaAula non è nulla.
     * @pre Il nuovo codice non appartiene a un'altra aula.
     * @post I dati dell'aula sono aggiornati.
     * @post Le associazioni con le prenotazioni sono mantenute.
     */
    public void modificaAula(String codice, Aula nuovaAula) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Cancella un'aula esistente.
     * @param codice Codice dell'aula da cancellare.
     * @pre L'aula è presente nell'archivio.
     * @pre Non esistono prenotazioni associate all'aula,
     * comprese quelle pregresse.
     * @post L'aula è rimossa dall'archivio.
     */
    public void cancellaAula(String codice) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce tutte le aule registrate.
     * @return Elenco delle aule, vuoto se non sono presenti aule.
     * @post L'archivio non viene modificato.
     */
    public List<Aula> getAule() {
        return archivio.getAule();
    }

    /**
     * @brief Cerca le aule per nome.
     * @param nome Nome da ricercare.
     * @return Elenco delle aule corrispondenti,
     * vuoto se non sono presenti risultati.
     * @post L'archivio non viene modificato.
     */
    public List<Aula> cercaPerNome(String nome) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Cerca un'aula per codice identificativo.
     * @param codice Codice da ricercare.
     * @return Elenco contenente al massimo un'aula,
     * vuoto se il codice non è presente.
     * @post L'archivio non viene modificato.
     */
    public List<Aula> cercaPerCodice(String codice) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Cerca le aule per capienza minima.
     * @param capienzaMinima Capienza minima richiesta.
     * @return Elenco delle aule con capienza maggiore o uguale
     * a quella richiesta, vuoto se non sono presenti risultati.
     * @post L'archivio non viene modificato.
     */
    public List<Aula> cercaPerCapienza(int capienzaMinima) {
        throw new UnsupportedOperationException();
    }
}