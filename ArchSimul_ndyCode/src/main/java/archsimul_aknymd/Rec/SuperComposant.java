package Rec;

import circuit.*;
import java.util.*;

/**
 *
 */
public class SuperComposant extends Composant {
    private Circuit circuit;
    private List<Constante> entrees;
    private List<Sortie> sorties;

    /**
     *
     * @param nom
     * @param x
     * @param y
     * @param circuit
     */
    public SuperComposant(String nom, int x, int y, Circuit circuit) {
        super(nom, x, y);
        this.circuit = circuit;
        initialiserSorties();
        initialiserEntrees();
    }

    /**
     *
     * @return
     */
    @Override
    public QuBool evaluer() {
        // Évaluer récursivement tous les SuperComposants enfants
        for (Composant c : circuit.getComposants()) {
            if (c instanceof SuperComposant) {
                ((SuperComposant)c).evaluer();
            }
        }

        circuit.simuler();

        for (Composant composant : circuit.getComposants()) {
            if (composant instanceof Sortie) {
                Sortie sortie = (Sortie) composant;
                return sortie.evaluer();
            }
        }
        throw new IllegalStateException("Le circuit doit avoir au moins une sortie.");
    }

    /**
     *
     * @return
     */
    public Circuit getCircuit() {
        return circuit;
    }

    /**
     *
     */
    public void initialiserEntrees() {
        entrees = new ArrayList<>();
        for (Composant composant : circuit.getComposants()) {
            if (composant instanceof Constante) {
                entrees.add((Constante) composant);
            }
        }
    }

    /**
     *
     */
    public void initialiserSorties() {
        sorties = new ArrayList<>();
        for (Composant composant : circuit.getComposants()) {
            if (composant instanceof Sortie) {
                sorties.add((Sortie) composant);
            }
        }
    }

    /**
     *
     * @param sc
     */
    //méthode pour ajouter un SuperComposant enfant
    public void ajouterSuperComposant(SuperComposant sc) {
        circuit.ajouterComposant(sc);
    }
}