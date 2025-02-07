package ig;

import circuit.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class View extends Application {
    private Controller controller;
    private Canvas canvas;
    private GraphicsContext gc;

    @Override
    public void start(Stage primaryStage) {
        controller = new Controller();
        canvas = new Canvas(900, 600);
        gc = canvas.getGraphicsContext2D();

        // Boutons stylisés
        Button EtButton = createStyledButton("ET");
        Button OuButton = createStyledButton("OU");
        Button NonButton = createStyledButton("NON");
        Button SimulateButton = createStyledButton("SIMULER");
        Button ResetButton = createStyledButton("REINITIALISER");

        HBox buttonBox = new HBox(15, EtButton, OuButton, NonButton, SimulateButton, ResetButton);
        buttonBox.setPadding(new Insets(15));
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setStyle("-fx-background-color: #2C3E50;");

        BorderPane root = new BorderPane();
        root.setTop(buttonBox);
        root.setCenter(canvas);
        root.setStyle("-fx-background-color: #f0f0f0;");

        Scene scene = new Scene(root, 1000, 650);
        primaryStage.setTitle("Logisim - Clone");
        primaryStage.setScene(scene);


        primaryStage.show();


        setupEventHandlers(EtButton, OuButton, NonButton, SimulateButton, ResetButton);
        redrawCanvas();
    }

    private Button createStyledButton(String text) {
        Button button = new Button(text);
        button.setFont(new Font("Arial", 14));
        button.setStyle("-fx-background-color: #007acc; -fx-text-fill: white; -fx-padding: 8px 12px; -fx-background-radius: 10;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #2980B9; -fx-text-fill: white; -fx-padding: 10px 15px; -fx-background-radius: 8;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-padding: 10px 15px; -fx-background-radius: 8;"));
        return button;
    }

    private void setupEventHandlers(Button EtButton, Button OuButton, Button NonButton, Button SimulateButton, Button ResetButton) {
        EtButton.setOnAction(e -> {
            PorteET porteEt = new PorteET("ET", 100, 100, new Constante("0", 0, 0, false), new Constante("0", 0, 0, false));
            controller.ajouterComposant(porteEt);
            redrawCanvas();
        });

        OuButton.setOnAction(e -> {
            PorteOU porteOU = new PorteOU("OU", 300, 100, new Constante("0", 0, 0, false), new Constante("0", 0, 0, false));
            controller.ajouterComposant(porteOU);
            redrawCanvas();
        });

        NonButton.setOnAction(e -> {
            PorteNON porteNON = new PorteNON("NON", 500, 100, new Constante("0", 0, 0, false));
            controller.ajouterComposant(porteNON);
            redrawCanvas();
        });

        SimulateButton.setOnAction(e -> {
            controller.simulerCircuit();
            redrawCanvas();
        });

        ResetButton.setOnAction(e -> {
            controller.resetCircuit();
            redrawCanvas();
        });

        canvas.setOnMousePressed(e -> handleMousePress(e.getX(), e.getY()));
        canvas.setOnMouseDragged(e -> handleMouseDrag(e.getX(), e.getY()));
        canvas.setOnMouseReleased(e -> handleMouseRelease());
    }

    public void redrawCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Dessiner un fond quadrillé
        gc.setStroke(Color.LIGHTGRAY);
        for (int x = 0; x < canvas.getWidth(); x += 20) {
            gc.strokeLine(x, 0, x, canvas.getHeight());
        }
        for (int y = 0; y < canvas.getHeight(); y += 20) {
            gc.strokeLine(0, y, canvas.getWidth(), y);
        }
          // je veux dessiner des points rouges a gauche et a droite des composants pour pouvoir desiner les fil
        // Dessiner les composants
        for (Composant c : controller.getComposants()) {
            gc.setFill(Color.WHITE);
            gc.setStroke(Color.BLACK);
            gc.setLineWidth(2);
            gc.fillRoundRect(c.getX(), c.getY(), 60, 40, 10, 10);
            gc.strokeRoundRect(c.getX(), c.getY(), 60, 40, 10, 10);
            gc.setFill(Color.BLACK);
            //gc.fillText(c.getNom(), c.getX() + 10, c.getY() + 20);

            // Affichage de la valeur 0/1
            if (c instanceof PorteET || c instanceof PorteOU || c instanceof PorteNON || c instanceof Constante) {
                boolean valeur = c.evaluer();
                gc.setFill(valeur ? Color.GREEN : Color.RED);
                gc.fillOval(c.getX() + 25, c.getY() + 45, 10, 10);
            }
        }

        // Dessiner les fils
        for (Fil f : controller.getFils()) {
            gc.setStroke(Color.RED);
            gc.setLineWidth(2);
            gc.strokeLine(f.getSource().getX() + 30, f.getSource().getY() + 20, f.getDestination().getX(), f.getDestination().getY());
        }
    }

    private Composant selectedComponent = null;
    private double offsetX, offsetY;

    private void handleMousePress(double x, double y) {
        for (Composant c : controller.getComposants()) {
            if (x >= c.getX() && x <= c.getX() + 60 && y >= c.getY() && y <= c.getY() + 40) {
                selectedComponent = c;
                offsetX = x - c.getX();
                offsetY = y - c.getY();
                return;
            }
        }
    }

    private void handleMouseDrag(double x, double y) {
        if (selectedComponent != null) {
            selectedComponent.setX((int) (x - offsetX));
            selectedComponent.setY((int) (y - offsetY));
            redrawCanvas();
        }
    }

    private void handleMouseRelease() {
        selectedComponent = null;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
