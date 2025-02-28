package circuit;
import java.util.*;

public class Fil {
    private ArrayList<Composant> source;
    private ArrayList<Composant> destination;
    private QuBool signal;
    

    public Fil() {
        this.source = new ArrayList<>();
        this.destination = new ArrayList<>();
        this.signal=QuBool.NOTHING;
    }
    public void ajouterSource(Composant c){
        source.add(c);
    }
    public void ajouterDestination(Composant c){
        destination.add(c);
    }
    public ArrayList<Composant> getSource() {
        return source;
    }

    public ArrayList<Composant> getDestination() {
        return destination;
    }

    public QuBool getSignal() {
        return signal;
    }
    public void setSignal(QuBool s){
        signal=s;
    }
    public void afficherFil() {
        StringBuilder sources = new StringBuilder();
        for (Composant c : source) {
            sources.append(c.getNom());
            sources.append(", ");
        }

        StringBuilder destinations = new StringBuilder();
        for (Composant c : destination) {
            destinations.append(c.getNom());
            destinations.append(", ");
        }

        System.out.println("Fil de [" + (sources.length() > 0 ? sources : "Aucune source") + 
                       "] vers [" + (destinations.length() > 0 ? destinations : "Aucune destination") + 
                       "] son Signal: " + getsignal());
    }
}

