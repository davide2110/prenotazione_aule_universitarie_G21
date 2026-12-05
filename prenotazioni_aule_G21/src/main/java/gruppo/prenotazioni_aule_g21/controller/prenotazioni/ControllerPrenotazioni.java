/**
 * @file ControllerPrenotazioni.java
 * @brief Definizione della classe ControllerPrenotazioni.
 */
package gruppo.prenotazioni_aule_g21.controller.prenotazioni;

import gruppo.prenotazioni_aule_g21.view.prenotazioni.VistaPrenotazioni;
import gruppo.prenotazioni_aule_g21.model.prenotazioni.GestorePrenotazioni;
import gruppo.prenotazioni_aule_g21.model.aule.GestoreAule;
import gruppo.prenotazioni_aule_g21.model.docenti.GestoreDocenti;

/**
 * @brief Coordina le operazioni relative alla gestione delle prenotazioni.
 * @invariant La vista e i gestori non sono nulli.
 */
public class ControllerPrenotazioni {

    private VistaPrenotazioni vista;
    private GestorePrenotazioni gestore;
    private GestoreAule gestoreAule;
    private GestoreDocenti gestoreDocenti;

    /**
     * @brief Costruisce il controller delle prenotazioni.
     * @param vista Vista delle prenotazioni.
     * @param gestore Gestore delle prenotazioni.
     * @param gestoreAule Gestore delle aule.
     * @param gestoreDocenti Gestore dei docenti.
     * @pre La vista e i gestori non sono nulli.
     * @post Il controller è associato alla vista e ai gestori.
     * @post I listener della vista sono registrati.
     */
    public ControllerPrenotazioni(VistaPrenotazioni vista,
            GestorePrenotazioni gestore,
            GestoreAule gestoreAule,
            GestoreDocenti gestoreDocenti) {

        this.vista = vista;
        this.gestore = gestore;
        this.gestoreAule = gestoreAule;
        this.gestoreDocenti = gestoreDocenti;

        vista.onCercaDisponibilita(this::gestisciRicercaDisponibilita);
        vista.onInserisciSingola(this::gestisciInserimentoSingola);
        vista.onInserisciRicorrente(this::gestisciInserimentoRicorrente);
        vista.onAggiorna(this::aggiornaVista);
        vista.onCancellaSingola(this::gestisciCancellazioneSingola);
        vista.onCancellaFuture(this::gestisciCancellazioneFuture);
        vista.onFiltra(this::gestisciFiltro);
    }

    /**
     * @brief Aggiorna la vista delle prenotazioni.
     * @post Gli elenchi delle prenotazioni, delle serie ricorrenti,
     * delle aule e dei docenti sono aggiornati.
     * @post L'archivio non viene modificato.
     */
    public void aggiornaVista() {
        throw new UnsupportedOperationException();
    }

    private void gestisciRicercaDisponibilita() {
        throw new UnsupportedOperationException();
    }

    private void gestisciInserimentoSingola() {
        throw new UnsupportedOperationException();
    }

    private void gestisciInserimentoRicorrente() {
        throw new UnsupportedOperationException();
    }

    private void gestisciCancellazioneSingola() {
        throw new UnsupportedOperationException();
    }

    private void gestisciCancellazioneFuture() {
        throw new UnsupportedOperationException();
    }

    private void gestisciFiltro() {
        throw new UnsupportedOperationException();
    }
}