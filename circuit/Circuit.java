package app;
import java.util.*;
class Circuit {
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
    public List<Composant> chercherSources(Fil filCible){
        List<Composant> composantSources= new ArrayList<>();
        Composant destinationCible= filCible.getDestination();
        for (Fil f: fils){
            if (f.getDestination().equals(destinationCible)){
                composantSources.add(f.getSource());
            }
        }
        return composantSources;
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