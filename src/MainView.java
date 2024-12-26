import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MainView extends Application {

    // Variables pour gérer la position des formes
    private double rectX = 50, rectY = 50;  // Position initiale du rectangle
    private double ovalX = 200, ovalY = 50; // Position initiale du cercle
    private boolean isDragging = false; // Pour savoir si l'utilisateur est en train de dessiner une ligne
    private double startX, startY; // Points de départ pour la ligne
    private boolean isLineDrawn = false; // Pour savoir si une ligne a été dessinée

    @Override
    public void start(Stage primaryStage) {

        // Création des boutons
        Button someButton = new Button("simulate");
        Button andButton = new Button("And");
        Button OrButton = new Button("Or");
        Button notButton = new Button("Not");


        // Création du Canvas central
        Canvas canvas = new Canvas(600, 400);
        GraphicsContext canvasGC = canvas.getGraphicsContext2D();
        drawDottedBackground(canvasGC, canvas);

        // Actions pour dessiner les formes sur le Canvas
        andButton.setOnAction(e -> {
            canvasGC.setStroke(Color.BLACK);  // Définir la couleur du contour
            canvasGC.setLineWidth(1);        // Définir l'épaisseur du contour
            canvasGC.strokeRect(rectX, rectY, 100, 50); // Dessiner le rectangle
        });

        OrButton.setOnAction(e -> {
            canvasGC.setStroke(Color.BLACK);   // Définir la couleur du contour
            canvasGC.setLineWidth(1);        // Définir l'épaisseur du contour
            canvasGC.strokeOval(ovalX, ovalY, 50, 50); // Dessiner le cercle
        });



        // Détection du clic sur le rectangle pour démarrer la ligne
        canvas.setOnMousePressed(e -> {
            // Vérifier si la souris est sur le contour du rectangle
            if (isOnRectangleBorder(e.getX(), e.getY())) {
                isDragging = true; // Commencer à dessiner la ligne
                startX = e.getX(); // Définir le point de départ de la ligne
                startY = e.getY();
            }
        });

        // Détection du mouvement de la souris pour dessiner la ligne en temps réel
        canvas.setOnMouseDragged(e -> {
            if (isDragging) {
                // Effacer la partie précédente de la ligne (si présente)
                redrawCanvas(canvasGC);

                // Dessiner une ligne dynamique depuis le rectangle
                canvasGC.setStroke(Color.RED); // Définir la couleur de la ligne
                canvasGC.setLineWidth(2); // Définir l'épaisseur de la ligne
                canvasGC.strokeLine(startX, startY, e.getX(), e.getY()); // Tracer la ligne
            }
        });

        // Détection du relâchement de la souris pour finaliser la ligne sur le cercle
        canvas.setOnMouseReleased(e -> {
            if (isDragging) {
                // Vérifier si la souris est sur le cercle pour relier
                if (e.getX() >= ovalX && e.getX() <= ovalX + 50 && e.getY() >= ovalY && e.getY() <= ovalY + 50) {
                    // Relier la ligne du point de départ vers le cercle
                    canvasGC.setStroke(Color.RED); // Définir la couleur de la ligne
                    canvasGC.setLineWidth(2); // Définir l'épaisseur de la ligne
                    canvasGC.strokeLine(startX, startY, e.getX(), e.getY()); // Dessiner la ligne finale
                    isLineDrawn = true; // La ligne est dessinée
                }
                isDragging = false; // Arrêter de dessiner la ligne
            }
        });

        // Boîte horizontale pour les boutons
        HBox buttonBox = new HBox(4, someButton, andButton, OrButton, notButton);
        buttonBox.setPadding(new javafx.geometry.Insets(10));
        buttonBox.setAlignment(Pos.TOP_LEFT);

        // Organisation des composants avec BorderPane
        BorderPane root = new BorderPane();
        root.setTop(buttonBox);
        root.setRight(canvas); // Canvas à droite

        // Configuration de la scène
        Scene scene = new Scene(root, 1000, 550);
        primaryStage.setTitle("Logisim - Clone");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Méthode pour dessiner un fond pointillé
    private void drawDottedBackground(GraphicsContext gc, Canvas canvas) {
        gc.setStroke(Color.GRAY); // Définir la couleur des pointillés

        // Dessiner des points sur le fond
        for (int i = 0; i < canvas.getHeight(); i += 20) { // Espacement vertical des points
            for (int j = 0; j < canvas.getWidth(); j += 20) {
                gc.fillOval(j - 1, i - 1, 1, 1); // Dessiner un petit point
            }
        }
    }

    // Redessiner le Canvas
    private void redrawCanvas(GraphicsContext gc) {
        // Effacer le canvas
        gc.clearRect(0, 0, 600, 400);

        // Redessiner le fond pointillé
        drawDottedBackground(gc, new Canvas(600, 400));

        // Redessiner les formes (rectangle et cercle)
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
        gc.strokeRect(rectX, rectY, 100, 50); // Dessiner le rectangle
        gc.strokeOval(ovalX, ovalY, 50, 50); // Dessiner le cercle
    }

    // Vérifier si un point est sur le bord du rectangle
    private boolean isOnRectangleBorder(double mouseX, double mouseY) {
        // Vérifier si le clic est près du bord du rectangle
        double tolerance = 5; // Tolérance pour savoir si on est près du bord du rectangle
        return (mouseX >= rectX - tolerance && mouseX <= rectX + 100 + tolerance &&
                (Math.abs(mouseY - rectY) <= tolerance || Math.abs(mouseY - (rectY + 50)) <= tolerance ||
                        mouseY >= rectY && mouseY <= rectY + 50));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
