/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buccipichiubusatticalcio;
import java.util.*;
/**
 *
 * @author BUSATTI.MATTIA
 */
public class Portiere extends Giocatore{

    /**
     * costruttore portiere
     * @param nome nome del giocatore
     * @param cognome cognome del giocatore
     */
    public Portiere(String nome, String cognome) {
        super(nome, cognome);
        Random r = new Random();
        forza = r.nextInt(50, 61);
    } 
}
