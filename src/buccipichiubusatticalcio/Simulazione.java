package buccipichiubusatticalcio;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author bucci.alex
 */
public class Simulazione {

    /**
     * attributi
     */
    private final Scanner input;
    private String nomeGiocatore;
    private String cognomeGiocatore;
    private Squadra s1;
    private Squadra s2;

    /**
     * costruttore
     */
    public Simulazione() {
        input = new Scanner(System.in);
    }

    /**
     * metodo che prende in input gli attributi che avrà il giocatore
     *
     * @param ruolo ruolo del giocatore
     */
    public void chiediInfoGiocatore(String ruolo) {
        System.out.println("--- Inserimento " + ruolo + " ---");
        System.out.println("Inserisci il nome: ");
        nomeGiocatore = input.nextLine();
        System.out.println("Inserisci il cognome: ");
        cognomeGiocatore = input.nextLine();
    }

    /**
     * metodo di creazione delle quadre
     */
    public void creaSquadre() {
        // creazione squadra 1
        System.out.println("Inserire nome Squadra 1: ");
        s1 = new Squadra(input.nextLine());

        System.out.println("GIOCATORI SQUADRA: " + s1.getNome());
        riempiSquadra(s1);

        // creazione squadra 2
        System.out.println("Inserire nome Squadra 2: ");
        s2 = new Squadra(input.nextLine());

        System.out.println("GIOCATORI SQUADRA: " + s2.getNome());
        riempiSquadra(s2);
    }

    /**
     * metodo che riempe la squadra con i giocatori
     *
     * @param s squadra da riempire
     */
    private void riempiSquadra(Squadra s) {
        for (int i = 0; i < 11; i++) {
            Giocatore g;

            if (i < 3) {
                chiediInfoGiocatore("Attaccante");
                g = new Attaccante(nomeGiocatore, cognomeGiocatore);
            } else if (i >= 3 && i < 8) {
                chiediInfoGiocatore("Centrocampista");
                g = new Centrocampista(nomeGiocatore, cognomeGiocatore);
            } else if (i >= 8 && i < 10) {
                chiediInfoGiocatore("Difensore");
                g = new Difensore(nomeGiocatore, cognomeGiocatore);
            } else {
                chiediInfoGiocatore("Portiere");
                g = new Portiere(nomeGiocatore, cognomeGiocatore);
            }

            s.aggiungiGiocatore(g, i);

        }
    }

    /**
     * metodo che avvia il programma
     */
    public void avvia() {

        creaSquadre();

        Partita p = new Partita(s1, s2);
        Random random = new Random();

        System.out.println("\n--- INIZIO PARTITA ---\n");

        for (int minuto = 1; minuto <= 90; minuto++) {

            Giocatore inf = p.infortunio();
            if (inf != null) {
                System.out.println("Minuto " + minuto + ": INFORTUNIO! "
                        + inf.getNome() + " " + inf.getCognome() + " perde forza.");
            }

            if (random.nextInt(20) == 0) {
                Squadra goleador = p.gol();
                System.out.println("Minuto " + minuto + ": GOL!!! Ha segnato " + goleador.getNome());
            }
        }

        System.out.println("\n--- FINE PARTITA ---");
        System.out.println("Risultato: " + s1.getNome() + " " + s1.getnGol() + " - "
                + s2.getnGol() + " " + s2.getNome());

        if (s1.getnGol() > s2.getnGol()) {
            System.out.println("Vince: " + s1.getNome());
        } else if (s2.getnGol() > s1.getnGol()) {
            System.out.println("Vince: " + s2.getNome());
        } else {
            System.out.println("Pareggio!");
        }
    }
}
