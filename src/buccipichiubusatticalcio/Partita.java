/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buccipichiubusatticalcio;

import java.util.Random;

public class Partita {
    /**
     * attributi
     */
    private Squadra s1;
    private Squadra s2;
    /**
     * costruttore della partita
     * @param s1 squadra 1 da inserire per la partita
     * @param s2 squadra 2 da inserire per la partita
     */
    public Partita(Squadra s1, Squadra s2) {
           this.s1 = s1;
           this.s2 = s2;
    }
    
    /**
     * metodo che causa un infortunio ad un giocatore randomico
     * @return il giocatore infortunato
     */
    public Giocatore infortunio() {
        Random r = new Random();
        
        
        if (r.nextInt(100) >= 3) { 
            return null; 
        }

        
        Squadra squadraColpita = r.nextBoolean() ? s1 : s2;
        
       
        Giocatore[] formazione = squadraColpita.getFormazioneGiocatori();
        int indiceCasuale = r.nextInt(11); 
        
        Giocatore g = formazione[indiceCasuale];
        
        if (g != null) {
             g.setForza(g.getForza() - 20); 
             return g; 
        }
        
        return null;
    }

    /**
     * metodo che assegna il gol alla squadra
     * @return la squadra che ha fatto gol
     */
    public Squadra gol() {
        Random r = new Random();
        int f1 = s1.getForzaTotale();
        int f2 = s2.getForzaTotale();
        int tot = f1 + f2;
        
        if (tot == 0) return null; 

        int probS1 = (f1 * 100) / tot;
        
        if (r.nextInt(100) < probS1) {
            s1.incrementaGol();
            return s1;
        } else {
            s2.incrementaGol();
            return s2;
        }
    }
    
    /**
     * getter squadra 1 
     * @return la squadra 1
     */
    public Squadra getS1() {
        return s1;
    } 
    
    /**
     * getter squadra 2
     * @return la squadra 2
     */
    public Squadra getS2()  {
        return s2;
    } 
}