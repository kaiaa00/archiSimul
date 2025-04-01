package Rec;
import circuit.*;
import java.util.*;
import javafx.scene.text.Font;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SuperComposantView {
    private Canvas canvas;
    private GraphicsContext gc;
    private SuperComposant superComposant;
    int boxX = 180;
    int boxY = 120;
    int boxWidth = 150;
    int boxHeight = 70;
    int pointSize = 25; // taille des points

    public SuperComposantView(Canvas canvas, GraphicsContext gc, SuperComposant superComposant) {
        this.canvas = canvas;
        this.gc = gc;
        this.superComposant = superComposant;
    }

    public SuperComposant getSuperComposant() {
        return superComposant;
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
        gc.setFill(Color.WHITE);
        gc.fillRect(boxX, boxY, boxWidth, boxHeight);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(4);
        gc.strokeRect(boxX, boxY, boxWidth, boxHeight);
    }

    //dessine les points entrees/sorties
    private void dessinerPointsConnexion() {
        Circuit circuit = superComposant.getCircuit();
        List<Composant> entrees = new ArrayList<>();
        List<Composant> sorties = new ArrayList<>();

        // Séparation des entrées et sorties
        for (Composant c : circuit.getComposants()) {
            if (c instanceof Constante)
                entrees.add(c);
            if (c instanceof Sortie)
                sorties.add(c);
        }

        //dessiner les entrées à gauche
        gestionPoints(entrees, boxX - pointSize/2 , true);

        //dessiner les sorties à droite
        gestionPoints(sorties, boxX + boxWidth - pointSize/2, false);
    }


    private void dessinerPoint(double x, double y, QuBool signal) {

        //bordure point
        gc.setFill(Color.BLACK);
        gc.fillOval(x, y, pointSize, pointSize);

        //fond blanc
        gc.setFill(Color.WHITE);
        gc.fillOval(x + 2, y + 2, pointSize - 4, pointSize - 4);

        //centre couleur du signal
        gc.setFill(getCouleurPourSignal(signal));
        gc.fillOval(x + 4, y + 4, pointSize - 8, pointSize - 8);

        //valeur du signal
        String valeur = getTextePourSignal(signal);
        if (!valeur.isEmpty()) {
            gc.setFill(Color.BLACK);
            gc.setFont(new Font(14));
            gc.fillText(valeur, x + pointSize/2 - 3, y + pointSize/2 + 4);
        }
    }

    private void gestionPoints(List<Composant> composants, double xPos, boolean isEntree) {
        if (composants.isEmpty()) return;

        //System.out.println(composants.get(0).getClass().getName());
        int nbPoints = composants.size();
        double margeMin = 5; //marge haute basse
        double hauteurDispo = boxHeight - 2 * margeMin - pointSize;

        //centrer si 1 seul point
        if (nbPoints == 1) {
            dessinerPoint(xPos, boxY + boxHeight/2 - pointSize/2, composants.get(0).evaluer());
            return;
        }

        //placement de plusieurs points(calcul de l'espacement necessaire)
        double espacement = hauteurDispo / (nbPoints - 1);

        //premier point
        double yPos = boxY + margeMin;
        for (Composant c : composants) {
            if (yPos + pointSize > boxY + boxHeight) {
                break; //on sort de la boite donc on ne dessine plus de point
            }

            dessinerPoint(xPos, yPos, c.evaluer());
            yPos += espacement;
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
            case TRUE:
                return "1";
            case FALSE:
                return "0";
            case ERROR:
                return "E";
            default:
                return "";
        }
    }
}