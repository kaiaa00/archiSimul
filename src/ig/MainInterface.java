package ig;
import circuit.* ;
import Rec.*;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class MainInterface extends Application {

    private final List<Shape> shapes = new ArrayList<>(); // Liste des formes
    private final List<Line> lines = new ArrayList<>(); // Liste des lignes
    // private List<Composant> composants=new ArrayList<>();

    private Point startPoint = null; // Point de départ pour dessiner une ligne
    private boolean isDrawingLine = false; // Mode dessin de ligne
    private Shape selectedShape = null; // La forme sélectionnée pour le déplacement
    private double offsetX, offsetY; // Offsets pour déplacer la forme

    @Override
    public void start(Stage primaryStage) {

        // Les boutons
        Button helpButton =new Button("help");
        Button andButton = new Button("And");
        Button orButton = new Button("Or");
        Button notButton = new Button("Not");
        Button cleanButton = new Button("Clean");
        Button simulateButton =new Button("Simulate");
        Button superComposantButton = new Button("Super-Composant");

        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        drawDottedBackground(gc, canvas);

        //ajout gestion du boutton superComposant
        SuperComposant superComposant = new SuperComposant("SuperComp1", 0, 0, new Circuit());
        SuperComposantView superComposantView = new SuperComposantView(canvas, gc, superComposant); 
        superComposantButton.setOnAction(e -> {
            superComposantView.resetCanvas();
            superComposantView.afficherSuperComposant();
        });

        HBox buttonBox = new HBox(6, andButton, orButton, notButton,simulateButton, cleanButton ,helpButton);
        buttonBox.setPadding(new Insets(10));
        buttonBox.setAlignment(Pos.TOP_LEFT);

        BorderPane root = new BorderPane();
        root.setTop(buttonBox);
        root.setRight(canvas);

        Scene scene = new Scene(root, 1000, 600);
        primaryStage.setTitle("Logisim - Clone");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Nettoyer le canvas
        cleanButton.setOnAction(e -> {
            shapes.clear();
            lines.clear();
            redrawCanvas(gc);
        });

        // Ajouter un rectangle
        andButton.setOnAction(e -> {

            Shape rect = new Shape("and", 100, 100, 100, 50);



            shapes.add(rect);
            redrawCanvas(gc);
        });

        // Ajouter un ovale
        orButton.setOnAction(e -> {
            Shape oval = new Shape("oval", 300, 100, 100, 50);
            shapes.add(oval);
            redrawCanvas(gc);
        });

        // Ajouter un cercle
        notButton.setOnAction(e -> {
            Shape circle = new Shape("circle", 500, 100, 50, 50);
            shapes.add(circle);
            redrawCanvas(gc);
        });

        // Gestion des clics souris pour dessiner des lignes et déplacer des formes
        canvas.setOnMousePressed(e -> {
            double mouseX = e.getX();
            double mouseY = e.getY();

            // Vérifier si un point rouge est cliqué
            for (Shape shape : shapes) {
                Point point = shape.getClickedPoint(mouseX, mouseY);
                if (point != null) {
                    isDrawingLine = true;
                    startPoint = point;
                    return;
                }
            }

            // Vérifier si une forme est cliquée pour la déplacer
            for (Shape shape : shapes) {
                if (shape.isInside(mouseX, mouseY)) {
                    offsetX = mouseX - shape.x;
                    offsetY = mouseY - shape.y;
                    selectedShape=shape;
                    return;
                }
            }
        });

        canvas.setOnMouseDragged(e -> {
            double mouseX = e.getX();
            double mouseY = e.getY();

            if (isDrawingLine) {
                // Mise à jour de la ligne temporaire
                redrawCanvas(gc);
                gc.setStroke(Color.RED);
                gc.setLineWidth(4);
                gc.strokeLine(startPoint.x, startPoint.y, mouseX, mouseY);
            } else if (selectedShape != null) {
                // Déplacer la forme
                selectedShape.moveTo(mouseX - offsetX, mouseY - offsetY);
                redrawCanvas(gc);
            }
        });
        // Gestion du relachement de la souris
        canvas.setOnMouseReleased(e -> {
            if (isDrawingLine) {
                boolean lineAdded = false ;
                // Finaliser la ligne en la connectant à un point
                for (Shape shape : shapes) {
                    Point endPoint = shape.getClickedPoint(e.getX(), e.getY());
                    if (endPoint != null && endPoint != startPoint) {
                        lines.add(new Line(startPoint, endPoint));
                        lineAdded=true ;
                        break;
                    }
                }
                if (!lineAdded && startPoint!=null)
                {
                    Point endPoint= new Point(e.getX(),e.getY());
                    lines.add(new Line(startPoint,endPoint));
                }
                isDrawingLine = false;
                startPoint = null;
                redrawCanvas(gc);
            }

            selectedShape = null; // Désélectionner la forme
        });
    }
    // dessine un arriere plan quadrillé
    private void redrawCanvas(GraphicsContext gc) {
        gc.clearRect(0, 0, 800, 600);
        drawDottedBackground(gc, new Canvas(800, 600));

        // Redessiner toutes les formes
        for (Shape shape : shapes) {
            shape.draw(gc);
        }

        // Redessiner toutes les lignes
        gc.setStroke(Color.RED);
        gc.setLineWidth(4);
        for (Line line : lines) {
            gc.strokeLine(line.start.x, line.start.y, line.end.x, line.end.y);
        }
    }

    private void drawDottedBackground(GraphicsContext gc, Canvas canvas) {
        gc.setStroke(Color.GRAY);
        for (int i = 0; i < canvas.getHeight(); i += 20) {
            for (int j = 0; j < canvas.getWidth(); j += 20) {
                gc.fillOval(j - 1, i - 1, 1, 1);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    // Classe représentant une forme
    private static class Shape {
        String type;
        double x, y, width, height;

        public Shape(String type, double x, double y, double width, double height) {
            this.type = type;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        // dessine la figure et les points les rouges
        public void draw(GraphicsContext gc) {
            gc.setStroke(Color.BLACK);
            gc.setLineWidth(3);

            // Dessiner la forme
            switch (type) {
                case "rectangle":
                    gc.strokeRect(x, y, width, height);

                    gc.setFill(Color.RED);
                    gc.fillOval(getPoints().getFirst().x - 3, getPoints().getFirst().y - 3, 6, 6);
                    // Dessiner les points bleus
                    gc.setFill(Color.BLUE);
                    for (int i =1 ;i< getPoints().size() - 1;i++ ) {
                        gc.fillOval(getPoints().get(i).x - 3, getPoints().get(i).y - 3, 6, 6);
                    }

                    break;
                case "oval":
                    gc.strokeOval(x, y, width, height);
                    break;
                case "circle" :
                    gc.strokeOval(x, y, width, height);
            }

            // Dessiner les points rouges
            gc.setFill(Color.RED);
            for (Point point : getPoints()) {
                gc.fillOval(point.x - 3, point.y - 3, 6, 6);
            }
        }
        // verifie si la souris est à l'interieur de la figure
        public boolean isInside(double mouseX, double mouseY) {
            return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
        }
        // deplacer la forme
        public void moveTo(double newX, double newY) {
            this.x = newX;
            this.y = newY;
        }
        // obtenir les points rouges de la forme
        public List<Point> getPoints() {
            List<Point> points = new ArrayList<>();
            points.add(new Point(x, y + height / 2)); // Gauche
            points.add(new Point(x + width, y + height / 2)); // Droite
            return points;
        }
        // retourne le point rouge qui a ete clique
        public Point getClickedPoint(double mouseX, double mouseY) {
            for (Point point : getPoints()) {
                if (point.isNear(mouseX, mouseY)) {
                    return point;
                }
            }
            return null;
        }
    }

    // Classe représentant un point
    private static class Point {
        double x, y; //

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
        //  verifie si une ligne est proche de ce point

        public boolean isNear(double mouseX, double mouseY) {
            double tolerance = 5;
            return Math.abs(mouseX - x) <= tolerance && Math.abs(mouseY - y) <= tolerance;
        }
    }

    // Classe représentant une ligne
    private static class Line {
        Point start, end; // points de depart et d'arrivée de la ligne

        public Line(Point start, Point end) {
            this.start = start;
            this.end = end;
        }
    }
}