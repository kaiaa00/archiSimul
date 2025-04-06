package circuit;

import java.io.Serializable;

/**
 * La classe "PorteNON" représente une porte logique NON
 * dans un circuit. Elle hérite de la classe "Composant"
 * et implémente l'interface Serializable pour permettre
 * la sérialisation des objets.
 *
 * Une porte NON est caractérisée par :
 *
 *   Un fil d'entrée qui fournit le signal à inverser.
 */

public class PorteNON extends Composant implements Serializable{
    private Fil entree;

    /**
     * Constructeur de la classe "PorteNON".
     *
     * @param nom Le nom du composant.
     * @param x La coordonnée x du composant.
     * @param y La coordonnée y du composant.
     * @param entree Le fil d'entrée associé à cette porte NON.
     * @throws NullPointerException Si le fil d'entrée est null.
     */
    public PorteNON(String nom, double x, double y, Fil entree) {
        super(nom, x, y);
        if (entree == null) {
            throw new NullPointerException("Le fil d'entrée ne peut pas être null");
        }
        this.entree = entree;
    }

    /**
     * Retourne le fil d'entrée associé à cette porte NON.
     *
     * @return Le fil d'entrée.
     */
    public  Fil getEntree()
    {
        return this.entree;
    }

    /**
     * Évalue la porte NON en inversant le signal du fil d'entrée.
     *
     * @return Le signal inversé de type "QuBool".
     * (selon la spécification fournie)
     */
    @Override
    public QuBool evaluer() {

        QuBool a=entree.getSignal();
        if (a==QuBool.ERROR || a==QuBool.NOTHING){
            return QuBool.ERROR;
        }
        if (a==QuBool.FALSE){
            return QuBool.TRUE;
        }
        else{
            return QuBool.FALSE;
        }

    }
}


