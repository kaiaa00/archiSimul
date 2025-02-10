package circuit;

import java.util.ArrayList;
import java.util.List;

public class Circuit {
    private List<Composant> composants;
    private List<Fil> fils;


    public Circuit() {
        composants = new ArrayList<>();
        fils = new ArrayList<>();


    }

    public void ajouterComposant(Composant composant) {
        composants.add(composant);
    }

    public void ajouterFil(Fil fil) {
        fils.add(fil);
    }

    // j'ai rajouter ces  deux methodes
    public List<Fil> getFils() {
        return fils;
    }

    public List<Composant> getComposants() {
        return composants;
    }

    public boolean simuler() {
        for (int i = 0; i < fils.size(); i++) {
            fils.get(i).propager();
        }
        return true;
    }

    public void afficher() {
        for (int i = 0; i < composants.size(); i++) {
            Composant composant = composants.get(i);
            System.out.println("Composant " + composant.getNom() + " à la position (" + composant.getX() + ", " + composant.getY() + ")");
        }
        for (int i = 0; i < fils.size(); i++) {
            Fil fil = fils.get(i);
            System.out.println("Fil de " + fil.getSource().getNom() + " à " + fil.getDestination().getNom());
        }

    }
}
