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



public class Main extends Application {
    // Variables pour gérer la position des formes
    private double rectX = 50, rectY = 50;  // Position initiale du rectangle
    private double ovalX = 350, ovalY = 50; // Position initiale de l'ovale
    private  double cirX =200 ,cirY =50 ;   // position initiale du cercle
    private  boolean moveR=false ;
    private  boolean moveO=false ;
    private  boolean moveC=false ;

    @Override
    public void start(Stage primaryStage) {


        // creation des boutons

        Button someButton = new Button("simulate");
        Button andButton  = new Button("And");
        Button OrButton  =new Button("Or");
        Button notButton =new Button("Not");
        Button cleanButton =new Button("Clean");


        // Création du Canvas central

        Canvas canvas = new Canvas(600, 400);
        GraphicsContext canvasGC = canvas.getGraphicsContext2D();
        drawDottedBackground(canvasGC, canvas);

        // Actions pour dessiner les formes sur le Canvas
        andButton.setOnAction(e -> {
            canvasGC.setStroke(Color.BLACK);  // Définir la couleur du contour
            canvasGC.setLineWidth(2);        // Définir l'épaisseur du contour
            canvasGC.strokeRect(rectX, rectY, 100, 50);
        });

        notButton.setOnAction(e -> {
            canvasGC.setStroke(Color.BLACK);   // Définir la couleur du contour
            canvasGC.setLineWidth(2);        // Définir l'épaisseur du contour
            canvasGC.strokeOval(cirX, cirY, 50, 50);
        });

        OrButton.setOnAction(e -> {
            canvasGC.setStroke(Color.BLACK);   // Définir la couleur du contour
            canvasGC.setLineWidth(2);        // Définir l'épaisseur du contour
            canvasGC.strokeOval(ovalX, ovalY, 100, 50);
        });
        // action pour nettoyer le canvas
        cleanButton.setOnAction(e->{
            canvasGC.clearRect(0, 0, 600, 400);
            drawDottedBackground(canvasGC, canvas);
        });

        // Détection du mouvement de la souris pour déplacer les formes
        canvas.setOnMousePressed(e -> {
            // Vérifier si la souris est sur le rectangle
            if (e.getX() >= rectX && e.getX() <= rectX + 100 && e.getY() >= rectY && e.getY() <= rectY + 50) {
                // La souris est sur le rectangle
                canvas.setOnMouseDragged(dragEvent -> {
                    // Déplacer le rectangle avec la souris
                    rectX = dragEvent.getX() - 50; // Ajuster la position du rectangle
                    rectY = dragEvent.getY() - 50; // Ajuster la position du rectangle
                    moveR=true;
                    redrawCanvas(canvasGC); // Redessiner le canvas
                });
            }
            // verifier si la souris est sur le cercle
            if (e.getX() >= cirX && e.getX() <= cirX + 100 && e.getY() >= cirY && e.getY() <= cirY + 50) {
                // La souris est sur le rectangle
                canvas.setOnMouseDragged(dragEvent -> {
                    // Déplacer le rectangle avec la souris
                    cirX = dragEvent.getX() - 50; // Ajuster la position du cecle
                    cirY = dragEvent.getY() - 50; // Ajuster la position du cercle
                    moveC=true ;
                    redrawCanvas(canvasGC); // Redessiner le canvas
                });
            }
            // Vérifier si la souris est sur l'ovale
            if (e.getX() >= ovalX && e.getX() <= ovalX + 50 && e.getY() >= ovalY && e.getY() <= ovalY + 50) {
                // La souris est sur l'ovale
                canvas.setOnMouseDragged(dragEvent -> {
                    // Déplacer l'ovale avec la souris
                    ovalX = dragEvent.getX() - 25; // Ajuster la position de l'ovale
                    ovalY = dragEvent.getY() - 25; // Ajuster la position de l'ovale
                    moveO=true;
                    redrawCanvas(canvasGC); // Redessiner le canvas
                });
            }
        });


        HBox buttonBox =new HBox(5,someButton,cleanButton,andButton,OrButton,notButton);
        buttonBox.setPadding(new javafx.geometry.Insets(10));
        buttonBox.setAlignment(Pos.TOP_LEFT);

        // Organisation des composants avec BorderPane
        BorderPane root = new BorderPane();
        root.setTop(buttonBox);
        root.setRight(canvas); // Canvas  a droit

        // Configuration de la scène
        Scene scene = new Scene(root, 1000, 550);
        primaryStage.setTitle("Logisim - Clone");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    // Méthode pour dessiner un fond pointillé
    private void drawDottedBackground(GraphicsContext gc, Canvas canvas) {
        gc.setStroke(Color.GRAY); // Définir la couleur des pointillés

        // Dessiner des lignes horizontales pointillées sur tout le Canvas
        for (int i = 0; i < canvas.getHeight(); i += 20) { // Espacement vertical des lignes
            for (int j = 0; j < canvas.getWidth(); j += 20) {
                gc.fillOval(j-1  , i-1 ,1,1);
            }
        }


    }
    // Redessiner le Canvas
    private void redrawCanvas(GraphicsContext gc) {
        // Effacer le canvas
        gc.clearRect(0, 0, 600, 400);

        // Redessiner le fond pointillé
        drawDottedBackground(gc, new Canvas(600, 400));
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
        // Redessiner les formes (rectangle et ovale)
        if (moveR) {
            gc.strokeRect(rectX, rectY, 100, 50); // Dessiner le rectangle
        }
        if (moveO)
        {
            gc.strokeOval(ovalX, ovalY, 100, 50); // Dessiner l'ovale
        }
        if (moveC)
        {
            gc.strokeOval(cirX,cirY,50,50);   //Desiner le cercle
        }



    }
    public static void main(String[] args) {
        launch(args);
    }
}
