/**
 * @file Aula.java
 * @brief Definizione della classe Aula.
 */
package gruppo.prenotazioni_aule_g21.model.dati;

/**
 * @brief Rappresenta un'aula universitaria.
 * @invariant Il codice e il nome non sono nulli o vuoti.
 * @invariant La capienza è positiva.
 */
public class Aula {

    private String codice;
    private String nome;
    private String edificio;
    private int piano;
    private int capienza;

    /**
     * @brief Costruisce una nuova aula.
     * @param codice Codice identificativo dell'aula.
     * @param nome Nome dell'aula.
     * @param edificio Edificio in cui si trova l'aula.
     * @param piano Piano in cui si trova l'aula.
     * @param capienza Capienza dell'aula.
     * @pre Il codice e il nome non sono nulli o vuoti.
     * @pre capienza > 0.
     * @post L'aula è inizializzata con i dati forniti.
     */
    public Aula(String codice, String nome, String edificio, int piano, int capienza) {
        this.codice = codice;
        this.nome = nome;
        this.edificio = edificio;
        this.piano = piano;
        this.capienza = capienza;
    }

    /**
     * @brief Restituisce il codice dell'aula.
     * @return Codice identificativo dell'aula.
     */
    public String getCodice() {
        return codice;
    }

    /**
     * @brief Restituisce il nome dell'aula.
     * @return Nome dell'aula.
     */
    public String getNome() {
        return nome;
    }

    /**
     * @brief Restituisce l'edificio dell'aula.
     * @return Edificio dell'aula.
     */
    public String getEdificio() {
        return edificio;
    }

    /**
     * @brief Restituisce il piano dell'aula.
     * @return Piano dell'aula.
     */
    public int getPiano() {
        return piano;
    }

    /**
     * @brief Restituisce la capienza dell'aula.
     * @return Capienza dell'aula.
     */
    public int getCapienza() {
        return capienza;
    }
}