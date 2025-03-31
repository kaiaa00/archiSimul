package circuit;
/**
 * Une porte NON unaire qui hérite de la classe Composant.
 * Inverse la valeur d'entrée. Si l'entrée est 1 (true), la sortie sera 0 (false), et inversement (1 devient un 0 et un 0 devient un 1)
 * Une PorteNON est caractérisée par :
 * Un nom et des coordonnées (hérités de Composant)
 * Un composant d'entrée : entrée.
 * 
 * @invariant getNom() != null && !getNom().isBlank();
 * @invariant getEntree() != null ;
 */
public class PorteNON extends Composant {
    private Fil entree;
/**
     * Initialise une nouvelle porte NON avec les caractéristiques spécifiées.
     * 
     * @param nom le nom du composant (non null et non vide).
     * @param x   la coordonnée x du composant
     * @param y   la coordonnée y du composant
     * @param entree Le composant d'entrée (non null)
     * 
     * @requires nom != null;
     * @requires ! Nom.isBlank() ;
     * @requires entree !=null
     * @ensures getNom().equals(nom);
     * @ensures getX() == x;
     * @ensures getY() == y;
     * @ensures getEntree() == entree;
     * 
     * @throws NullPointerException     si le nom est null
     * @throws NullPointerException     si entree est null
     */
    public PorteNON(String nom, double x, double y, Fil entree) {
        super(nom, x, y);
        if (entree == null) {
        throw new NullPointerException("Le fil d'entrée ne peut pas être null");
        }
        this.entree = entree;
    }
    /**
     * @return le fil d'entrée de la porte NON
     * @ensures  getEntree() == this.entree
     */
    public Fil getEntree() {return entree;}
    /** 
     * Évalue la sortie de la porte NON.
     * Retourne l'inverse de l'entrée : true si l'entrée est false, et false si l'entrée est true.
     * 
     * @return true si l'entrée est false, false si l'entrée est true
     * 
     * @pure
     */
    @Override
    public QuBool evaluer() {
        QuBool a=entree.getSignal();
        if (a==QuBool.ERROR || a==QuBool.NOTHING){
            return QuBool.ERROR;
        }
        if (a==QuBool.TRUE){
            return QuBool.FALSE;
        }
        else{
            return QuBool.TRUE;
        }

    }
}


