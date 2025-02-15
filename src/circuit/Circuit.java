package circuit;
import java.util.*;
public class Circuit {
    private ArrayList<Composant> composants;
    private ArrayList<Fil> fils;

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

    /*public void simuler() {
        for (int i = 0; i < filCount; i++) {
            fils[i].propager();
        }
    }*/
   public ArrayList<Composant> getComposants()
   {
       return composants;
   }

    public ArrayList<Fil> getFils() {
        return fils;
    }

    public void afficher() {
        for (int i = 0; i < composants.size(); i++) {
            Composant composant = composants.get(i);
            System.out.println("Composant " + composant.getNom() + " à la position (" + composant.getX() + ", " + composant.getY() + ")");
        }
        for (int i = 0; i < fils.size(); i++) {
            Fil fil = fils.get(i);
            System.out.println("Fil de " + fil.getSource().get(i).getNom() + " à " + fil.getDestination().get(i).getNom());
        }
    }
}