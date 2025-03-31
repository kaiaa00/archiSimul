package circuit;

/**
 * Une porte ET binaire qui hérite de la classe Composant.
 * Retourne une valeur haute lorsque les deux entrées ont une valeur haute.
 * Une PorteET est caractérisée par :
 * Un nom et des coordonnées (hérités de Composant)
 * Deux composants d'entrée : entree1 et entree2.
 * 
 * @invariant getNom() != null && !getNom().isBlank();
 * @invariant getEntree1() != null && getEntree2() != null;
 */
public class PorteET extends Composant {
    private Fil entree1;
    private Fil entree2;
 /**
     * Initialise une nouvelle porte ET avec les caractéristiques spécifiées.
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
     * 
     * @throws NullPointerException     si le nom est null
     * @throws NullPointerException     si entree1 ou entree2 est null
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
     * @return le fil d'entrée 1 de la porte ET
     * @ensures  getEntree1() == this.entree1
     */
    public Fil getEntree1() {return entree1;}
    /**
     * @return le fil d'entrée 2 de la porte ET
     * @ensures  getEntree1() == this.entree2
     */
    public Fil getEntree2() {return entree2;}
    /**
     * Retourne l'état logique de la porte ET.
     * Une porte ET retourne true si et seulement si ses deux entrées sont true.
     * 
     * @return true si les deux entrées sont actives (true), false sinon.
     * 
     * @pure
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
