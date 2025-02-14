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
    private boolean simulateEnabled = false;
    private double Xmouse ,Ymouse ;

    @Override
    public void start(Stage primaryStage) {
        controller = new Controller(this, new Circuit());
        canvas = new Canvas(900, 600);
        gc = canvas.getGraphicsContext2D();

        // Boutons stylisés
        Button EtButton = StyledButton("AND");
        Button OuButton = StyledButton("OR");
        Button NonButton = StyledButton("NOT");
        Button SimulateButton = StyledButton("SIMULATE");
        Button ResetButton = StyledButton("RESET");
        Button helpButton = StyledButton("HELP");

        HBox buttonBox = new HBox(15, EtButton, OuButton, NonButton, SimulateButton, ResetButton, helpButton);
        buttonBox.setPadding(new Insets(15));
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setStyle("-fx-background-color: #2C3E50;");

        BorderPane root = new BorderPane();
        root.setTop(buttonBox);
        root.setCenter(canvas);
        root.setStyle("-fx-background-color: #34495E;");

        Scene scene = new Scene(root, 1000, 650);
        primaryStage.setTitle("Logisim - Clone");
        primaryStage.setScene(scene);
        primaryStage.show();

        GestionnairesEvenements(EtButton, OuButton, NonButton, SimulateButton, ResetButton);
        /*  */
        redrawCanvas();
    }

    private Button StyledButton(String text) {
        Button button = new Button(text);
        button.setFont(new Font("Arial", 14));
        button.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-padding: 15px 20px; -fx-background-radius: 10;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #2980B9; -fx-text-fill: white; -fx-padding: 10px 15px; -fx-background-radius: 5;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-padding: 10px 15px; -fx-background-radius: 5;"));
        return button;
    }

    private void GestionnairesEvenements(Button EtButton, Button OuButton, Button NonButton, Button SimulateButton, Button ResetButton) {
        EtButton.setOnAction(e -> {
            controller.ajouterComposant("ET");
            redrawCanvas();
        });

        OuButton.setOnAction(e -> {
            controller.ajouterComposant("OU");
            redrawCanvas();
        });

        NonButton.setOnAction(e -> {
            controller.ajouterComposant("NON");
            redrawCanvas();
        });

        SimulateButton.setOnAction(e -> {
            simulateEnabled = !simulateEnabled;
            controller.simulerCircuit();
            redrawCanvas();
        });

        ResetButton.setOnAction(e -> {
            controller.resetCircuit();
            redrawCanvas();
        });

        canvas.setOnMousePressed(e -> gererPressionSouris(e.getX(), e.getY()));
        canvas.setOnMouseDragged(e -> gererGlisserSouris(e.getX(), e.getY()));
        canvas.setOnMouseReleased(e ->gererRelachementSouris());
    }

    public void redrawCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Fond du canvas
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Grille subtile
        gc.setStroke(Color.web("#34495E"));
        gc.setLineWidth(0.5);
        for (int x = 0; x < canvas.getWidth(); x += 20) {
            gc.strokeLine(x, 0, x, canvas.getHeight());
        }
        for (int y = 0; y < canvas.getHeight(); y += 20) {
            gc.strokeLine(0, y, canvas.getWidth(), y);
        }

        // Dessiner les composants
        for (Composant c : controller.getComposants()) {
            if(c ==null) continue;

            gc.setFill(Color.WHITE);
            gc.setStroke(Color.BLACK);
            gc.setLineWidth(3);
            gc.strokeRect(c.getX(), c.getY(), 100, 70);

            // les points de connexion
            gc.setFill(Color.RED);
            gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);
            gc.setFill(Color.BLUE);
            if (c.getNom().equals("NON")) {
                gc.fillOval(c.getX() - 5, c.getY() + 30, 10, 10);
            } else {
                gc.fillOval(c.getX()- 5, c.getY()+ 45, 10, 10);
                gc.fillOval(c.getX() - 5, c.getY() + 15, 10, 10);
            }
        }
    }

    private Composant selectedComponent = null;
    private double offsetX, offsetY,startX,startY;
    private boolean surPoint=false;


    private void gererPressionSouris(double x, double y) {
        for (Composant c : controller.getComposants()) {
            if (x >= c.getX() && x <= c.getX() + 100 && y >= c.getY() && y <= c.getY() + 70) {
                selectedComponent = c;
                offsetX = x - c.getX();
                offsetY = y - c.getY();
                return;
            }
        }

        // je verifie si la souris est sur un point point de composant
        if (estSurLePoint(x, y, selectedComponent.getX() + 95, selectedComponent.getY() + 30) || // Point de sortie
                estSurLePoint(x, y, selectedComponent.getX() - 5, selectedComponent.getY() + 30) ||  // Entrée unique pour NOT
                estSurLePoint(x, y, selectedComponent.getX() - 5, selectedComponent.getY() + 45) ||  // Entrée 1 pour AND/OR
                estSurLePoint(x, y, selectedComponent.getX() - 5, selectedComponent.getY() + 15)) {
            // Entrée 2 pour AND/OR
            startX=x;
            startY=y;
            surPoint=true;
        }

    }

    private void gererGlisserSouris(double x, double y) {
        if (selectedComponent != null) {
            selectedComponent.setX((int) (x - offsetX));
            selectedComponent.setY((int) (y - offsetY));
            redrawCanvas();
            if (surPoint)
            {
                redrawCanvas();
                controller.ajouterFil();
                if(!simulateEnabled)
                {
                    gc.setStroke(Color.BLUE);
                    gc.setLineWidth(4);
                    gc.strokeLine(startX, startY, x, y);
                }

                if(!controller.simulerCircuit())
                {
                    gc.setStroke(Color.RED);
                    gc.setLineWidth(4);
                    gc.strokeLine(startX, startY, x, y);
                }
                else {


                }

            }
        }
    }

private  boolean estSurLePoint(double mouseX ,double mouseY,double pointX,double pointY)
{
    double rayon =5 ;
    return (mouseX >= pointX - rayon && mouseX <= pointX + rayon&&
            mouseY >= pointY - rayon && mouseY <= pointY + rayon);
}
    private void gererRelachementSouris() {
        selectedComponent = null;

    }

    public static void main(String[] args) {
        launch(args);
    }
}
