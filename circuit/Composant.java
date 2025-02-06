package app;
/**
 * Une classe abstraite Composant caractérisé par un nom et des coordonnées (x, y) dans le plan ArchSimul.
 * 
 * @invariant getNom() != null;
 * @invariant !getNom().isBlank();
 */
abstract class Composant {
    private String nom;
    private int x, y; 
    /**
     * Initialise un nouveau composant avec les caractéristiques spécifiées.
     * 
     * @param nom le nom du composant (non null et non vide)
     * @param x   la coordonnée x du composant
     * @param y   la coordonnée y du composant
     * 
     * @requires nom != null;
     * @requires !nom.isBlank();
     * @ensures getNom().equals(nom);
     * @ensures getX() == x;
     * @ensures getY() == y;
     * 
     * @throws NullPointerException     si le nom est null
     */

    public Composant(String nom, int x, int y) {
        this.nom = nom;
        this.x = x;
        this.y = y;
    }
    /**
     * Renvoie le nom de ce composant.
     * 
     * @return le nom non vide du composant
     * 
     * @pure
     */
    public String getNom() {
        return nom;
    }
     /**
     * Renvoie la coordonnée x de ce composant.
     * 
     * @return la coordonnée x
     * 
     * @pure
     */

    public int getX() {
        return x;
    }
    /**
     * Renvoie la coordonnée y de ce composant.
     * 
     * @return la coordonnée y
     * 
     * @pure
     */
    public int getY() {
        return y;
    }
    /**
    * Méthode abstraite qui évalue l'état logique du composant en fonction de ses entrées et retourne le résultat.
    * 
    * @return true si le composant est activé en fonction des entrées, false sinon.
    * 
    * @pure
    */
    public abstract boolean evaluer();
    

}
