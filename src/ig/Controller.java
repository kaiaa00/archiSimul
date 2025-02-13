package ig;

import circuit.*;

import java.util.List;


public class Controller {

    private final View vue;
    private final Circuit circuit;

    public Controller(View vue, Circuit circuit) {
        this.vue = vue;
        this.circuit = circuit;
    }

    public void ajouterComposant(String nom) {
        switch (nom) {
            case "ET":
                circuit.ajouterComposant(new PorteET("ET", 100, 100, new Constante("0", 0, 0, false), new Constante("0", 0, 0, false)));
                break;
            case "OU":
                circuit.ajouterComposant(new PorteOU("OU", 300, 100, new Constante("0", 0, 0, false), new Constante("0", 0, 0, false)));
                break;
            case "NON":
                circuit.ajouterComposant(new PorteNON("NON", 500, 100, new Constante("0", 0, 0, false)));
                break;
            default:
                System.out.println("Composant inconnu : " + nom);
        }
    }

    public void ajouterFil(Composant source, Composant destination) {
        if (isValidConnection(source, destination))   // pour virifier si la connection est valide si oui on ajoute le fil sinon pas d'ajout
        {
        circuit.ajouterFil(new Fil(source, destination));
        vue.redrawCanvas();
    }
    }

    public List<Composant> getComposants() {
        return circuit.getComposants();
    }



    public List<Fil> getFils() {
        return circuit.getFils();
    }


   /* public boolean  evaluer_fil() {
       *for(Composant c :getComposants())
         * return c.evaluer();


       * return false;
    }*/


    public int  simulerCircuit() {
       return circuit.simuler() ? 1 :0 ;
    }

    public void resetCircuit() {

        getFils().clear();
        circuit.getComposants().clear();
        vue.redrawCanvas();
    }
    // ajouter pour verifier si les composants sont des constante ou des portes logique
    private boolean isValidConnection(Composant source, Composant destination) {
        if (source == destination) return false; // Un composant ne peut pas se connecter à lui-même

        boolean sourceIsOutput = source instanceof PorteET || source instanceof PorteOU || source instanceof PorteNON;
        boolean destIsOutput = destination instanceof PorteET || destination instanceof PorteOU || destination instanceof PorteNON;
        boolean sourceIsInput = source instanceof Constante;
        boolean destIsInput = destination instanceof Constante;

        if (sourceIsInput && destIsOutput) return false; // ❌ Entrée vers Sortie interdit
        if (sourceIsOutput && destIsOutput && source.evaluer() != destination.evaluer()) return false; // ❌ Deux sorties différentes interdites
        if (sourceIsInput && destIsInput) return false; // ❌ Deux entrées ensemble interdites

        return true;
    }

}
