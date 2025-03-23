package ig;

import circuit.*;
import javafx.scene.paint.Color;


import java.util.ArrayList;



public class ControllerView {

    private final View vue;
    private final Circuit circuit;
    private boolean val =true;


    public ControllerView(View vue, Circuit circuit) {
        this.vue = vue;
        this.circuit = circuit;
    }

    public void ajouterComposant(String nom) {
        Composant composant  ;
        Fil f1 =new Fil();
        Fil f2 =new Fil();
        switch (nom) {
            case "ET":
                composant = new PorteET("ET", 100, 100,f1,f2);
                break;
            case "OU":
                composant = new PorteOU("OU", 150, 100,f1,f2 );
                break;
            case "NON":
             composant=new PorteNON("NON", 500, 100,f1);
                break;

            default:
                return;
        }
        circuit.ajouterComposant(composant);

        vue.redessinerCanvas();
    }

public void  ajouterSortie()
{
    Fil f2 =new Fil();
    Composant s =new Sortie("Sortie" ,50,70,f2) ;
    circuit.ajouterComposant(s);
    vue.redessinerCanvas();
}
    public  void ajouterConstant()
  {
      Fil f2 =new Fil();
      boolean nouvelleValeur= val;
      val =!val;
      Composant constante =new Constante("CONSTANTE", 20,20,nouvelleValeur,f2);
      circuit.ajouterComposant(constante);

      vue.redessinerCanvas();
  }
    public void ajouterFil(Fil f ) {

        circuit.ajouterFil(f);

        vue.redessinerCanvas();
    }


    public ArrayList<Composant> getComposants() {
        return circuit.getComposants();
    }

public  ArrayList<Fil> getFils()
{
    return  circuit.getFils();
}
    public void simulerCircuit() {
        circuit.simuler();
    }

    public void resetCircuit() {

        circuit.getFils().clear();
        circuit.getComposants().clear();
        vue.redessinerCanvas();
    }
    public void deleteComposant()
    {
        circuit.getFils().removeLast();
    }
    public void deleteFil()
    {
        circuit.getFils().removeLast();
    }
    public  void deleteComposant(Composant c)
    {

    }
    public  Color getCouleurComp(Composant c)
    {
        return switch (c.evaluer()) {
            case FALSE -> Color.DARKGREEN;
            case TRUE -> Color.LIGHTGREEN;
            case ERROR -> Color.RED;
            default -> Color.BLUE;
        };
    }
    public  Circuit getCircuit()
    {
         return this.circuit;
    }
    public Color getCouleur(Fil fil) {
        return switch (fil.getSignal()) {
                    case FALSE -> Color.DARKGREEN;
                    case TRUE -> Color.LIGHTGREEN;
                    case ERROR -> Color.RED;
                    default -> Color.BLUE;
                };
            }

}
