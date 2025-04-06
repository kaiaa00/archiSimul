package circuit;
import java.util.*;

import java.io.Serializable;

/**
 * La classe "Sortie" représente le composant terminal d'un circuit logique.
 * Elle hérite de la classe "Composant" et implémente l'interface "Serializable"
 * pour permettre la sérialisation des objets.
 *
 * La sortie sert à récupérer le résultat final du circuit logique.
 * Elle ne change pas le signal : elle fait juste "lire" ou recevoir ce signal
 * à partir d’un seul fil d’entrée.
 *
 * Caractéristiques :
 *
 *   Un unique fil d'entrée qui transporte le signal logique final du circuit.
 *   Elle ne possède pas de fil de sortie : elle marque la fin du traitement du signal.
 *
 */
public class Sortie extends Composant implements Serializable{
    private Fil entree;

    /**
     * Constructeur de la classe "Sortie".
     *
     * @param nom Le nom du composant.
     * @param x La coordonnée x du composant.
     * @param y La coordonnée y du composant.
     * @param entree Le fil d'entrée associé à cette sortie.
     * @throws NullPointerException Si le fil d'entrée est null.
     */
    public Sortie(String nom, double x, double y, Fil entree) {
        super(nom, x, y);
        if (entree == null) {
            throw new NullPointerException("Le fil d'entrée ne peut pas être null");
        }
        this.entree=entree;

    }

    /**
     * Définit le fil d'entrée pour cette sortie.
     *
     * @param entree Le nouveau fil d'entrée.
     */
    public void setEntree(Fil entree) {
        this.entree = entree;
    }

    /**
     * Retourne le fil d'entrée associé à cette sortie.
     *
     * @return Le fil d'entrée.
     */
    public Fil getEntree()
    {
        return  this.entree;
    }

    /**
     * Évalue la sortie en retournant le signal du fil d'entrée.
     *
     * @return Le signal du fil d'entrée de type "QuBool"
     */
    @Override
    public QuBool evaluer() {
        return entree.getSignal();
    }
}
