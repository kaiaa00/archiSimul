package IHM;
import ig.ControllerView;
import circuit.*;
import ig.*;
import Fich.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;



public class keyShorts  {

    Scene scene;
    View view;
    ControllerView controllerView;
    Composant composantSelectionne = null;
    Fil fileselect = null;

    public keyShorts(Scene s, View v, ControllerView c, Composant composant, Fil fil){
        this.scene = s;
        this.view = v;
        this.controllerView = c;
        this.composantSelectionne = composant;
        this.fileselect = fil;
    }
    public void start(Stage primaryStage) {


        // Définition des raccourcis
        KeyCombination fermerApp = new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN); //E pour exit
        KeyCombination pleinEcran = new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN); //F pour fullscreen
        KeyCombination Reset = new KeyCodeCombination(KeyCode.R, KeyCombination.CONTROL_DOWN); //R pour reset
        KeyCombination Save = new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN); //S pour save


        // Ajouter un écouteur d'événements clavier et Gestionnaire d'évènements
        scene.setOnKeyPressed(event -> {
            if (fermerApp.match(event)) {
                primaryStage.close();
            } else if (pleinEcran.match(event)) {
                primaryStage.setFullScreen(!primaryStage.isFullScreen());
            } else if (Reset.match(event)) {
                controllerView.resetCircuit();

            } else if(Save.match(event)) {
                controllerView.sauvgarderCircuit();
            }
        });


        primaryStage.setScene(scene);
        primaryStage.show();
    }

      /*
    public void initialiserReccourci() {
        // Define the shortcuts
        KeyCombination fermerApp = new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN);
        KeyCombination pleinEcran = new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN);
        KeyCombination reset = new KeyCodeCombination(KeyCode.R, KeyCombination.CONTROL_DOWN);
//KeyCombination supprimerElement = new KeyCodeCombination(KeyCode.D, KeyCombination.CONTROL_DOWN);
        KeyCombination save = new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN);

        // Add event listeners
        scene.setOnKeyPressed(event -> {
            if (fermerApp.match(event)) {
                // Handle close application
            } else if (pleinEcran.match(event)) {
                // Handle full screen
            } else if (reset.match(event)) {
                controllerView.resetCircuit();
            } else if (save.match(event)) {
                controllerView.sauvgarderCircuit();
            }
        });
        view.redessinerCanvas();
    }*/

}