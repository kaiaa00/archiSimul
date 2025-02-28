package circuit;
import java.util.*;
public class Circuit {
    private ArrayList<Composant> composants;
    private ArrayList<Fil> fils;
    private static final int MAX_ITERATIONS=100;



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

    public ArrayList<Composant> getComposants(){
        return composants;
    }

    public ArrayList<Fil> getFils(){
        return fils;
    }
    

    public void afficher() {
        System.out.println("Composants du circuit :");
        for (Composant composant : composants) {
            System.out.printf("Composant: %s (x: %.2f, y: %.2f)%n", 
                          composant.getNom(), composant.getX(), composant.getY());
        }

        System.out.println("Fils du circuit :");
        for (Fil fil : fils) {
            fil.afficherFil();  // Appel de la méthode `afficherFil()` de la classe Fil
        }
    }
   
   
}