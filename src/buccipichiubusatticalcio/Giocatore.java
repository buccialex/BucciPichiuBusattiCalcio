/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buccipichiubusatticalcio;

/**
 *
 * @author bucci.alex
 */
public class Giocatore {
    /**
     * attributi
     */
    protected String nome;
    protected String cognome;
    protected int forza;
    /**
     * costruttore del giocatore
     * @param nome nome del giocatore
     * @param cognome cognome del giocatore
     */
    public Giocatore(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
    }

    /**
     * getter forza
     * @return forza del giocatore
     */
    public int getForza() {
        return forza;
    }

    /**
     * setter forza
     * @param forza forza da applicare al giocatore
     */
    public void setForza(int forza) {
        this.forza = forza;
    }

    /**
     * getter nome
     * @return nome del giocatore
     */
    public String getNome() {
        return nome;
    }

    /**
     * setter nome
     * @param nome nome da applicare al giocatore
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * getter cognome
     * @return cognome del giocatore
     */
    public String getCognome() {
        return cognome;
    }

    /**
     * setter cognome
     * @param cognome cognome da applicare al giocatore
     */
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    /**
     * override del metodo to string per stampare gli attributi dell'oggetto
     * @return la stringa contenente gli attributi dell'oggetto
     */
    @Override
    public String toString() {
        return "Giocatore{" + "nome=" + nome + ", cognome=" + cognome + ", forza=" + forza + '}';
    }
}