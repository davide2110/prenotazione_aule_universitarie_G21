/**
 * @file VistaDocenti.java
 * @brief Definizione della classe VistaDocenti.
 */
package gruppo.prenotazioni_aule_g21.view.docenti;

import java.util.List;

/**
 * @brief Gestisce l'interfaccia grafica relativa ai docenti.
 */
public class VistaDocenti {

    private Runnable listenerInserisci;
    private Runnable listenerModifica;
    private Runnable listenerCancella;
    private Runnable listenerCerca;
    private Runnable listenerAggiorna;

    /**
     * @brief Costruisce la vista dei docenti.
     */
    public VistaDocenti() {
    }

    /**
     * @brief Visualizza l'elenco dei docenti.
     * @param docenti Elenco delle righe contenenti le informazioni
     * dei docenti.
     * @pre docenti non è nullo.
     * @post L'elenco dei docenti è visualizzato.
     */
    public void mostraDocenti(List<List<String>> docenti) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce l'email del docente.
     * @return Email inserita dall'utente.
     */
    public String getEmail() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce il nome del docente.
     * @return Nome inserito dall'utente.
     */
    public String getNome() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce il cognome del docente.
     * @return Cognome inserito dall'utente.
     */
    public String getCognome() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce l'email del docente selezionato.
     * @pre Un docente è stato selezionato.
     * @return Email del docente selezionato.
     */
    public String getEmailSelezionata() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il criterio di ricerca selezionato.
     * @return Criterio di ricerca.
     */
    public String getCriterioRicerca() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il valore da ricercare.
     * @return Valore inserito dall'utente.
     */
    public String getValoreRicerca() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Richiede la conferma della cancellazione.
     * @return true se l'utente conferma, false altrimenti.
     */
    public boolean confermaCancellazione() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza un messaggio informativo.
     * @param messaggio Messaggio da visualizzare.
     */
    public void mostraMessaggio(String messaggio) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza un messaggio di errore.
     * @param messaggio Messaggio di errore da visualizzare.
     */
    public void mostraErrore(String messaggio) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Registra il listener per l'inserimento.
     * @param listener Listener dell'evento.
     * @post Il listener di inserimento è aggiornato.
     */
    public void onInserisci(Runnable listener) {
        this.listenerInserisci = listener;
    }

    /**
     * @brief Registra il listener per la modifica.
     * @param listener Listener dell'evento.
     * @post Il listener di modifica è aggiornato.
     */
    public void onModifica(Runnable listener) {
        this.listenerModifica = listener;
    }

    /**
     * @brief Registra il listener per la cancellazione.
     * @param listener Listener dell'evento.
     * @post Il listener di cancellazione è aggiornato.
     */
    public void onCancella(Runnable listener) {
        this.listenerCancella = listener;
    }

    /**
     * @brief Registra il listener per la ricerca.
     * @param listener Listener dell'evento.
     * @post Il listener di ricerca è aggiornato.
     */
    public void onCerca(Runnable listener) {
        this.listenerCerca = listener;
    }

    /**
     * @brief Registra il listener per l'aggiornamento.
     * @param listener Listener dell'evento.
     * @post Il listener di aggiornamento è aggiornato.
     */
    public void onAggiorna(Runnable listener) {
        this.listenerAggiorna = listener;
    }
}