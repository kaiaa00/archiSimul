package circuit;

public class Constante extends Composant {
    /**
    * Un composant constant représentant une valeur fixe (true ou false).
    * Une constante est caractérisée par :
    * - Un nom et des coordonnées (hérités de Composant)
    * - Une valeur booléenne fixe (true ou false)
    * 
    * @invariant getNom() != null && !getNom().isBlank();
    */

    private boolean valeur;


    /**
     * Initialise une nouvelle constante avec les caractéristiques spécifiées.
     * 
     * @param nom    le nom du composant (non null et non vide)
     * @param x      la coordonnée x du composant
     * @param y      la coordonnée y du composant
     * @param valeur la valeur booléenne fixe du composant
     * 
     * @requires nom != null;
     * @requires !nom.isBlank();
     * @ensures getNom().equals(nom);
     * @ensures getX() == x;
     * @ensures getY() == y;
    */
    public Constante(String nom, double x, double y, boolean valeur) {
        super(nom, x, y);
        this.valeur = valeur;
    }

    /**
     * retourne toujours la valeur fixe de la constante
     * 
     * @return la valeur booléenne de la constante
     * 
     * @pure
     */

    @Override
    public boolean evaluer() {
        return valeur;
    }
}
