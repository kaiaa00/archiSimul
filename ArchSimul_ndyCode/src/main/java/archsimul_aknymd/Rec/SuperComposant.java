package Rec;

import circuit.*;
import java.util.*;

/**
 * La classe "SuperComposant" représente un composant complexe
 * qui encapsule un circuit logique. Elle hérite de la classe "Composant"
 * et permet de gérer des sous-circuits de manière récursive.
 *
 * Un super composant est caractérisé par :
 *
 *   -Un circuit logique encapsulé
 *   -Une liste de constantes d'entrée.
 *   -Une liste de sorties.
 *
 *
 * La classe permet d'évaluer récursivement les super composants enfants
 * et de simuler le circuit encapsulé.
 */
public class SuperComposant extends Composant {
    private Circuit circuit;
    private List<Constante> entrees;
    private List<Sortie> sorties;

    /**
     * Constructeur de la classe "SuperComposant"
     *
     * @param nom Le nom du composant.
     * @param x La coordonnée x du composant.
     * @param y La coordonnée y du composant.
     * @param circuit Le circuit encapsulé dans ce super composant.
     */
    public SuperComposant(String nom, int x, int y, Circuit circuit) {
        super(nom, x, y);
        this.circuit = circuit;
        initialiserSorties();
        initialiserEntrees();
    }

    /**
     * Évalue le super composant en simulant le circuit encapsulé
     * et en évaluant récursivement tous les super composants enfants.
     *
     * @return Le résultat de l'évaluation de type "QuBool".
     * @throws IllegalStateException Si le circuit n'a pas de sortie.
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
     * Retourne le circuit encapsulé dans ce super composant.
     *
     * @return Le circuit encapsulé.
     */
    public Circuit getCircuit() {
        return circuit;
    }

     /**
     * Initialise la liste des constantes d'entrée du circuit encapsulé.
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
     * Initialise la liste des sorties du circuit encapsulé.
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
     * Ajoute un super composant enfant au circuit encapsulé.
     *
     * @param sc Le super composant enfant à ajouter.
     */
    //méthode pour ajouter un SuperComposant enfant
    public void ajouterSuperComposant(SuperComposant sc) {
        circuit.ajouterComposant(sc);
    }
}