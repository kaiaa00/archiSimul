package Fich;
import circuit.*;
import Rec.*;
import java.io.*;
import java.util.List;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ImportSession {
    /**
     *
     * @param cheminFichier
     * @return
     */
    public SuperComposant ImporterFichiercirc(String cheminFichier){
        try {
            File file = new File(cheminFichier);
            String fileName = file.getName(); // Récupère juste le nom du fichier
            // je veux pas voir l'extention
            int indiceExtent = fileName.lastIndexOf(".");
            if (indiceExtent > 0) { // on verifie que c'est pas null
                fileName = fileName.substring(0, indiceExtent);
            }
            FileInputStream fichier = new FileInputStream(cheminFichier);
            ObjectInputStream ois = new ObjectInputStream(fichier);
            Circuit c = (Circuit) ois.readObject();
            SuperComposant sc=new SuperComposant(fileName,1,1,c);
             SuperComposant resultat= ( SuperComposant ) sc;
            ois.close();
            fichier.close();
            return resultat;

        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé : " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Erreur IO : " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Classe non trouvée : " + e.getMessage());
        }
        return null;
    }

    /**
     *
     * @param cheminFichier
     * @return
     * @throws IOException
     */
    public ComposantAvecTableVerite ImporterFichierJson(String cheminFichier) throws IOException {
        ObjectMapper objmap = new ObjectMapper();
        SimpleModule module = new SimpleModule();
        module.addKeyDeserializer(List.class, new DeserialiserCleEnQuBool()); // Enregistrement
        objmap.registerModule(module);
        return objmap.readValue(new File(cheminFichier), ComposantAvecTableVerite.class);
    }
}
