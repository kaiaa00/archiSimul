package app;

class Fil {
    private Composant source;
    private Composant destination;
    private boolean signal;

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
}
