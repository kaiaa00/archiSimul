package circuit;

public class PorteET extends Composant {
    private Composant entree1;
    private Composant entree2;

    public PorteET(String nom, int x, int y, Composant entree1, Composant entree2) {
        super(nom, x, y);
        this.entree1 = entree1;
        this.entree2 = entree2;
    }

    @Override
    public boolean evaluer() {
        return entree1.evaluer() && entree2.evaluer();
    }
}
