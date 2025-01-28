package circuit;

public class Constante extends Composant {
    private boolean valeur;

    public Constante(String nom, int x, int y, boolean valeur) {
        super(nom, x, y);
        this.valeur = valeur;
    }

    @Override
    public boolean evaluer() {
        return valeur;
    }
}
