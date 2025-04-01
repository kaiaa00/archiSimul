//Importation des bliobliothéques nécessaires
import javafx.application.Application; 
import javafx.scene.Scene;
import javafx.scene.input.KeyCode; 
import javafx.scene.input.KeyCodeCombination; 
import javafx.scene.input.KeyCombination; 
import javafx.scene.layout.StackPane;
import javafx.stage.Stage; 

public class keyshorts extends Application { 
    
    public void start(Stage primaryStage) {

        // Définition des raccourcis
        KeyCombination fermerApp = new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN); //F pour fullscreen 
        KeyCombination pleinEcran = new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN); //E pour exit
        KeyCombination Reset = new KeyCodeCombination(KeyCode.R, KeyCombination.CONTROL_DOWN); //R pour reset
        KeyCombination supprimerElement = new KeyCodeCombination(KeyCode.D, KeyCombination.CONTROL_DOWN); //D pour delete
        KeyCombination Save = new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN); //S pour save



        // Ecouteur d'événements clavier et gestion des évènement
        scene.setOnKeyPressed(event -> {
            if (fermerApp.match(event)) {
                primaryStage.close();
            } else if (pleinEcran.match(event)) {
                primaryStage.setFullScreen(!primaryStage.isFullScreen());
            } else if (Reset.match(event)) {
                controller.resetCircuit();
            } else if (supprimerElement.match(event)) {
                 if (composantSelectionne != null) {
                    controllerView.deleteComposant(composantSelectionne);
                    composantSelectionne = null; 
                }else if (filselect!=null) {
                    controller.deleteFil(filselect);
                    filselect=null;
                }
            } else if(Save.match(event)) {
                    controllerView.sauvegarderCircuit();
            }
        });

        primaryStage.setTitle("Raccourcis Clavier JavaFX");
        primaryStage.setScene(scene);

        primaryStage.show();
}

    public static void main(String[] args) {
        launch(args);
    }
}
