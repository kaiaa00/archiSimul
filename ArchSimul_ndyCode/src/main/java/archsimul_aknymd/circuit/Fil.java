package circuit;


import java.util.*;

import java.io.Serializable;

/**
 * La classe Fil représente un fil sérialisable qui connecte
 * des composants sources à des composants de destination. Elle implémente
 * l'interface "Serializable" pour permettre la sérialisation
 * des objets.
 *
 * Un fil est caractérisé par :
 *
 *   Une liste de composants sources.
 *   Une liste de composants de destination.
 *   Un signal de type "QuBool".
 *   Des index d'entrée et de sortie pour gérer les connexions.
 *
 */
public class Fil implements Serializable{
    private List<Composant> source;
    private List<Composant> destination;
    private QuBool signal;

    /**
     * Constructeur par défaut de la classe Fil :
     * Initialise les listes de sources et de destinations et
     * définit le signal à "QuBool.NOTHING".
     */
    public Fil() {
        this.source = new ArrayList<>();
        this.destination = new ArrayList<>();
        this.signal=QuBool.NOTHING;
    }

    /**
     * Ajoute un composant à la liste des sources.
     *
     * @param c Le composant à ajouter en tant que source.
     */
    public void ajouterSource(Composant c){
        source.add(c);
    }

    /**
     * Ajoute un composant à la liste des destinations.
     *
     * @param c Le composant à ajouter en tant que destination.
     */
    public void ajouterDestination(Composant c){
        destination.add(c);
    }

    /**
     * Retourne la liste des composants sources.
     *
     * @return La liste des composants sources.
     */
    public List<Composant> getSource() {
        return source;
    }

    /**
     * Retourne la liste des composants de destination.
     *
     * @return La liste des composants de destination.
     */
    public List<Composant> getDestination() {
        return destination;
    }
    /*
    private int entreeIndex = -1;
    private int sortieIndex = -1;

    /**
     * Définit l'index d'entrée pour le fil.
     *
     * @param index L'index d'entrée.
     *
    public void setEntreeIndex(int index) {
        this.entreeIndex = index;
    }

    /**
     * Définit l'index de sortie pour le fil.
     *
     * @param index L'index de sortie.
     *
    public void setSortieIndex(int index) {
        this.sortieIndex = index;
    }

    /**
     * Retourne l'index d'entrée du fil.
     *
     * @return L'index d'entrée.
     *
    public int getEntreeIndex() {
        return entreeIndex;
    }

    /**
     * Retourne l'index de sortie du fil.
     *
     * @return L'index de sortie.
     *
    public int getSortieIndex() {
        return sortieIndex;
    }

    /**
     * Retourne le signal associé au fil.
     *
     * @return Le signal de type <code>QuBool</code>.
     */

    public QuBool getSignal() {
        return signal;
    }

    /**
     * Définit le signal pour le fil.
     *
     * @param s Le nouveau signal de type <code>QuBool</code>.
     */
    public void setSignal(QuBool s){
        signal=s;
    }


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


