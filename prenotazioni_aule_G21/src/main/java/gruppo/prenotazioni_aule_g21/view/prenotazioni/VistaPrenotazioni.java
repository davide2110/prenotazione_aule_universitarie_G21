/**
 * @file VistaPrenotazioni.java
 * @brief Definizione della classe VistaPrenotazioni.
 */
package gruppo.prenotazioni_aule_g21.view.prenotazioni;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @brief Gestisce l'interfaccia grafica relativa alle prenotazioni.
 */
public class VistaPrenotazioni {

    private Runnable listenerCercaDisponibilita;
    private Runnable listenerInserisciSingola;
    private Runnable listenerInserisciRicorrente;
    private Runnable listenerAggiorna;
    private Runnable listenerCancellaSingola;
    private Runnable listenerCancellaFuture;
    private Runnable listenerFiltra;

    /**
     * @brief Costruisce la vista delle prenotazioni.
     */
    public VistaPrenotazioni() {
    }

    /**
     * @brief Visualizza l'elenco delle prenotazioni.
     * @param prenotazioni Righe contenenti i dati e gli
     * identificativi delle prenotazioni.
     * @pre prenotazioni non è nullo.
     * @post L'elenco delle prenotazioni è visualizzato.
     */
    public void mostraPrenotazioni(List<List<String>> prenotazioni) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza le aule disponibili.
     * @param aule Righe contenenti i dati delle aule disponibili.
     * @pre aule non è nullo.
     * @post L'elenco delle aule disponibili è visualizzato.
     */
    public void mostraAuleDisponibili(List<List<String>> aule) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza le serie ricorrenti.
     * @param serie Righe contenenti i dati e gli identificativi
     * delle serie ricorrenti.
     * @pre serie non è nullo.
     * @post L'elenco delle serie ricorrenti è visualizzato.
     */
    public void mostraSerieRicorrenti(List<List<String>> serie) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Imposta le aule selezionabili.
     * @param aule Mappa dei codici e delle descrizioni delle aule.
     * @pre aule non è nullo.
     * @post L'elenco delle aule selezionabili è aggiornato.
     */
    public void impostaAule(Map<String, String> aule) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Imposta i docenti selezionabili.
     * @param docenti Mappa delle email e delle descrizioni dei docenti.
     * @pre docenti non è nullo.
     * @post L'elenco dei docenti selezionabili è aggiornato.
     */
    public void impostaDocenti(Map<String, String> docenti) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il codice dell'aula scelta.
     * @return Codice identificativo dell'aula.
     */
    public String getCodiceAula() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce l'email del docente scelto.
     * @return Email istituzionale del docente.
     */
    public String getEmailDocente() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce il tipo di attività.
     * @return Tipo di attività indicato dall'utente.
     */
    public String getTipoAttivita() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce la denominazione dell'attività.
     * @return Denominazione inserita dall'utente.
     */
    public String getDenominazione() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce l'inizio della prenotazione.
     * @return Data e ora di inizio.
     */
    public LocalDateTime getInizio() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce la fine della prenotazione.
     * @return Data e ora di fine.
     */
    public LocalDateTime getFine() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce la data di termine della ricorrenza.
     * @return Data di termine della serie ricorrente.
     */
    public LocalDate getDataTermine() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce l'inizio dell'intervallo di ricerca.
     * @return Data e ora di inizio dell'intervallo.
     */
    public LocalDateTime getInizioDisponibilita() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Acquisisce la fine dell'intervallo di ricerca.
     * @return Data e ora di fine dell'intervallo.
     */
    public LocalDateTime getFineDisponibilita() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce l'identificativo della prenotazione selezionata.
     * @pre Una prenotazione è stata selezionata.
     * @return Identificativo della prenotazione.
     */
    public UUID getIdPrenotazioneSelezionata() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce l'identificativo della serie selezionata.
     * @pre Una serie ricorrente è stata selezionata.
     * @return Identificativo della serie.
     */
    public UUID getIdSerieSelezionata() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il criterio di filtro selezionato.
     * @return Criterio di filtro per aula o docente.
     */
    public String getCriterioFiltro() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il valore del filtro.
     * @return Codice dell'aula o email del docente.
     */
    public String getValoreFiltro() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Richiede la conferma della cancellazione singola.
     * @return true se l'utente conferma, false altrimenti.
     */
    public boolean confermaCancellazione() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Mostra le prenotazioni future da cancellare
     * e richiede la conferma dell'utente.
     * @param prenotazioni Righe delle prenotazioni interessate.
     * @pre prenotazioni non è nullo.
     * @return true se l'utente conferma, false altrimenti.
     */
    public boolean confermaCancellazioneFuture(
            List<List<String>> prenotazioni) {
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
     * @brief Registra il listener per la ricerca delle disponibilità.
     * @param listener Listener dell'evento.
     * @post Il listener di ricerca è aggiornato.
     */
    public void onCercaDisponibilita(Runnable listener) {
        this.listenerCercaDisponibilita = listener;
    }

    /**
     * @brief Registra il listener per l'inserimento singolo.
     * @param listener Listener dell'evento.
     * @post Il listener di inserimento singolo è aggiornato.
     */
    public void onInserisciSingola(Runnable listener) {
        this.listenerInserisciSingola = listener;
    }

    /**
     * @brief Registra il listener per l'inserimento ricorrente.
     * @param listener Listener dell'evento.
     * @post Il listener di inserimento ricorrente è aggiornato.
     */
    public void onInserisciRicorrente(Runnable listener) {
        this.listenerInserisciRicorrente = listener;
    }

    /**
     * @brief Registra il listener per l'aggiornamento.
     * @param listener Listener dell'evento.
     * @post Il listener di aggiornamento è aggiornato.
     */
    public void onAggiorna(Runnable listener) {
        this.listenerAggiorna = listener;
    }

    /**
     * @brief Registra il listener per la cancellazione singola.
     * @param listener Listener dell'evento.
     * @post Il listener di cancellazione singola è aggiornato.
     */
    public void onCancellaSingola(Runnable listener) {
        this.listenerCancellaSingola = listener;
    }

    /**
     * @brief Registra il listener per la cancellazione futura.
     * @param listener Listener dell'evento.
     * @post Il listener di cancellazione futura è aggiornato.
     */
    public void onCancellaFuture(Runnable listener) {
        this.listenerCancellaFuture = listener;
    }

    /**
     * @brief Registra il listener per il filtraggio.
     * @param listener Listener dell'evento.
     * @post Il listener di filtraggio è aggiornato.
     */
    public void onFiltra(Runnable listener) {
        this.listenerFiltra = listener;
    }
}