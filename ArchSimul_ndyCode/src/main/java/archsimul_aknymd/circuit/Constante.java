package circuit;
import java.util.*;

import java.io.Serializable;

/**
 *
 */
public class Constante extends Composant implements Serializable{

    private boolean valeur_user;
    private QuBool valeur;
    private  Fil sortie ;

    /**
     *
     * @param nom
     * @param x
     * @param y
     * @param val_user
     * @param sortie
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
     *
     * @return
     */
    public Fil getSortie()
    {
        return sortie;
    }

    /**
     *
     * @return
     */
    @Override
    public QuBool evaluer() {
        sortie.setSignal(valeur);
        return valeur;
    }
}

