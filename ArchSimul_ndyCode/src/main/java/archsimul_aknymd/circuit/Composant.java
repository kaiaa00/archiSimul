package circuit;

import java.io.Serializable;

/**
 *
 */
public abstract class Composant implements Serializable{
    private String nom;
    private double x, y;

    /**
     *
     * @param nom
     * @param x
     * @param y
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
     *
     * @return
     */
    public String getNom() {
        return nom;
    }

    /**
     *
     * @return
     */
    public double getX() {
        return x;
    }

    /**
     *
     * @return
     */
    public double getY() {
        return y;
    }

    /**
     *
     * @param x
     */
    public void setX(double x){
        this.x=x;
    }

    /**
     *
     * @param y
     */
    public void setY(double y){
        this.y=y;
    }

    /**
     *
     * @return
     */
    public abstract QuBool evaluer();


}
