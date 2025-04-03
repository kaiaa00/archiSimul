package Logique;
import circuit.*;
public class Test1 {
    public static void main(String[] args) throws Exception {



        // Créer les fils
        Fil fil1 = new Fil();
        Fil fil2 = new Fil();
        Fil fil3 = new Fil();
        Fil fil4 = new Fil();
        Fil fil5 = new Fil();
        Fil fil6 = new Fil();
        Fil fil7 = new Fil();
        Fil fil8 = new Fil();


        // Créer les composants
        Constante c1=new Constante("C1", 0, 2, true,fil1);
        Constante c2=new Constante("C2", 0, 3, true,fil2);
        Constante c3=new Constante("C3", 0, 2, false,fil3);
        Constante c4=new Constante("C4", 0, 3, false,fil4);
        Constante c5=new Constante("C5", 0, 3, true,fil5);
        PorteET et1 = new PorteET("ET", 1, 0, fil1, fil2);
        PorteET et2 = new PorteET("ET", 4, 0, fil3, fil4);
        PorteOU ou =new PorteOU("OU" ,5, 8, fil7, fil6);
        PorteNON non=new PorteNON("NON", 6, 9, fil5);
        Sortie s=new Sortie("Sortie",10,9,fil8);



        // Créer le circuit
        Circuit circuit = new Circuit();
        circuit.ajouterComposant(c1);
        circuit.ajouterComposant(c2);
        circuit.ajouterComposant(c3);
        circuit.ajouterComposant(c4);
        circuit.ajouterComposant(c5);
        circuit.ajouterComposant(et1);
        circuit.ajouterComposant(et2);
        circuit.ajouterComposant(ou);
        circuit.ajouterComposant(non);


        circuit.ajouterFil(fil1);
        circuit.ajouterFil(fil2);
        circuit.ajouterFil(fil3);
        circuit.ajouterFil(fil4);
        circuit.ajouterFil(fil5);
        circuit.ajouterFil(fil6);
        circuit.ajouterFil(fil7);
        circuit.ajouterFil(fil8);


        // Configurer les fils

        fil1.ajouterSource(c1);
        fil2.ajouterSource(c2);
        fil1.ajouterDestination(et1);
        fil2.ajouterDestination(et1);
        fil3.ajouterSource(c3);
        fil3.ajouterDestination(et2);
        fil4.ajouterSource(c4);
        fil4.ajouterDestination(et2);
        fil5.ajouterSource(c5);

        fil5.ajouterDestination(non);
        fil7.ajouterSource(et1);
        fil7.ajouterSource(et2);
        fil7.ajouterDestination(ou);
        fil6.ajouterSource(non);
        fil6.ajouterDestination(ou);
        fil8.ajouterSource(ou);



        System.out.println("le signal de fil 1 avant la simulation : "+fil1.getSignal());
        System.out.println("le signal de fil 2 avant la simulation : "+fil2.getSignal());
        System.out.println("le signal de fil 3 avant la simulation : "+fil3.getSignal());
        System.out.println("le signal de fil 4 avant la simulation : "+fil4.getSignal());
        System.out.println("le signal de fil 5 avant la simulation : "+fil5.getSignal());
        System.out.println("le signal de fil 6 avant la simulation : "+fil6.getSignal());
        System.out.println("le signal de fil 7 avant la simulation : "+fil7.getSignal());
        System.out.println("le signal de fil 8 avant la simulation : "+fil8.getSignal());

        // Simuler le circuit

        circuit.simuler();
        // afficher le signal des fils
        System.out.println("fil 1 apres simulation : "+fil1.getSignal());
        System.out.println("fil 2 apres simulation : "+fil2.getSignal());
        System.out.println("fil 3 apres simulation : "+fil3.getSignal());
        System.out.println("fil 4 apres simulation : "+fil4.getSignal());
        System.out.println("fil 5 apres simulation : "+fil5.getSignal());
        System.out.println("fil 6 apres simulation : "+fil6.getSignal());
        System.out.println("fil 7 apres simulation : "+fil7.getSignal());
        System.out.println("fil 8 apres simulation : "+fil8.getSignal());


    }
}