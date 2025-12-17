/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buccipichiubusatticalcio;

import java.util.Random;

/**
 *
 * @author BUSATTI.MATTIA
 */
public class Attaccante extends Giocatore{

    /**
     * costruttore attaccante
     * @param nome nome del giocatore
     * @param cognome cognome del giocatore
     */
    public Attaccante(String nome, String cognome) {
        super(nome, cognome);
        Random r = new Random();
        forza = r.nextInt(75, 85);
    }
    
}
