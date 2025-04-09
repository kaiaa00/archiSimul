package Logique;
import circuit.*;
public class TestXor {
    public static void main(String[] args) throws Exception {
        // Créer les fils
        Fil filA = new Fil();
        Fil filB = new Fil();
        Fil filNotA = new Fil();
        Fil filNotB = new Fil();
        Fil filAnd1 = new Fil();
        Fil filAnd2 = new Fil();
        Fil filXOR = new Fil();

        // Créer les composants
        Constante a = new Constante("A", 0, 1, true, filA);
        Constante b = new Constante("B", 0, 1, true, filB);

        PorteNON notA = new PorteNON("NOT A", 1, 0, filA);
        PorteNON notB = new PorteNON("NOT B", 2, 0, filB);

        PorteET and1 = new PorteET("AND 1", 3, 0, filA, filNotB);
        PorteET and2 = new PorteET("AND 2", 4, 0, filNotA, filB);

        PorteOU or1 = new PorteOU("OR 1", 5, 0, filAnd1, filAnd2);

        Sortie s = new Sortie("Sortie", 6, 0, filXOR);

        // Créer le circuit
        Circuit circuit = new Circuit();
        circuit.ajouterComposant(a);
        circuit.ajouterComposant(b);
        circuit.ajouterComposant(notA);
        circuit.ajouterComposant(notB);
        circuit.ajouterComposant(and1);
        circuit.ajouterComposant(and2);
        circuit.ajouterComposant(or1);
        circuit.ajouterComposant(s);

        circuit.ajouterFil(filA);
        circuit.ajouterFil(filB);
        circuit.ajouterFil(filNotA);
        circuit.ajouterFil(filNotB);
        circuit.ajouterFil(filAnd1);
        circuit.ajouterFil(filAnd2);
        circuit.ajouterFil(filXOR);

        // Configurer les fils
        filA.ajouterSource(a);
        filB.ajouterSource(b);

        filNotA.ajouterSource(notA);
        filNotB.ajouterSource(notB);

        filA.ajouterDestination(notA);
        filB.ajouterDestination(notB);

        filNotA.ajouterDestination(and2);
        filNotB.ajouterDestination(and1);

        filA.ajouterDestination(and1);
        filB.ajouterDestination(and2);

        filAnd1.ajouterSource(and1);
        filAnd2.ajouterSource(and2);

        filAnd1.ajouterDestination(or1);
        filAnd2.ajouterDestination(or1);

        filXOR.ajouterSource(or1);
        filXOR.ajouterDestination(s);

        // Simuler le circuit
        circuit.simuler();

        // Afficher le signal des fils
        System.out.println("fil A après simulation : " + filA.getSignal());
        System.out.println("fil B après simulation : " + filB.getSignal());
        System.out.println("fil XOR après simulation : " + filXOR.getSignal());
    }
}
