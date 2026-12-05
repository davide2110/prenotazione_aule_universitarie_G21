/**
 * @file Docente.java
 * @brief Definizione della classe Docente.
 */
package gruppo.prenotazioni_aule_g21.model.dati;

/**
 * @brief Rappresenta un docente universitario.
 * @invariant L'email, il nome e il cognome non sono nulli o vuoti.
 */
public class Docente {

    private String email;
    private String nome;
    private String cognome;

    /**
     * @brief Costruisce un nuovo docente.
     * @param email Indirizzo email istituzionale del docente.
     * @param nome Nome del docente.
     * @param cognome Cognome del docente.
     * @pre L'email, il nome e il cognome non sono nulli o vuoti.
     * @post Il docente è inizializzato con i dati forniti.
     */
    public Docente(String email, String nome, String cognome) {
        this.email = email;
        this.nome = nome;
        this.cognome = cognome;
    }

    /**
     * @brief Restituisce l'email del docente.
     * @return Indirizzo email istituzionale.
     */
    public String getEmail() {
        return email;
    }

    /**
     * @brief Restituisce il nome del docente.
     * @return Nome del docente.
     */
    public String getNome() {
        return nome;
    }

    /**
     * @brief Restituisce il cognome del docente.
     * @return Cognome del docente.
     */
    public String getCognome() {
        return cognome;
    }
}