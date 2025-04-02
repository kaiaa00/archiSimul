//Importation des bliobliothéques nécessaires
import ig.ControllerView;
import javafx.application.Application; 
import javafx.scene.Scene; 
import javafx.scene.input.KeyCode; 
import javafx.scene.input.KeyCodeCombination; 
import javafx.scene.input.KeyCombination; 
import javafx.scene.layout.StackPane; 
import javafx.stage.Stage; 



public class keyshorts extends Application {

    Scene scene;
    View view;
    ControllerView controllerView;
    Composant composantSelectionne = null;
    Fil fileselect = null;

    public keyshorts(Scene s, View v, ControllerView c, Composant composant, Fil fil){
        this.scene = s; 
        this.view = v;
        this.controllerView = c;
        this.composantSelectionne = composant;
        this.fileselect = fil;
        // Initialise les raccourcis clavier au lancement 
        setupKeyShortcuts(); 

    }

    @Override
    public void start(Stage primaryStage) {


        // Définition des raccourcis
        KeyCombination fermerApp = new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN); //E pour exit 
        KeyCombination pleinEcran = new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN); //F pour fullscreen 
        KeyCombination Reset = new KeyCodeCombination(KeyCode.R, KeyCombination.CONTROL_DOWN); //R pour reset
        KeyCombination supprimerElement = new KeyCodeCombination(KeyCode.D, KeyCombination.CONTROL_DOWN); //D pour delete
        KeyCombination Save = new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN); //S pour save
        

        // Ajouter un écouteur d'événements clavier et Gestionnaire d'évènements
        scene.setOnKeyPressed(event -> {
            if (fermerApp.match(event)) {
                primaryStage.close();
            } else if (pleinEcran.match(event)) {
                primaryStage.setFullScreen(!primaryStage.isFullScreen());
            } else if (Reset.match(event)) {
                controller.resetCircuit();
            } else if (supprimerElement.match(event)) {
                System.out.println("Ctrl+D pressé");
                 if (composantSelectionne != null) {
                    controllerView.deleteComposant(composantSelectionne);
                    composantSelectionne = null; 
                }else if (filselect!=null) {
                    controllerView.deleteFil(filselect);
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
}

