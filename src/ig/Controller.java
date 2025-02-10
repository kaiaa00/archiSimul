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
        circuit.ajouterFil(new Fil(source, destination));
    }

    public List<Composant> getComposants() {
        return circuit.getComposants();
    }



    public List<Fil> getFils() {
        return circuit.getFils();
    }


    public boolean  evaluer_fil() {
       for(Composant c :getComposants())
          return c.evaluer();


        return false;
    }

    public void simulerCircuit() {
        boolean resultatSimulation = circuit.simuler();
        if (resultatSimulation) {
            System.out.println("Simulation réussie !");
        } else {
            System.out.println("Simulation échouée.");
        }
    }

    public void resetCircuit() {

        getFils().clear();
        circuit.getComposants().clear();
        vue.redrawCanvas();
    }
}
