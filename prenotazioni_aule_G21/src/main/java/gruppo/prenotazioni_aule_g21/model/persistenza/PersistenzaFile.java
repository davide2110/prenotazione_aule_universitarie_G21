/**
 * @file PersistenzaFile.java
 * @brief Definizione della classe PersistenzaFile.
 */
package gruppo.prenotazioni_aule_g21.model.persistenza;

import java.nio.file.Path;
import gruppo.prenotazioni_aule_g21.model.dati.DatiArchivio;

/**
 * @brief Gestisce il salvataggio e il caricamento dell'archivio su file.
 * @invariant Il percorso del file non è nullo.
 */
public class PersistenzaFile {

    private Path percorsoFile;

    /**
     * @brief Costruisce il componente di persistenza.
     * @param percorsoFile Percorso del file dell'archivio.
     * @pre percorsoFile non è nullo.
     * @post Il componente è inizializzato con il percorso fornito.
     */
    public PersistenzaFile(Path percorsoFile) {
        this.percorsoFile = percorsoFile;
    }

    /**
     * @brief Salva lo stato dell'archivio su file.
     * @param dati Stato dell'archivio da salvare.
     * @pre dati non è nullo.
     * @post In caso di successo, il file contiene i dati forniti.
     * @post In caso di errore, lo stato precedente del file
     * viene preservato e l'errore viene segnalato.
     */
    public void salva(DatiArchivio dati) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Carica lo stato dell'archivio da file.
     * @return I dati dell'archivio oppure un archivio vuoto
     * se il file non esiste.
     * @post Il file dell'archivio non viene modificato.
     * In caso di errore di lettura o dati non validi,
     * viene segnalato l'errore.
     */
    public DatiArchivio carica() {
        throw new UnsupportedOperationException();
    }
}