package Fich;
import circuit.*;
import java.io.*;

public class SauvgardeSession {
    /**
     *
     * @param c
     * @param cheminFichier
     * @throws IOException
     */
    public void save(Circuit c, String cheminFichier) throws IOException {
        try {
            FileOutputStream fichier = new FileOutputStream(cheminFichier);
            ObjectOutputStream oos = new ObjectOutputStream(fichier);
            oos.writeObject(c);
            oos.close();
            fichier.close();

        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé : " + e.getMessage());
            throw e;
        } catch (IOException e) {
            System.out.println("Erreur IO : " + e.getMessage());
            throw e;
        }
    }

    /**
     *
     * @param cheminFichier
     * @return
     */
    public Circuit open(String cheminFichier) {
        try {
            FileInputStream fichier = new FileInputStream(cheminFichier);
            ObjectInputStream ois = new ObjectInputStream(fichier);
            Circuit c = (Circuit) ois.readObject();
            ois.close();
            fichier.close();
            return c;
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


