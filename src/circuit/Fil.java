package circuit;
import javafx.geometry.Point2D;

import java.util.*;

import java.io.Serializable;

public class Fil implements Serializable{
    private List<Composant> source;
    private List<Composant> destination;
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
    public List<Composant> getSource() {
        return source;
    }

    public List<Composant> getDestination() {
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

        System.out.println("Fil de [" + (sources.isEmpty() ? "Aucune source" : sources) + 
                       "] vers [" + (destinations.isEmpty() ? "Aucune destination" : destinations) + 
                       "] son Signal: " + getSignal());
    }


}

