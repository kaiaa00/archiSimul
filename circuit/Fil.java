package circuit;
import java.util.*;

public class Fil {
    private ArrayList<Composant> source;
    private ArrayList<Composant> destination;
    private boolean signal;
    

    public Fil(ArrayList<Composant> source, ArrayList<Composant> destination) {
        this.source = new ArrayList<>();
        this.destination = new ArrayList<>();
    }
    public void ajouterSource(Composant c){
        source.add(c);
    }
    public void ajouterDestination(Composant c){
        destination.add(c);
    }

    /* Au début j'ai mis que chaque fil prend un composant source et un composant destination mais après on les a changé en liste pour considérer qu'on a un seul fil meme si il  a plusieurs composants sources liès
    public void propager() {
        signal = source.evaluer();
    }*/

    public ArrayList<Composant> getSource() {
        return source;
    }

    public ArrayList<Composant> getDestination() {
        return destination;
    }

    public boolean getSignal() {
        return signal;
    }
    public void setSignal(boolean s){
        signal=s;
    }
   
}
