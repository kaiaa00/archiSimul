package circuit;
public abstract class Composant {
    private String nom;
    private int x, y; 

    public Composant(String nom, int x, int y) {
        this.nom = nom;
        this.x = x;
        this.y = y;
    }

    public String getNom() {
        return nom;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public abstract boolean evaluer();
}
