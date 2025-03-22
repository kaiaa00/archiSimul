package app;
import java.util.*;
import circuit.* ;
import circuit.Fil;
public class SuperComposant extends Composant {
    private Circuit circuit; 
    private List<Constante> entrees; 
    private List<Sortie>sorties;
    private int nbr_Sortie;
    private int nbr_Constante; 

    public SuperComposant(String nom, int x, int y, Circuit circuit) {
        super(nom, x, y); 
        this.circuit = circuit;
	initialiserSorties();
	initialiserEntrees();
    }

    @Override
    public QuBool evaluer(){
    	circuit.simuler(); 

        for (Composant composant : circuit.getComposants()) {
    	    if (composant instanceof Sortie) {
        	    Sortie sortie = (Sortie) composant;
            	    return sortie.evaluer();
    	    }
    	}
    }

    public Circuit getCircuit() {
        return circuit;
    }

    public void initialiserEntrees() {
	entrees = new ArrayList<>();
        for (Composant composant : circuit.getComposants()) {
            if (composant instanceof Constante)
                entrees.add((Constante) composant);
        }
    }

    public void initialiserSorties(){
	sorties = new ArrayList<>();
	for (Composant composant : circuit.getComposants()) {
            if (composant instanceof Sortie)
                sorties.add((Sortie) composant);
        }
    }

    public List<Constante>getEntrees(){
        return entrees;
    }

    public List<Sortie> getSorties(){
	return sorties;
    } 

    public int calculerNbrEntree(){
	return entrees.size();
    }

    public int calculerNbrSorties(){
	 return sorties.size();
     }
}
