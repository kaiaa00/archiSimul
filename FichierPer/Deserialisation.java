package circuit;

import javafx.application.Application;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;

public class Deserialisationcirc extends Application {

    @Override
    public void start(Stage fenetrePrincipale) {
        // Créer un FileChooser
        FileChooser fileChoix = new FileChooser();
        fileChoix.setTitle("Ouvrir un fichier sérialisé");

        // Définir un filtre pour n'afficher que les fichiers (*.ser)
        FileChooser.ExtensionFilter filter = new FileChooser.ExtensionFilter("Fichiers sérialisés (*.ser)", "*.ser");
        fileChoix.getExtensionFilters().add(filter);

        // Afficher la boîte de dialogue pour choisir un fichier
        File fichier = fileChoix.showOpenDialog(fenetrePrincipale);

        // Vérifier si l'utilisateur a sélectionné un fichier
        if (fichier != null) {
            try (FileInputStream fichdeflux = new FileInputStream(fichier);
                 ObjectInputStream nv = new ObjectInputStream(fichideflux)) {

                // Lire l'objet désérialisé
                Circuit circ = (Circuit) nv.readObject();
                System.out.println(circ); // Afficher l'objet désérialisé

                // Afficher un message de succès
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Désérialisation réussie");
                alert.setHeaderText(null);
                alert.setContentText("Le fichier a été désérialisé avec succès.");
                alert.showAndWait();

            } catch (IOException | ClassNotFoundException e) {
                // Gérer les exceptions
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Erreur de désérialisation");
                alert.setHeaderText(null);
                alert.setContentText("Erreur lors de la désérialisation : " + e.getMessage());
                alert.showAndWait();
            }
        } else {
            // Afficher un message si aucun fichier n'est sélectionné 
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Aucun fichier sélectionné");
            alert.setHeaderText(null);
            alert.setContentText("Aucun fichier sélectionné.");
            alert.showAndWait();
        }
    }

   /**  public static void main(String[] args) {
     Démarrer l'application JavaFX
        launch(args);
    }
    */
}