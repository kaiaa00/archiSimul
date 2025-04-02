package Rec;

import ig.ControllerView;
import circuit.*;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.geometry.Point2D;
import javafx.scene.input.ScrollEvent;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CircuitDetailView {
    private final SuperComposant superComposant;
    private final Canvas canvas;
    private final GraphicsContext gc;
    private final Circuit circuitInterne;
    private final ControllerView controller;
    private final Map<Fil, Point2D> filsSansDes = new HashMap<>();

    // Variables pour le panning et le zoom
    private double offsetX = 0;
    private double offsetY = 0;
    private double zoom  = 0.5;
    private double navigX, navigY;

    public CircuitDetailView(SuperComposant superComposant, ControllerView controller) {
        this.superComposant = superComposant;
        this.circuitInterne = superComposant.getCircuit();
        this.controller = controller;
        this.canvas = new Canvas(400, 200); // Taille de la fenêtre
        this.gc = canvas.getGraphicsContext2D();
    }

    public void afficherDansNouvelleFenetre() {
        Stage stage = new Stage();
        stage.setTitle("Circuit Interne ");

        StackPane pane = new StackPane(canvas);
        Scene scene = new Scene(pane, 400, 300);
        stage.setScene(scene);

        // Dessiner le circuit interne initialement
        redessinerCanvas();

        // Gestion du clic pour ouvrir les sous-circuits
        canvas.setOnMouseClicked(e -> {
            double pressionX = (e.getX() - offsetX) / zoom;
            double pressionY = (e.getY() - offsetY) / zoom;
            pressionSouris(pressionX, pressionY);
        });

        // navigation avec deux doigts simulée par glisser
        canvas.setOnMousePressed(e -> {
             navigX= e.getX() - offsetX;
             navigY = e.getY() - offsetY;
        });

        canvas.setOnMouseDragged(e -> {
            offsetX = e.getX() - navigX;
            offsetY = e.getY() - navigY;
            redessinerCanvas(); // Redessiner avec le nouvel offset
        });

        // gestion du zoom avec un geste de deux doigts
        canvas.addEventHandler(ScrollEvent.SCROLL, e -> {
            double zoomFactor = 1.05;
            double deltaY = e.getDeltaY();
            if (deltaY > 0) {
                zoom *= zoomFactor; // Zoom in
            } else if (deltaY < 0) {
                zoom /= zoomFactor; // Zoom out
                if (zoom < 0.1) zoom = 0.1; // Limite minimale
            }
            redessinerCanvas(); // Redessiner avec la nouvelle échelle
        });

        stage.show();
    }

    private void dessinerCanvas() {
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth() / zoom, canvas.getHeight() / zoom);
        //probleme à cause du zoom
        /*gc.setStroke(Color.web("#34495E"));
        gc.setLineWidth(0.5 / scale);
        for (int x = 0; x < canvas.getWidth() / scale; x += 20) {
            gc.strokeLine(x, 0, x, canvas.getHeight() / scale);
        }
        for (int y = 0; y < canvas.getHeight() / scale; y += 20) {
            gc.strokeLine(0, y, canvas.getWidth() / scale, y);
        }*/
    }

    private void redessinerCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.save(); // Sauvegarder l'état
        gc.scale(zoom, zoom); // Appliquer le zoom
        gc.translate(offsetX / zoom, offsetY / zoom); // Appliquer le zoom effectué avec les doigts
        dessinerCanvas(); // Dessiner la grille

        // Dessiner les composants
        for (Composant c : circuitInterne.getComposants()) {
            Color colorComp = controller.getCouleurComp(c);
            if (c instanceof SuperComposant sc) {
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(4 / zoom);
                gc.strokeRect(c.getX(), c.getY(), 150, 70);
                Circuit circuit = sc.getCircuit();
                List<Composant> entrees = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Constante).toList();
                List<Composant> sorties = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Sortie).toList();

                int nbEntrees = entrees.size();
                int nbSorties = sorties.size();
                double ySpacingEntree = nbEntrees > 1 ? 60.0 / (nbEntrees - 1) : 0;
                double ySpacingSortie = nbSorties > 1 ? 60.0 / (nbSorties - 1) : 0;

                for (int i = 0; i < nbEntrees; i++) {
                    double yPos = c.getY() + 5 + i * ySpacingEntree;
                    gc.setFill(controller.getCouleurComp(entrees.get(i)));
                    gc.fillOval(c.getX() - 5, yPos, 10, 10);
                }

                for (int i = 0; i < nbSorties; i++) {
                    double yPos = c.getY() + 5 + i * ySpacingSortie;
                    gc.setFill(controller.getCouleurComp(sorties.get(i)));
                    gc.fillOval(c.getX() + 145, yPos, 10, 10);
                }
            } else if (c instanceof Constante) {
                gc.setFill(colorComp);
                gc.fillRect(c.getX(), c.getY(), 20, 20);
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3 / zoom);
                gc.strokeRect(c.getX(), c.getY(), 20, 20);
                gc.setFill(colorComp);
                gc.fillOval(c.getX() + 15, c.getY() + 6, 10, 10);
                //pas jolie au zoom
                //gc.setFill(Color.WHITE);
                //gc.setFont(new Font("Arial", 15 / scale));
                //gc.fillText((colorComp == Color.LIGHTGREEN) ? "1" : "0", c.getX() + 7, c.getY() + 16);
            } else if (c instanceof Sortie) {
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3 / zoom);
                gc.strokeOval(c.getX(), c.getY(), 25, 25);
                gc.setFill(colorComp);
                gc.fillOval(c.getX() + 5, c.getY() + 5, 15, 15);
                gc.fillOval(c.getX() - 5, c.getY() + 7, 10, 10);
                /*String texte = switch (colorComp.toString()) {
                    case "0xff0000ff" -> "X"; // BLUE
                    case "0xffff0000ff" -> "E"; // RED
                    case "0x90ee90ff" -> "1"; // LIGHTGREEN
                    default -> "0";
                };*/
                //gc.setFill(Color.WHITE);
                //gc.setFont(new Font("Arial", 15 / scale));
                //gc.fillText(texte, c.getX() + 10, c.getY() + 20);
            } else {
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3 / zoom);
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
            gc.setLineWidth(3 / zoom);
            Point2D sourcePoint = trouverPointSortie(fil.getSource());
            Point2D destPoint = !fil.getDestination().isEmpty() ?
                    trouverPointEntree(fil.getDestination().getFirst(), fil) :
                    filsSansDes.get(fil);
            if (sourcePoint != null && destPoint != null) {
                gc.strokeLine(sourcePoint.getX(), sourcePoint.getY(),
                        destPoint.getX(), destPoint.getY());
            }
        }
        gc.restore(); // Restaurer l'état
    }

    private void pressionSouris(double x, double y) {
        for (Composant c : circuitInterne.getComposants()) {
            if (c instanceof SuperComposant sc) {
                if (x >= c.getX() && x <= c.getX() + 150 && y >= c.getY() && y <= c.getY() + 70) {
                    CircuitDetailView subDetailView = new CircuitDetailView(sc, controller);
                    subDetailView.afficherDansNouvelleFenetre();
                    return;
                }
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
            } else if (src instanceof SuperComposant sc) {
                // Trouver la sortie correspondante dans le circuit interne
                Circuit circuitInterne = sc.getCircuit();
                List<Composant> sorties = circuitInterne.getComposants().stream()
                        .filter(comp -> comp instanceof Sortie).toList();

                // Trouver quelle sortie du SuperComposant est connectée
                if (!sorties.isEmpty()) {
                    int index = 0;
                    double ySpacing = sorties.size() > 1 ? 60.0 / (sorties.size() - 1) : 0;
                    double yPos = src.getY() + 5 + index * ySpacing;
                    return new Point2D(src.getX() + 145, yPos);
                }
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
            case SuperComposant sc -> {
                // Trouver l'entrée correspondante dans le circuit interne
                Circuit circuitInterne = sc.getCircuit();
                List<Composant> entrees = circuitInterne.getComposants().stream()
                        .filter(comp -> comp instanceof Constante).toList();

                // Trouver quelle entrée du SuperComposant est connectée
                if (!entrees.isEmpty()) {
                    int index = 0; // Vous devrez peut-être trouver le bon index
                    double ySpacing = entrees.size() > 1 ? 60.0 / (entrees.size() - 1) : 0;
                    double yPos = sc.getY() + 5 + index * ySpacing;
                    return new Point2D(sc.getX() - 5, yPos);
                }
            }
            default -> {}
        }
        return null;
    }
}