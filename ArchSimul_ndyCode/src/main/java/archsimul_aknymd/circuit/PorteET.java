package circuit;

import java.io.Serializable;

/**
 * La classe "PorteET" représente une porte logique ET
 * dans un circuit. Elle hérite de la classe "Composant"
 * et implémente l'interface Serializable pour permettre
 * la sérialisation des objets.
 *
 * Une porte ET est caractérisée par :
 *
 *   Deux fils d'entrée qui fournissent les signaux à évaluer.
 *
 *
 * La porte ET retourne TRUE uniquement si les deux
 * signaux d'entrée sont TRUE. Si l'un des signaux est
 * FALSE, elle retourne FALSE. Si l'un des
 * signaux est ERROR ou NOTHING, elle retourne ERROR.
 */

public class PorteET extends Composant implements Serializable {
    private Fil entree1;
    private Fil entree2;

    /**
     * Constructeur de la classe "PorteET"
     *
     * @param nom Le nom du composant.
     * @param x La coordonnée x du composant.
     * @param y La coordonnée y du composant.
     * @param entree1 Le premier fil d'entrée associé à cette porte ET.
     * @param entree2 Le second fil d'entrée associé à cette porte ET.
     * @throws NullPointerException Si l'un des fils d'entrée est null.
     */
    public PorteET(String nom, double x, double y, Fil entree1, Fil entree2) {
        super(nom, x, y);
        if (entree1 == null || entree2 == null) {
            throw new NullPointerException("Les fils d'entrée ne peuvent pas être null");
        }
        this.entree1 = entree1;
        this.entree2 = entree2;
    }

    /**
     * Retourne le premier fil d'entrée associé à cette porte ET.
     *
     * @return Le premier fil d'entrée.
     */
    public Fil getEntree1() {
        return this.entree1;
    }

    /**
     * Retourne le second fil d'entrée associé à cette porte ET.
     *
     * @return Le second fil d'entrée.
     */
    public Fil getEntree2() {
        return this.entree2;
    }

    /**
     * Évalue la porte ET en fonction des signaux des deux fils d'entrée.
     *
     * @return Le résultat de l'opération ET de type "QuBool" selon la spécification fournie
     */
    @Override
    public QuBool evaluer() {
        QuBool a=entree1.getSignal();
        QuBool b=entree2.getSignal();
        if (a==QuBool.ERROR || b==QuBool.ERROR){
            return QuBool.ERROR;
        }
        if(b==QuBool.FALSE || a==QuBool.FALSE ){
            return QuBool.FALSE;
        }
        if(a==QuBool.NOTHING || b==QuBool.NOTHING){
            return QuBool.ERROR;
        }

        return QuBool.TRUE;
    }
}
