package circuit;

import java.io.Serializable;

/**
 * La classe abstraite Composant représente un composant sérialisable
 * avec un nom et des coordonnées (x, y). Elle implémente l'interface
 * "Serializable" pour permettre la sérialisation des objets.
 *
 * Un composant est caractérisé par :
 *
 *  Un nom non null et non vide.
 *  Des coordonnées x et y de type double.
 *
 *
 * Les sous-classes doivent implémenter la méthode evaluer pour
 * fournir une logique spécifique d'évaluation.
 */

public abstract class Composant implements Serializable{
    private String nom;
    private double x, y;
    /**
     * Constructeur de la classe "Composant".
     *
     * @param nom Le nom du composant, ne doit pas être null ou vide.
     * @param x La coordonnée x du composant.
     * @param y La coordonnée y du composant.
     * @throws NullPointerException Si le nom est null.
     * @throws IllegalArgumentException Si le nom est vide ou blanc.
     */

    public Composant(String nom, double x, double y) {
        if (nom == null) {
            throw new NullPointerException("Le nom ne peut pas être null");
        }
        if (nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide ou blanc");
        }
        this.nom = nom;
        this.x = x;
        this.y = y;
    }
    /**
     * Retourne le nom du composant.
     *
     * @return Le nom du composant.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne la coordonnée x du composant.
     *
     * @return La coordonnée x du composant.
     */
    public double getX() {
        return x;
    }

    /**
     * Retourne la coordonnée y du composant.
     *
     * @return La coordonnée y du composant.
     */
    public double getY() {
        return y;
    }
    /**
     * Définit la coordonnée x du composant.
     *
     * @param x La nouvelle coordonnée x.
     */
    public void setX(double x){
        this.x=x;
    }

    /**
     * Définit la coordonnée y du composant.
     *
     * @param y La nouvelle coordonnée y.
     */
    public void setY(double y){
        this.y=y;
    }

    /**
     * Méthode abstraite à implémenter par les sous-classes pour évaluer le composant.
     *
     * @return Un objet de type "QuBool" représentant le résultat de l'évaluation.
     */
    public abstract QuBool evaluer();


}
