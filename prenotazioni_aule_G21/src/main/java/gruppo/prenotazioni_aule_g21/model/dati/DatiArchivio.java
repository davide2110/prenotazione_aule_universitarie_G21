/**
 * @file DatiArchivio.java
 * @brief Definizione della classe DatiArchivio.
 */
package gruppo.prenotazioni_aule_g21.model.dati;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * @brief Rappresenta lo stato dell'archivio.
 * @invariant Le collezioni non sono nulle.
 */
public class DatiArchivio {

    private List<Aula> aule;
    private List<Docente> docenti;
    private List<Prenotazione> prenotazioni;
    private List<SerieRicorrente> serieRicorrenti;

    /**
     * @brief Costruisce lo stato dell'archivio.
     * @param aule Elenco delle aule.
     * @param docenti Elenco dei docenti.
     * @param prenotazioni Elenco delle prenotazioni.
     * @param serieRicorrenti Elenco delle serie ricorrenti.
     * @pre Le collezioni fornite non sono nulle.
     * @post L'archivio contiene copie non modificabili delle
     * collezioni fornite.
     */
    public DatiArchivio(List<Aula> aule, List<Docente> docenti,
            List<Prenotazione> prenotazioni,
            List<SerieRicorrente> serieRicorrenti) {

        this.aule = Collections.unmodifiableList(new ArrayList<>(aule));
        this.docenti = Collections.unmodifiableList(new ArrayList<>(docenti));
        this.prenotazioni = Collections.unmodifiableList(new ArrayList<>(prenotazioni));
        this.serieRicorrenti = Collections.unmodifiableList(new ArrayList<>(serieRicorrenti));
    }

    /**
     * @brief Restituisce le aule dell'archivio.
     * @return Elenco non modificabile delle aule.
     */
    public List<Aula> getAule() {
        return aule;
    }

    /**
     * @brief Restituisce i docenti dell'archivio.
     * @return Elenco non modificabile dei docenti.
     */
    public List<Docente> getDocenti() {
        return docenti;
    }

    /**
     * @brief Restituisce le prenotazioni dell'archivio.
     * @return Elenco non modificabile delle prenotazioni.
     */
    public List<Prenotazione> getPrenotazioni() {
        return prenotazioni;
    }

    /**
     * @brief Restituisce le serie ricorrenti dell'archivio.
     * @return Elenco non modificabile delle serie ricorrenti.
     */
    public List<SerieRicorrente> getSerieRicorrenti() {
        return serieRicorrenti;
    }
}