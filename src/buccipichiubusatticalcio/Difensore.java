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
public class Difensore extends Giocatore {

    /**
     * costruttore difensore
     * @param nome nome del giocatore
     * @param cognome cognome del giocatore
     */
    public Difensore(String nome, String cognome) {
        super(nome, cognome);
        Random r = new Random();
        forza = r.nextInt(65, 75);
    }
}
