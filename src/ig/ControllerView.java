package ig;

import circuit.*;


import java.util.ArrayList;



public class ControllerView {

    private final View vue;
    private final Circuit circuit;
    private boolean constantevaleur =true;
    public ControllerView(View vue, Circuit circuit) {
        this.vue = vue;
        this.circuit = circuit;
    }

    public void ajouterComposant(String nom) {
        Composant composant  ;
        switch (nom) {
            case "ET":
                composant = new PorteET("ET", 100, 100,null,null );
                break;
            case "OU":
                composant = new PorteOU("OU", 150, 100,null,null );
                break;
            case "NON":
             composant=new PorteNON("NON", 500, 100,null);
                break;

            default:
                return;
        }
        circuit.ajouterComposant(composant);
        vue.redrawCanvas();
    }
  public  void ajouterConstant()
  {
      boolean nouveelleValeur=constantevaleur;
      constantevaleur=!constantevaleur;
      Constante constante =new Constante("CONSTANTE", 20,20,nouveelleValeur);
      circuit.ajouterComposant(constante);
      vue.redrawCanvas();
  }
    public void ajouterFil(Composant source ,Composant destination) {
        if (source == null || destination == null) return;

        // Vérifier si un fil existe déjà entre ces composants
        for (Fil fil : circuit.getFils()) {
            if (fil.getSource().contains(source) && fil.getDestination().contains(destination)) {
                return; // Ne pas créer un fil en double
            }
        }
       //creer un nouveau fil
        Fil f =new Fil();
        f.ajouterDestination(destination);
        f.ajouterSource(source);
        circuit.ajouterFil(f);
        vue.redrawCanvas();
    }


    public ArrayList<Composant> getComposants() {
        return circuit.getComposants();
    }



    public ArrayList<Fil> getFils() {
        return circuit.getFils();
    }





    public boolean simulerCircuit() {
       return true;
    }

    public void resetCircuit() {

        getFils().clear();
        circuit.getComposants().clear();
        vue.redrawCanvas();
    }


}
