package circuit;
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

    private int entreeIndex = -1;
    private int sortieIndex = -1;

    public void setEntreeIndex(int index) {
        this.entreeIndex = index;
    }

    public void setSortieIndex(int index) {
        this.sortieIndex = index;
    }

    public int getEntreeIndex() {
        return entreeIndex;
    }

    public int getSortieIndex() {
        return sortieIndex;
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

