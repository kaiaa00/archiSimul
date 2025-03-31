package Fich;
import circuit.Circuit;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
public class ImportSession {
public Circuit ImporterFichiercirc(String cheminFichier){
    try {
        FileInputStream fichier = new FileInputStream(cheminFichier);
        ObjectInputStream ois = new ObjectInputStream(fichier);
        Circuit c = (Circuit) ois.readObject();

        //  SuperComp resultat= (SuperComp) c;
        ois.close();
        fichier.close();
        //return resultat;
        return c ;
    } catch (FileNotFoundException e) {
        System.out.println("Fichier non trouvé : " + e.getMessage());
    } catch (IOException e) {
        System.out.println("Erreur IO : " + e.getMessage());
    } catch (ClassNotFoundException e) {
        System.out.println("Classe non trouvée : " + e.getMessage());
    }
    return null;
}
}