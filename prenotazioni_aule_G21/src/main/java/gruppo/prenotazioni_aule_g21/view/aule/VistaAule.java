/**
 * @file VistaAule.java
 * @brief Definizione della classe VistaAule.
 */
package gruppo.prenotazioni_aule_g21.view.aule;

import java.util.List;

/**
 * @brief Gestisce l'interfaccia grafica relativa alle aule.
 */
public class VistaAule {

    private Runnable listenerInserisci;
    private Runnable listenerModifica;
    private Runnable listenerCancella;
    private Runnable listenerCerca;
    private Runnable listenerAggiorna;

    /**
     * @brief Costruisce la vista delle aule.
     */
    public VistaAule() {
    }

    /**
     * @brief Visualizza l'elenco delle aule.
     * @param aule Elenco delle righe contenenti codice, nome,
     * edificio, piano e capienza.
     * @pre aule non è nullo.
     * @post L'elenco delle aule è visualizzato.
     */
    public void mostraAule(List<List<String>> aule) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce il codice dell'aula.
     * @return Codice inserito dall'utente.
     */
    public String getCodice() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce il nome dell'aula.
     * @return Nome inserito dall'utente.
     */
    public String getNome() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce l'edificio dell'aula.
     * @return Edificio inserito dall'utente.
     */
    public String getEdificio() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce il piano dell'aula.
     * @return Piano inserito dall'utente.
     */
    public int getPiano() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce la capienza dell'aula.
     * @return Capienza inserita dall'utente.
     */
    public int getCapienza() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il codice dell'aula selezionata.
     * @pre Un'aula è stata selezionata.
     * @return Codice dell'aula selezionata.
     */
    public String getCodiceSelezionato() {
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