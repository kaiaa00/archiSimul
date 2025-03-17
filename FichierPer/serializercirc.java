package circuit;
import javax.swing.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import javafx.stage.FileChooser;



public class serializercirc {
    public void sauvegardercircuit(Stage fenetreprincipale){
//un fichier Jfilechoose a été crée pour permettre a l'utilisateur de sauvegarder son fichier a l'endoit voulu//
    FileChooser fichchoix = new FileChooser();
    fichchoix.setTitle("sauvegarde du fichier");
    //le show permet d'afficher la boite de sauvegarde en attendant la selection du user//

    //**int userselect =fichchoix.showSaveDialog(null);
    // **if(userselect == JFileChooser.APPROVED_OPTION){
        //récupère le ficher après que le user ait cliqué sur save//
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichiers Circuit", "*.circ"));
        //definition de k'extention de fichier par défault

        File filesauv= fichchoix.getSelectedFile();
    if(filesauv != null){
    final circuit circ= new circuit();
    
    // Sérialiser l'objet Circuit dans le fichier sélectionnépar le user//
    try (FileOutputStream fich = new FileOutputStream(filesauv);
    ObjectOutputStream nouv = new ObjectOutputStream(fich)) {

         nouv.writeObject(circ); // Écrire l'objet dans le fichier sélectionné//
         nouv.flush(); // Forcer l'écriture des données pour etre bien sur//

   // Afficher un message de succès//
   Platform.runLater(() -> {
    Alert alert = new Alert(AlertType.INFORMATION);
    alert.setTitle("Sauvegarde réussie");
    alert.setHeaderText(null);
    alert.setContentText("Circuit sauvegardé dans " + fileSauv.getAbsolutePath());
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
     // Si l'utilisateur annule la sauvegarde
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

    

