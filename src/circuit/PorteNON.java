package circuit;

public class PorteNON extends Composant {
    private Composant entree;

    public PorteNON(String nom, int x, int y, Composant entree) {
        super(nom, x, y);
        this.entree = entree;
    }

    @Override
    public boolean evaluer() {
        return !entree.evaluer();
    }
}
