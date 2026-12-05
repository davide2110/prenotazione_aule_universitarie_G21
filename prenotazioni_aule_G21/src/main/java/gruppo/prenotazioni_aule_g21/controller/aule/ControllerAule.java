/**
 * @file ControllerAule.java
 * @brief Definizione della classe ControllerAule.
 */
package gruppo.prenotazioni_aule_g21.controller.aule;

import gruppo.prenotazioni_aule_g21.view.aule.VistaAule;
import gruppo.prenotazioni_aule_g21.model.aule.GestoreAule;

/**
 * @brief Coordina le operazioni relative alla gestione delle aule.
 * @invariant La vista e il gestore non sono nulli.
 */
public class ControllerAule {

    private VistaAule vista;
    private GestoreAule gestore;

    /**
     * @brief Costruisce il controller delle aule.
     * @param vista Vista delle aule.
     * @param gestore Gestore delle aule.
     * @pre La vista e il gestore non sono nulli.
     * @post Il controller è associato alla vista e al gestore.
     * @post I listener della vista sono registrati.
     */
    public ControllerAule(VistaAule vista, GestoreAule gestore) {
        this.vista = vista;
        this.gestore = gestore;

        vista.onInserisci(this::gestisciInserimento);
        vista.onModifica(this::gestisciModifica);
        vista.onCancella(this::gestisciCancellazione);
        vista.onCerca(this::gestisciRicerca);
        vista.onAggiorna(this::aggiornaVista);
    }

    /**
     * @brief Aggiorna la vista delle aule.
     * @post La vista mostra l'elenco aggiornato delle aule.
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