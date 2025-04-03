
package Rec;

import circuit.*;
        import java.util.*;
        import javafx.geometry.*;
        import javafx.scene.text.Font;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.layout.StackPane;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SuperComposantView {
    private Canvas canvas;
    private GraphicsContext gc;
    private SuperComposant superComposant;
    private List<Point2D> entreePoints = new ArrayList<>(); // Points d'entrée
    private List<Point2D> sortiePoints = new ArrayList<>(); // Points de sortie
    private int boxX = 180; // Position X de la boîte noire
    private int boxY = 120; // Position Y de la boîte noire
    private int boxWidth = 150;
    private int boxHeight = 70;
    private int pointSize = 25;

    public SuperComposantView(Canvas canvas, GraphicsContext gc, SuperComposant superComposant) {
        this.canvas = canvas;
        this.gc = gc;
        this.superComposant = superComposant;
    }

    public SuperComposant getSuperComposant() {
        return superComposant;
    }
    // Getters pour accéder aux points et aux offsets
    public List<Point2D> getEntreePoints() {
        return entreePoints;
    }

    public List<Point2D> getSortiePoints() {
        return sortiePoints;
    }

    // Ajout des getters pour boxX et boxY
    public int getBoxX() {
        return boxX;
    }

    public int getBoxY() {
        return boxY;
    }

    // Modifiez gestionPoints pour stocker les positions
    private void gestionPoints(List<Composant> composants, double xPos, boolean isEntree) {
        if (composants.isEmpty()) return;

        int nbPoints = composants.size();
        double margeMin = 5;
        double hauteurDispo = boxHeight - 2 * margeMin - pointSize;

        List<Point2D> points = isEntree ? entreePoints : sortiePoints;
        points.clear(); // Réinitialiser la liste

        if (nbPoints == 1) {
            double yPos = boxY + boxHeight / 2 - pointSize / 2;
            dessinerPoint(xPos, yPos, composants.get(0).evaluer());
            points.add(new Point2D(xPos + pointSize / 2, yPos + pointSize / 2));
            return;
        }

        double espacement = hauteurDispo / (nbPoints - 1);
        double yPos = boxY + margeMin;
        for (Composant c : composants) {
            if (yPos + pointSize > boxY + boxHeight) break;
            dessinerPoint(xPos, yPos, c.evaluer());
            points.add(new Point2D(xPos + pointSize / 2, yPos + pointSize / 2));
            yPos += espacement;
        }
    }

    public void afficherDansNouvelleFenetre() {
        Stage newStage = new Stage();
        newStage.setTitle("Super Composant");

        Canvas newCanvas = new Canvas(400, 300);
        GraphicsContext newGc = newCanvas.getGraphicsContext2D();

        SuperComposantView newView = new SuperComposantView(newCanvas, newGc, superComposant);
        newView.afficherSuperComposant();

        StackPane root = new StackPane(newCanvas);
        Scene scene = new Scene(root, 400, 300);
        newStage.setScene(scene);
        newStage.show();
    }

    public void afficherSuperComposant() {
        resetCanvas();
        afficherBoiteNoire();
        dessinerPointsConnexion();
    }

    public void resetCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        dessinerGrille();
    }

    public void dessinerGrille() {
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.setStroke(Color.web("#34495E"));
        gc.setLineWidth(0.5);
        for (int x = 0; x < canvas.getWidth(); x += 20)
            gc.strokeLine(x, 0, x, canvas.getHeight());
        for (int y = 0; y < canvas.getHeight(); y += 20)
            gc.strokeLine(0, y, canvas.getWidth(), y);
    }

    private void afficherBoiteNoire() {
        gc.clearRect(boxX, boxY, boxWidth, boxHeight); // Efface le fond
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(3);
        gc.strokeRoundRect(boxX, boxY, boxWidth, boxHeight, 40, 40);
    }

    private void dessinerPointsConnexion() {
        Circuit circuit = superComposant.getCircuit();
        List<Composant> entrees = new ArrayList<>();
        List<Composant> sorties = new ArrayList<>();

        for (Composant c : circuit.getComposants()) {
            if (c instanceof Constante)
                entrees.add(c);
            if (c instanceof Sortie)
                sorties.add(c);
        }

        gestionPoints(entrees, boxX - pointSize / 2, true);
        gestionPoints(sorties, boxX + boxWidth - pointSize / 2, false);
    }

    private void dessinerPoint(double x, double y, QuBool signal) {
        gc.setFill(Color.BLACK);
        gc.fillOval(x, y, pointSize, pointSize);

        gc.setFill(Color.WHITE);
        gc.fillOval(x + 2, y + 2, pointSize - 4, pointSize - 4);

        gc.setFill(getCouleurPourSignal(signal));
        gc.fillOval(x + 4, y + 4, pointSize - 8, pointSize - 8);

        String valeur = getTextePourSignal(signal);
        if (!valeur.isEmpty()) {
            gc.setFill(Color.BLACK);
            gc.setFont(new Font(14));
            gc.fillText(valeur, x + pointSize / 2 - 3, y + pointSize / 2 + 4);
        }
    }

    private Color getCouleurPourSignal(QuBool signal) {
        switch (signal) {
            case TRUE: return Color.LIGHTGREEN;
            case FALSE: return Color.DARKGREEN;
            case ERROR: return Color.RED;
            case NOTHING: return Color.GRAY;
            default: return Color.BLACK;
        }
    }

    private String getTextePourSignal(QuBool signal) {
        switch (signal) {
            case TRUE: return "1";
            case FALSE: return "0";
            case ERROR: return "E";
            default: return "";
        }
    }
}
