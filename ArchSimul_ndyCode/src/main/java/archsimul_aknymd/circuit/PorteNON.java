package circuit;

import java.io.Serializable;

/**
 *
 */
public class PorteNON extends Composant implements Serializable{
    private Fil entree;

    /**
     *
     * @param nom
     * @param x
     * @param y
     * @param entree
     */
    public PorteNON(String nom, double x, double y, Fil entree) {
        super(nom, x, y);
        if (entree == null) {
            throw new NullPointerException("Le fil d'entrée ne peut pas être null");
        }
        this.entree = entree;
    }

    /**
     *
     * @return
     */
    public  Fil getEntree()
    {
        return this.entree;
    }

    /**
     *
     * @return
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


