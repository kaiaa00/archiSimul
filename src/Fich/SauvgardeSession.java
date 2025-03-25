package Fich;
import circuit.*;
import java.io.*;

public class SauvgardeSession {
  // marche bien 
    public void save(Circuit c, String cheminFichier) throws IOException {
        try {
            FileOutputStream fichier = new FileOutputStream(cheminFichier);
            ObjectOutputStream oos = new ObjectOutputStream(fichier);
            System.out.println("Sauvegarde du circuit en cours...");
            oos.writeObject(c);
            oos.close();
            fichier.close();
            System.out.println("Circuit sauvegardé avec succès.");
        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé : " + e.getMessage());
            throw e;
        } catch (IOException e) {
            System.out.println("Erreur IO : " + e.getMessage());
            throw e;
        }
    }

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


/*import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SauvagrdeSession {
    
    public void save(circuit c , String cheminFichier) throws IOException{
        try{
            FileOutputStream fichier =new FileOutputStream(cheminFichier);
            ObjectOutputStream oos=new ObjectOutputStream(fichier);
            oos.writeObject(c);
            fichier.close();
        }catch(FileNotFoundException e){
         System.out.println(e);
        }
        catch(IOException e){
            System.out.println(e);
        }
    }
    }
    public circuit open(String cheminFichier) {
        try{
        FileInputStream fichier=new FileInputStream(cheminFichier);
        ObjectInputStream ois=new ObjectInputStream(fichier);
        circuit c;
        c=(circuit) ois.readObject();
        fichier.close();
        ois.close();
        return c;
        }catch(FileNotFoundException e){
            System.out.println(e);
        }
        catch(IOException e){
               System.out.println(e);
        }
        return null;
    }
  */    

