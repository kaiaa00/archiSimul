package circuit;

import java.io.Serializable;

/**
 *
 */
public class PorteOU extends Composant implements Serializable{
    private Fil entree1;
    private Fil entree2;

    /**
     *
     * @param nom
     * @param x
     * @param y
     * @param entree1
     * @param entree2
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
     *
     * @return
     */
    public Fil getEntree1() {
        return this.entree1;
    }

    /**
     *
     * @return
     */
    public Fil getEntree2() {
        return this.entree2;
    }

    /**
     *
     * @return
     */
    @Override
    public QuBool evaluer() {
        QuBool a=entree1.getSignal();
        QuBool b=entree2.getSignal();
        if(a==QuBool.ERROR || b==QuBool.ERROR){
            return QuBool.ERROR;
        }
        if(a==QuBool.TRUE || b==QuBool.TRUE){
            return QuBool.TRUE;
        }
        if (a==QuBool.NOTHING && b==QuBool.NOTHING){
            return QuBool.NOTHING;
        }
        else{
            return QuBool.FALSE;
        }

    }

}
