package Fich;
import circuit.*;
import java.io.IOException;



public class Main {
    public static void main(String[] args) {
        ImportSession session1 = new ImportSession();
        String chemin = "/Users/user/Desktop/pp/pp/Xor.json";

        try {
            ComposantAvecTableVerite circ = session1.ImporterFichierJson(chemin);
            System.out.println(circ.afficher());
        } catch (Exception e) {
            System.out.println(e); // Affiche les détails de l'erreur
        }
    }
}