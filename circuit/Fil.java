package app;
import jaa.awt.Color;
class Fil {
    private Composant source;
    private Composant destination;
    private boolean signal;
    private Color filCouleur ;

    public Fil(Composant source, Composant destination) {
        this.source = source;
        this.destination = destination;
    }

    public void propager() {
        signal = source.evaluer();
    }

    public Composant getSource() {
        return source;
    }

    public Composant getDestination() {
        return destination;
    }

    public boolean getSignal() {
        return signal;
    }
    public void setSignal(boolean s){
        signal=s;
    }
    public Color getfilCouleur(){
        return filCouleur;
    }
    public void setfilCouleur(Color c){
        this.filCouleur=c;
    }
}
