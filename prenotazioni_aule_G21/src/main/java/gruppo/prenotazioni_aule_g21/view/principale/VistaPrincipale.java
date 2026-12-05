/**
 * @file VistaPrincipale.java
 * @brief Definizione della classe VistaPrincipale.
 */
package gruppo.prenotazioni_aule_g21.view.principale;

import gruppo.prenotazioni_aule_g21.view.aule.VistaAule;
import gruppo.prenotazioni_aule_g21.view.docenti.VistaDocenti;
import gruppo.prenotazioni_aule_g21.view.prenotazioni.VistaPrenotazioni;

/**
 * @brief Gestisce l'interfaccia principale e la navigazione tra le viste.
 * @invariant I riferimenti alle tre viste non sono nulli.
 */
public class VistaPrincipale {

    private VistaAule vistaAule;
    private VistaDocenti vistaDocenti;
    private VistaPrenotazioni vistaPrenotazioni;

    private Runnable listenerMostraAule;
    private Runnable listenerMostraDocenti;
    private Runnable listenerMostraPrenotazioni;

    /**
     * @brief Costruisce la vista principale.
     * @param vistaAule Vista delle aule.
     * @param vistaDocenti Vista dei docenti.
     * @param vistaPrenotazioni Vista delle prenotazioni.
     * @pre Le tre viste non sono nulle.
     * @post La vista principale è associata alle viste fornite.
     */
    public VistaPrincipale(VistaAule vistaAule,
            VistaDocenti vistaDocenti,
            VistaPrenotazioni vistaPrenotazioni) {

        this.vistaAule = vistaAule;
        this.vistaDocenti = vistaDocenti;
        this.vistaPrenotazioni = vistaPrenotazioni;
    }

    /**
     * @brief Visualizza l'interfaccia principale.
     * @post L'interfaccia principale è visualizzata.
     */
    public void mostra() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza la sezione delle aule.
     * @post La vista delle aule è visualizzata.
     */
    public void mostraVistaAule() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza la sezione dei docenti.
     * @post La vista dei docenti è visualizzata.
     */
    public void mostraVistaDocenti() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza la sezione delle prenotazioni.
     * @post La vista delle prenotazioni è visualizzata.
     */
    public void mostraVistaPrenotazioni() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Registra il listener per l'accesso alla sezione delle aule.
     * @param listener Listener dell'evento.
     * @post Il listener è aggiornato.
     */
    public void onMostraAule(Runnable listener) {
        this.listenerMostraAule = listener;
    }

    /**
     * @brief Registra il listener per l'accesso alla sezione dei docenti.
     * @param listener Listener dell'evento.
     * @post Il listener è aggiornato.
     */
    public void onMostraDocenti(Runnable listener) {
        this.listenerMostraDocenti = listener;
    }

    /**
     * @brief Registra il listener per l'accesso alla sezione delle prenotazioni.
     * @param listener Listener dell'evento.
     * @post Il listener è aggiornato.
     */
    public void onMostraPrenotazioni(Runnable listener) {
        this.listenerMostraPrenotazioni = listener;
    }
}