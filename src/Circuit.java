<<<<<<< HEAD
bnpackage app;

class Circuit {
    private Composant[] composants;
    private Fil[] fils;
    private int composantCount;
    private int filCount;

    public Circuit() {
        composants = new Composant[100];
        fils = new Fil[100];
        composantCount = 0;
        filCount = 0;
    }

    public void ajouterComposant(Composant composant) {
        composants[composantCount++] = composant;
    }

    public void ajouterFil(Fil fil) {
        fils[filCount++] = fil;
    }

    /*public void simuler() {
        for (int i = 0; i < filCount; i++) {
            fils[i].propager();
        }
    }*/
    public List<Composant> chercherSources(Fil filCible){
        List<Composant> composantSources= new Array List<>();
        Composant destinationCible= filCible.getDestination();
        for (Fil f: fils){
            if (f.getDestination().equals(destinationCible)){
                composantSources.add(f.getSource());
            }
        }
        return composantSources;
    }

    public void afficher() {
        for (int i = 0; i < composantCount; i++) {
            Composant composant = composants[i];
            System.out.println("Composant " + composant.getNom() + " à la position (" + composant.getX() + ", " + composant.getY() + ")");
        }
        for (int i = 0; i < filCount; i++) {
            Fil fil = fils[i];
            System.out.println("Fil de " + fil.getSource().getNom() + " à " + fil.getDestination().getNom());
        }
    }
=======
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
>>>>>>> eef78844c4bf79049d8cb6bf2dc9a05dc349744c
}