package ig;

import circuit.*;
import java.util.ArrayList;
import java.util.List;

public class Controller {
    private final List<Composant> composants;
    private final List<Fil> fils;

    public Controller() {
        this.composants = new ArrayList<>();
        this.fils = new ArrayList<>();
    }

    public void ajouterComposant(Composant composant) {
        composants.add(composant);
    }

    public void ajouterFil(Composant source, Composant destination) {
        fils.add(new Fil(source, destination));
    }

    public List<Composant> getComposants() {
        return composants;
    }

    public List<Fil> getFils() {
        return fils;
    }

    public void simulerCircuit() {
        for (Fil fil : fils) {
            fil.propager();
        }
    }

    public void resetCircuit() {
        composants.clear();
        fils.clear();
    }
}
