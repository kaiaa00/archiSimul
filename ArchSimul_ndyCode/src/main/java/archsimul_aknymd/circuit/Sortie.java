package circuit;
import java.util.*;

import java.io.Serializable;

/**
 *
 */
public class Sortie extends Composant implements Serializable{
    private Fil entree;

    /**
     *
     * @param nom
     * @param x
     * @param y
     * @param entree
     */
    public Sortie(String nom, double x, double y, Fil entree) {
        super(nom, x, y);
        if (entree == null) {
            throw new NullPointerException("Le fil d'entrée ne peut pas être null");
        }
        this.entree=entree;

    }

    /**
     *
     * @param entree
     */
    public void setEntree(Fil entree) {
        this.entree = entree;
    }

    /**
     *
     * @return
     */
    public Fil getEntree()
    {
        return  this.entree;
    }

    /**
     *
     * @return
     */
    @Override
    public QuBool evaluer() {
        return entree.getSignal();
    }
}
