package circuit;
import java.util.*;

/**
 * Représente un fil connectant des composants, capable de propager
 * un signal logique (QuBool) entre ses sources et destinations.
 * @invariant  source != null
 * @invariant destination != null
 * @invariant  signal != null
 */
public class Fil {
    private List<Composant> source;
    private List<Composant> destination;
    private QuBool signal;

    /**
     * Crée un fil sans connexions, avec un signal initialisé à QuBool.NOTHING.
     * @requires  getSource().isEmpty()
     * @requires  getDestination().isEmpty()
     * @requires  getSignal() == QuBool.NOTHING
     */
    public Fil() {
        this.source = new ArrayList<>();
        this.destination = new ArrayList<>();
        this.signal=QuBool.NOTHING;
    }

    /**
     *  Ajoute un composant source au fil.
     * @param c   composant émetteur du signal
     * @requires  c != null
     * @ensures   getSource().contains(c)
     * @throws NullPointerException si le composant est null
     */
    public void ajouterSource(Composant c){
        source.add(c);
    }
    /**
     * Ajoute un composant destination au fil.
     *
     * @param c Composant receveur du signal
     * @requires  c != null
     * @ensures  getDestination().contains(c)
     * @throws NullPointerException si le composant est null
     */
    public void ajouterDestination(Composant c){
        destination.add(c);
    }
    /**
     * @return Liste modifiable des composants sources
     *
     */
    public List<Composant> getSource() {
        return source;
    }
   /**
    * @return Liste modifiable des composants destinations
    */
    public List<Composant> getDestination() {
        return destination;
    }
    /**
     * @return Signal actuel propagé par le fil
     */
    public QuBool getSignal() {
        return signal;
    }
    /**
     * Définit le signal propagé par le fil.
     *
     * @param s Nouveau signal du fil
     * @requires s != null
     * @ensures  getSignal() == s
     * @throws NullPointerException si le signal est null
     */
    public void setSignal(QuBool s){
        signal=s;
    }
    /**
     * Affiche dans la console l'état complet du fil :
     * - Liste des sources
     * - Liste des destinations
     * - Valeur actuelle du signal
     *
     * @ensures  Affiche une représentation textuelle sur System.out
     */
    public void afficherFil() {
        StringBuilder sources = new StringBuilder();
        for (Composant c : source) {
            sources.append(c.getNom());
            sources.append(", ");
        }

        StringBuilder destinations = new StringBuilder();
        for (Composant c : destination) {
            destinations.append(c.getNom());
            destinations.append(", ");
        }

        System.out.println("Fil de [" + (sources.isEmpty() ? "Aucune source" : sources) + 
                       "] vers [" + (destinations.isEmpty() ? "Aucune destination" : destinations) + 
                       "] son Signal: " + getSignal());
    }
}

