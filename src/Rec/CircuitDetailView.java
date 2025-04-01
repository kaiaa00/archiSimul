package Rec;

import ig.ControllerView;
import java.util.*;
import circuit.*;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.geometry.Point2D;

import java.util.HashMap;
import java.util.Map;

public class CircuitDetailView {
    private final SuperComposant superComposant;
    private final Canvas canvas;
    private final GraphicsContext gc;
    private final Circuit circuitInterne;
    private final ControllerView controller;
    private final Map<Fil, Point2D> filsSansDes = new HashMap<>();

    public CircuitDetailView(SuperComposant superComposant, ControllerView controller) {
        this.superComposant = superComposant;
        this.circuitInterne = superComposant.getCircuit();
        this.controller = controller;
        this.canvas = new Canvas(400, 300); // Taille de la fenêtre
        this.gc = canvas.getGraphicsContext2D();
    }

    public void afficherDansNouvelleFenetre() {
        Stage stage = new Stage();
        stage.setTitle("Circuit Interne");

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, 400, 300);
        stage.setScene(scene);

        // Dessiner le circuit interne
        dessinerCanvas();
        redessinerCanvas();

        stage.show();
    }

    private void dessinerCanvas() {
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.setStroke(Color.web("#34495E"));
        gc.setLineWidth(0.5);
        for (int x = 0; x < canvas.getWidth(); x += 20) {
            gc.strokeLine(x, 0, x, canvas.getHeight());
        }
        for (int y = 0; y < canvas.getHeight(); y += 20) {
            gc.strokeLine(0, y, canvas.getWidth(), y);
        }
    }

    private void redessinerCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        dessinerCanvas();

        // Dessiner les composants
        for (Composant c : circuitInterne.getComposants()) {
            Color colorComp = controller.getCouleurComp(c);
            if (c instanceof Constante) {
                gc.setFill(colorComp);
                gc.fillRect(c.getX(), c.getY(), 20, 20);
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRect(c.getX(), c.getY(), 20, 20);
                gc.setFill(colorComp);
                gc.fillOval(c.getX() + 15, c.getY() + 6, 10, 10);
                gc.setFill(Color.WHITE);
                gc.setFont(new Font("Arial", 15));
                gc.fillText((colorComp == Color.LIGHTGREEN) ? "1" : "0", c.getX() + 7, c.getY() + 16);
            } else if (c instanceof Sortie) {
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeOval(c.getX(), c.getY(), 25, 25);
                gc.setFill(colorComp);
                gc.fillOval(c.getX() + 5, c.getY() + 5, 15, 15);
                gc.fillOval(c.getX() - 5, c.getY() + 7, 10, 10);
                String texte = switch (colorComp.toString()) {
                    case "0xff0000ff" -> "X"; // BLUE
                    case "0xffff0000ff" -> "E"; // RED
                    case "0x90ee90ff" -> "1"; // LIGHTGREEN
                    default -> "0";
                };
                gc.setFill(Color.WHITE);
                gc.setFont(new Font("Arial", 15));
                gc.fillText(texte, c.getX() + 10, c.getY() + 20);
            } else {
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRoundRect(c.getX(), c.getY(), 100, 70, 40, 40);
                if (c instanceof PorteOU ou) {
                    gc.setFill(colorComp);
                    gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);
                    Color filColour = controller.getCouleur(ou.getEntree1());
                    gc.setFill(filColour);
                    gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10);
                    filColour = controller.getCouleur(ou.getEntree2());
                    gc.setFill(filColour);
                    gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
                } else if (c instanceof PorteET et) {
                    gc.setFill(colorComp);
                    gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);
                    Color filColour = controller.getCouleur(et.getEntree1());
                    gc.setFill(filColour);
                    gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10);
                    filColour = controller.getCouleur(et.getEntree2());
                    gc.setFill(filColour);
                    gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
                } else if (c instanceof PorteNON non) {
                    gc.setFill(colorComp);
                    gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);
                    Color filColour = controller.getCouleur(non.getEntree());
                    gc.setFill(filColour);
                    gc.fillOval(c.getX() - 5, c.getY() + 30, 10, 10);
                }
            }
        }

        // Dessiner les fils
        for (Fil fil : circuitInterne.getFils()) {
            Color couleur = controller.getCouleur(fil);
            gc.setStroke(couleur);
            gc.setLineWidth(3);
            Point2D sourcePoint = trouverPointSortie(fil.getSource());
            Point2D destPoint = !fil.getDestination().isEmpty() ?
                    trouverPointEntree(fil.getDestination().getFirst(), fil) :
                    filsSansDes.get(fil);
            if (sourcePoint != null && destPoint != null) {
                gc.strokeLine(sourcePoint.getX(), sourcePoint.getY(),
                        destPoint.getX(), destPoint.getY());
            }
        }
    }

    private Point2D trouverPointSortie(List<Composant> sources) {
        if (!sources.isEmpty()) {
            Composant src = sources.getFirst();
            if (src instanceof PorteET || src instanceof PorteOU) {
                return new Point2D(src.getX() + 100, src.getY() + 35);
            } else if (src instanceof PorteNON) {
                return new Point2D(src.getX() + 100, src.getY() + 35);
            } else if (src instanceof Constante) {
                return new Point2D(src.getX() + 20, src.getY() + 10);
            } else if (src instanceof Sortie) {
                return new Point2D(src.getX() - 5, src.getY() + 10);
            }
        }
        return null;
    }

    private Point2D trouverPointEntree(Composant dest, Fil fil) {
        if (dest == null) return null;
        switch (dest) {
            case PorteET et -> {
                if (fil == et.getEntree1())
                    return new Point2D(dest.getX() - 5, dest.getY() + 15);
                else if (fil == et.getEntree2()) {
                    return new Point2D(dest.getX() - 5, dest.getY() + 50);
                }
            }
            case PorteOU ou -> {
                if (fil == ou.getEntree1())
                    return new Point2D(dest.getX() - 5, dest.getY() + 15);
                else if (fil == ou.getEntree2()) {
                    return new Point2D(dest.getX() - 5, dest.getY() + 50);
                }
            }
            case PorteNON non -> {
                return new Point2D(non.getX() - 5, non.getY() + 35);
            }
            case Sortie sortie -> {
                return new Point2D(sortie.getX() - 5, sortie.getY() + 10);
            }
            case Constante constante -> {
                return new Point2D(constante.getX() + 20, constante.getY() + 10);
            }
            default -> {}
        }
        return null;
    }
}