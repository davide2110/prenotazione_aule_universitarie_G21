/**
 * @file ControllerDocenti.java
 * @brief Definizione della classe ControllerDocenti.
 */
package gruppo.prenotazioni_aule_g21.controller.docenti;

import gruppo.prenotazioni_aule_g21.view.docenti.VistaDocenti;
import gruppo.prenotazioni_aule_g21.model.docenti.GestoreDocenti;

/**
 * @brief Coordina le operazioni relative alla gestione dei docenti.
 * @invariant La vista e il gestore non sono nulli.
 */
public class ControllerDocenti {

    private VistaDocenti vista;
    private GestoreDocenti gestore;

    /**
     * @brief Costruisce il controller dei docenti.
     * @param vista Vista dei docenti.
     * @param gestore Gestore dei docenti.
     * @pre La vista e il gestore non sono nulli.
     * @post Il controller è associato alla vista e al gestore.
     * @post I listener della vista sono registrati.
     */
    public ControllerDocenti(VistaDocenti vista, GestoreDocenti gestore) {
        this.vista = vista;
        this.gestore = gestore;

        vista.onInserisci(this::gestisciInserimento);
        vista.onModifica(this::gestisciModifica);
        vista.onCancella(this::gestisciCancellazione);
        vista.onCerca(this::gestisciRicerca);
        vista.onAggiorna(this::aggiornaVista);
    }

    /**
     * @brief Aggiorna la vista dei docenti.
     * @post La vista mostra l'elenco aggiornato dei docenti.
     * @post L'archivio non viene modificato.
     */
    public void aggiornaVista() {
        throw new UnsupportedOperationException();
    }

    private void gestisciInserimento() {
        throw new UnsupportedOperationException();
    }

    private void gestisciModifica() {
        throw new UnsupportedOperationException();
    }

    private void gestisciCancellazione() {
        throw new UnsupportedOperationException();
    }

    private void gestisciRicerca() {
        throw new UnsupportedOperationException();
    }
}