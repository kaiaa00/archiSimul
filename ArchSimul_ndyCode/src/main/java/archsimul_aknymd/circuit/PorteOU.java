package circuit;

import java.io.Serializable;

/**
 * La classe "PorteOU" représente une porte logique OU
 * dans un circuit. Elle hérite de la classe "Composant"
 * et implémente l'interface Serializable pour permettre
 * la sérialisation des objets.
 *
 * Une porte OU est caractérisée par :
 *
 *   Deux fils d'entrée qui fournissent les signaux à évaluer.
 *
 *
 * La porte OU retourne TRUE si au moins un des signaux
 * d'entrée est TRUE. Si les deux signaux sont FALSE,
 * elle retourne FALSE. Si un des signaux est ERROR,
 * elle retourne ERROR.
 */
public class PorteOU extends Composant implements Serializable{
    private Fil entree1;
    private Fil entree2;

    /**
     * Constructeur de la classe "PorteOU".
     *
     * @param nom Le nom du composant.
     * @param x La coordonnée x du composant.
     * @param y La coordonnée y du composant.
     * @param entree1 Le premier fil d'entrée associé à cette porte OU.
     * @param entree2 Le second fil d'entrée associé à cette porte OU.
     * @throws NullPointerException Si l'un des fils d'entrée est null.
     */
    public PorteOU(String nom, double x, double y, Fil entree1, Fil entree2) {
        super(nom, x, y);
        if (entree1 == null || entree2 == null) {
            throw new NullPointerException("Les fils d'entrée ne peuvent pas être null");
        }
        this.entree1 = entree1;
        this.entree2 = entree2;
    }

    /**
     * Retourne le premier fil d'entrée associé à cette porte OU.
     *
     * @return Le premier fil d'entrée.
     */
    public Fil getEntree1() {
        return this.entree1;
    }

    /**
     * Retourne le second fil d'entrée associé à cette porte OU.
     *
     * @return Le second fil d'entrée.
     */
    public Fil getEntree2() {
        return this.entree2;
    }

    /**
     * Évalue la porte OU en fonction des signaux des deux fils d'entrée.
     *
     * @return Le résultat de l'opération OU de type "QuBool".
     */
    @Override
    public QuBool evaluer() {
        QuBool a=entree1.getSignal();
        QuBool b=entree2.getSignal();
        if(a==QuBool.TRUE || b==QuBool.TRUE){
            return QuBool.TRUE;
        }
        if(a==QuBool.ERROR || b==QuBool.ERROR){
            return QuBool.ERROR;
        }
        if (a==QuBool.NOTHING && b==QuBool.NOTHING){
            return QuBool.ERROR;
        }
        else{
            return QuBool.FALSE;
        }

    }


}
