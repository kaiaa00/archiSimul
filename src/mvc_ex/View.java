package mvc_ex;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class View extends Application {
    private Label countLabel;
    private Button incrementButton;
    private CounterController controller;

    private static View instance;

    public View() {
        instance = this;
    }

    @Override
    public void start(Stage primaryStage) {
        countLabel = new Label("Count: 0");
        incrementButton = new Button("Increment");

        VBox root = new VBox(10, countLabel, incrementButton);
        Scene scene = new Scene(root, 300, 200);

        primaryStage.setTitle("Counter App");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Connecte le contrôleur après l'affichage
        controller = new CounterController(new CounterModel(), this);
    }

    public static View getInstance() {
        return instance;
    }

    public void updateCount(int count) {
        countLabel.setText("Count: " + count);
    }

    public Button getIncrementButton() {
        return incrementButton;
    }
}
