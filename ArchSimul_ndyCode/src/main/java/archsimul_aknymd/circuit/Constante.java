package circuit;
import java.util.*;

import java.io.Serializable;

/**
 * La classe "Constante" représente un composant constant
 * avec une valeur fixe ( une source de signal ) . Elle hérite de la classe "Composant"
 * et implémente l'interface "Serializable" pour permettre
 * la sérialisation des objets.
 *
 * Une constante est caractérisée par :
 *
 *   Une valeur booléenne définie par l'utilisateur.
 *   Une valeur de type "QuBool"dérivée de la valeur utilisateur.
 *   Un fil de sortie pour propager le signal.
 *
 */
public class Constante extends Composant implements Serializable{

    private boolean valeur_user;
    private QuBool valeur;
    private  Fil sortie ;

    /**
     * Constructeur de la classe "Constante" :
     *
     * @param nom Le nom du composant.
     * @param x La coordonnée x du composant.
     * @param y La coordonnée y du composant.
     * @param val_user La valeur booléenne définie par l'utilisateur.
     * @param sortie Le fil de sortie associé à cette constante.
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

    /**
     * Retourne le fil de sortie associé à cette constante.
     * (celui qui va transmettre le signal)
     * @return Le fil de sortie.
     */
    public Fil getSortie()
    {
        return sortie;
    }

    /**
     * Évalue la constante et définit le signal du fil de sortie.
     *
     * @return La valeur de type "QuBool" associée à cette constante.
     */
    @Override
    public QuBool evaluer() {
        sortie.setSignal(valeur);
        return valeur;
    }
}

