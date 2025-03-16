package circuit;

import ig.View;

public class Main {
    public static void main(String[] args) {
        // Création des fils
        Fil fil1 = new Fil();
        Fil fil2 = new Fil();
        Fil fil3 =new Fil() ;


        //creation des constantes sources

        Constante c1 = new Constante("c1", 0, 0, false);
        Constante c2 = new Constante("c2", 0, 0, false);
        PorteET et =new PorteET("et" ,0,0,new Fil(),new Fil()) ;


        //fil1.setSignal(c1.evaluer());
        //fil2.setSignal(c2.evaluer());
       // et.setEntree1(fil1);
        //et.setEntree2(fil2);

        fil1.ajouterDestination(et);
        fil2.ajouterDestination(et);

        fil1.ajouterSource(c1);
        fil2.ajouterSource(c2);

        fil3.ajouterSource(et);

        Circuit circuit =new Circuit();
        circuit.ajouterComposant(c1);
        circuit.ajouterComposant(c2);
        circuit.ajouterComposant(et);
        circuit.ajouterFil(fil1);
        circuit.ajouterFil(fil2);
        //circuit.ajouterFil(fil3);

        circuit.simuler();
        System.out.println(fil1.getSignal());
        System.out.println(fil2.getSignal());
        System.out.println(fil3.getSignal());
        System.out.println(et.evaluer());

    }
}
