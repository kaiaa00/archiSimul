package circuit;

import javafx.application.Platform;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class serializercirc {

    // MESSAGE :La classe circuit doit implémenter Serializable pour être sérialisée a ajouter sur circcuit
   
    public void sauvegardercircuit(Stage fenetreprincipale) {
        // Créer un FileChooser pour permettre à l'utilisateur de choisir un fichier ou sauvegarder son objet
        FileChooser fichchoix = new FileChooser();
        fichchoix.setTitle("Sauvegarde du fichier");

        // Ajouter un filtre pour les fichiers d'extension .circ
        fichchoix.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichiers Circuit", "*.circ"));

        // Afficher la boîte de dialogue de sauvegarde
        File filesauv = fichchoix.showSaveDialog(fenetreprincipale);

        if (filesauv != null) {
            // Créer un nouvel objet circuit
            final circuit circ = new circuit();

            // Sérialiser l'objet circuit dans le fichier sélectionné
            try (FileOutputStream fich = new FileOutputStream(filesauv);
                 ObjectOutputStream nouv = new ObjectOutputStream(fich)) {

                nouv.writeObject(circ); // Écrire l'objet dans le fichier sélectionné
                nouv.flush(); // Forcer l'écriture des données

                // Affiche un message de succès
                Platform.runLater(() -> {
                    Alert alert = new Alert(AlertType.INFORMATION);
                    alert.setTitle("Sauvegarde réussie");
                    alert.setHeaderText(null);
                    alert.setContentText("Circuit sauvegardé dans " + filesauv.getAbsolutePath());
                    alert.showAndWait();
                });

            } catch (IOException e) {
                // Gérer les erreurs
                Platform.runLater(() -> {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Erreur de sauvegarde");
                    alert.setHeaderText(null);
                    alert.setContentText("Erreur de sauvegarde : " + e.getMessage());
                    alert.showAndWait();
                });
            }
        } else {
            // Si l'utilisateur annule la sauvegarde renvoi un message d'erreur
            Platform.runLater(() -> {
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Sauvegarde annulée");
                alert.setHeaderText(null);
                alert.setContentText("Sauvegarde annulée");
                alert.showAndWait();
            });
        }
    }
}