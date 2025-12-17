package buccipichiubusatticalcio;

/**
 *
 * @author bucci.alex
 */
public class Squadra {
    private String nome;
    private Giocatore[] formazioneGiocatori;
    private int nGol; 

    /**
     * costruttore squadra
     * @param nome nome da applicare alla squadra
     */
    public Squadra(String nome) {
        this.nome = nome;
        this.formazioneGiocatori = new Giocatore[11]; 
        this.nGol = 0;
    }
    
    /**
     * metodo che aggiunge un giocatore alla squadra
     * @param giocatore giocatore da aggiungere
     * @param posizione posizione dove inserire il giocatore
     */
    public void aggiungiGiocatore(Giocatore giocatore, int posizione){
        if (posizione >= 0 && posizione < formazioneGiocatori.length) {
            formazioneGiocatori[posizione] = giocatore;
        }
    }
    
    /**
     * getter forza totale della squadra
     * @return forza totale
     */
    public int getForzaTotale(){
        int forzaTot = 0;
        for (Giocatore giocatore: formazioneGiocatori){
               // controllo null per evitare crash se la squadra non è completa
               if(giocatore != null) {
                   forzaTot = forzaTot + giocatore.getForza();
               }
        }
        return forzaTot;
    }

    /**
     * getter nome della squadra
     * @return nome della squadra
     */
    public String getNome() {
        return nome;
    }

    /**
     * metodo per incrementare il contatore dei gol di 1
     */
    public void incrementaGol() {
        this.nGol++;
    }

    /**
     * getter del numero di gol della squadra
     * @return numero di gol
     */
    public int getnGol() {
        return nGol;
    }
    
    /**
     * getter della formazione dei giocatori
     * @return i giocatori della squadra sotto forma di array
     */
    public Giocatore[] getFormazioneGiocatori() {
        return formazioneGiocatori;
    }
}