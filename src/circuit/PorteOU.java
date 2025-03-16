package circuit;
/**
 * Une porte OU binaire qui hérite de la classe Composant.
 * Retourne un 1 lorsqu'au moins une entrée est mise à 1.
 * Une PorteOU est caractérisée par :
 * - Un nom et des coordonnées (hérités de Composant)
 * - Deux composants d'entrée : entree1 et entree2
 * 
 * @invariant getNom() != null && !getNom().isBlank();
 * @invariant getEntree1() != null && getEntree2() != null;
 */
public class PorteOU extends Composant {
    private Fil entree1;
    private Fil entree2;
/**
     * Initialise une nouvelle porte OU avec les caractéristiques spécifiées.
     * 
     * @param nom le nom du composant (non null et non vide)
     * @param x   la coordonnée x du composant
     * @param y   la coordonnée y du composant
     * @param entree1 Le premier composant d'entrée (non null)
     * @param entree2 Le deuxième composant d'entrée (non null)
     * 
     * @requires nom != null;
     * @requires !nom.isBlank();
     * @requires entree1 !=null && entree2 !=null
     * @ensures getNom().equals(nom);
     * @ensures getX() == x;
     * @ensures getY() == y;
     * 
     * @throws NullPointerException     si le nom est null
     * @throws NullPointerException     si entree1 ou entree2 est null
     */

    public PorteOU(String nom, double x, double y, Fil entree1, Fil entree2) {
        super(nom, x, y);
        if (entree1 == null || entree2 == null) {
        throw new NullPointerException("Les fils d'entrée ne peuvent pas être null");
        }
        this.entree1 = entree1;
        this.entree2 = entree2;
    }
    public void setEntree1(Fil f1)
    {
        this.entree1=f1;

    }
    public void setEntree2(Fil f2)
    {
        this.entree2=f2;
    }
    public Fil getEntree1() {
        return this.entree1;
    }

    public Fil getEntree2() {
        return this.entree2;
    }
    /**
     * Retourne l'état logique de la porte OU.
     * Une porte OU retourne true si au moins une des deux entrées est true.
     * 
     * @return true si une des deux entrées est actives (true), false si les deux entrées sont pas actives.
     * 
     * @pure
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
        if (a==QuBool.FALSE && b==QuBool.NOTHING){
            return QuBool.ERROR;
        }
        if (a==QuBool.NOTHING && b==QuBool.FALSE){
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
