package circuit;
import java.util.*;

import java.io.Serializable;


public class Constante extends Composant implements Serializable{
    /**
     * Un composant constant représentant une valeur fixe (true ou false).
     * Une constante est caractérisée par :
     * - Un nom et des coordonnées (hérités de Composant)
     * - Une valeur booléenne fixe (true ou false)
     *
     * @invariant getNom() != null && !getNom().isBlank();
     */

    private boolean valeur_user;
    private QuBool valeur;
    private  Fil sortie ;

    /**
     * Initialise une nouvelle constante avec les caractéristiques spécifiées.
     *
     * @param nom    le nom du composant (non null et non vide)
     * @param x      la coordonnée x du composant
     * @param y      la coordonnée y du composant

     *
     * @requires nom != null;
     * @requires !nom.isBlank();
     * @ensures getNom().equals(nom);
     * @ensures getX() == x;
     * @ensures getY() == y;
     */
    public Constante(String nom, double x, double y, boolean val_user,Fil sortie) {
        super(nom, x, y);
        this.valeur_user=val_user;
        if (valeur_user){
            this.valeur=QuBool.TRUE;
        }
        else{
            this.valeur=QuBool.FALSE;
        }
        this.sortie=sortie;
    }
    public Fil getSortie()
    {
        return sortie;
    }
    /**
     * retourne toujours la valeur fixe de la constante
     *
     * @return la valeur de la constante
     *
     * @pure
     */

    @Override
    public QuBool evaluer() {
        sortie.setSignal(valeur);
        return valeur;
    }
}

