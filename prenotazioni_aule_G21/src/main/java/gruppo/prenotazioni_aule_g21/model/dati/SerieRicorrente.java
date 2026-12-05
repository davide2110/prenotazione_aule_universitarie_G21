/**
 * @file SerieRicorrente.java
 * @brief Definizione della classe SerieRicorrente.
 */
package gruppo.prenotazioni_aule_g21.model.dati;

import java.util.UUID;
import java.time.LocalDate;

/**
 * @brief Rappresenta una serie di prenotazioni con ricorrenza settimanale.
 * @invariant L'identificativo e la data di termine non sono nulli.
 */
public class SerieRicorrente {

    private UUID identificativo;
    private LocalDate dataTermine;

    /**
     * @brief Costruisce una nuova serie ricorrente.
     * @param identificativo Identificativo della serie.
     * @param dataTermine Data di termine della ricorrenza.
     * @pre L'identificativo e la data di termine non sono nulli.
     * @post La serie è inizializzata con i dati forniti.
     */
    public SerieRicorrente(UUID identificativo, LocalDate dataTermine) {
        this.identificativo = identificativo;
        this.dataTermine = dataTermine;
    }

    /**
     * @brief Restituisce l'identificativo della serie.
     * @return Identificativo della serie ricorrente.
     */
    public UUID getIdentificativo() {
        return identificativo;
    }

    /**
     * @brief Restituisce la data di termine della ricorrenza.
     * @return Data di termine della serie.
     */
    public LocalDate getDataTermine() {
        return dataTermine;
    }
}