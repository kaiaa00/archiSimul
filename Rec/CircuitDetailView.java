package Rec;

import circuit.*;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CircuitDetailView {
    private Canvas canvas;
    private GraphicsContext gc;
    private Circuit circuit;
    private Map<Fil, Point2D> filsSansDes = new HashMap<>();

    public CircuitDetailView(Canvas canvas, GraphicsContext gc, Circuit circuit) {
        this.canvas = canvas;
        this.gc = gc;
        this.circuit = circuit;
    }

    public void afficherCircuitDetaille() {
        dessinerFond();
        dessinerComposants();
        dessinerFils();
    }

    private void dessinerFond() {
        // Fond du canvas
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Grille
        gc.setStroke(Color.web("#34495E"));
        gc.setLineWidth(0.5);
        for (int x = 0; x < canvas.getWidth(); x += 20) {
            gc.strokeLine(x, 0, x, canvas.getHeight());
        }
        for (int y = 0; y < canvas.getHeight(); y += 20) {
            gc.strokeLine(0, y, canvas.getWidth(), y);
        }
    }

    private void dessinerComposants() {
        for (Composant c : circuit.getComposants()) {
            Color colorComp = determinerCouleurComposant(c);
            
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
                
                String texte;
                if (colorComp == Color.BLUE) {
                    texte = "X";
                } else if (colorComp == Color.RED) {
                    texte = "E";
                } else if (colorComp == Color.LIGHTGREEN) {
                    texte = "1";
                } else {
                    texte = "0";
                }
                
                gc.setFill(Color.WHITE);
                gc.setFont(new Font("Arial", 15));
                gc.fillText(texte, c.getX() + 10, c.getY() + 20);
            } else {
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                
                if (c instanceof PorteOU) {
                    PorteOU ou = (PorteOU) c;
                    gc.strokeRoundRect(c.getX(), c.getY(), 100, 70, 40, 350);
                    
                    gc.setFill(colorComp);
                    gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);
                    
                    Color val1 = determinerCouleurFil(ou.getEntree1());
                    Color val2 = determinerCouleurFil(ou.getEntree2());
                    
                    gc.setFill(val1);
                    gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10);
                    
                    gc.setFill(val2);
                    gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
                    
                    gc.setFill(Color.BLACK);
                    gc.setFont(new Font("Arial", 20));
                    gc.fillText("OR", c.getX() + 40, c.getY() + 40);
                } else if (c instanceof PorteET) {
                    PorteET et = (PorteET) c;
                    gc.strokeRoundRect(c.getX(), c.getY(), 100, 70, 60, 60);
                    
                    gc.setFill(colorComp);
                    gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);
                    
                    Color val1 = determinerCouleurFil(et.getEntree1());
                    Color val2 = determinerCouleurFil(et.getEntree2());
                    
                    gc.setFill(val1);
                    gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10);
                    
                    gc.setFill(val2);
                    gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
                    
                    gc.setFill(Color.BLACK);
                    gc.setFont(new Font("Arial", 20));
                    gc.fillText("AND", c.getX() + 35, c.getY() + 40);
                } else if (c instanceof PorteNON) {
                    PorteNON non = (PorteNON) c;
                    gc.strokeRoundRect(c.getX(), c.getY(), 100, 70, 50, 50);
                    
                    gc.setFill(colorComp);
                    gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);
                    
                    Color val = determinerCouleurFil(non.getEntree());
                    
                    gc.setFill(val);
                    gc.fillOval(c.getX() - 5, c.getY() + 30, 10, 10);
                    
                    gc.setFill(Color.BLACK);
                    gc.setFont(new Font("Arial", 20));
                    gc.fillText("NOT", c.getX() + 35, c.getY() + 40);
                }
            }
        }
    }

    private void dessinerFils() {
        for (Fil fil : circuit.getFils()) {
            Color couleur = determinerCouleurFil(fil);
            gc.setStroke(couleur);
            gc.setLineWidth(3);
            
            Point2D sourcePoint = trouverPointSortie(fil.getSource());
            Point2D destPoint;
            
            if (!fil.getDestination().isEmpty()) {
                Composant dest = fil.getDestination().getFirst();
                destPoint = trouverPointEntree(dest, fil);
            } else {
                destPoint = filsSansDes.get(fil);
                // Si pas de point final enregistré, on ne dessine pas
                if (destPoint == null) continue;
            }
            
            if (sourcePoint != null && destPoint != null) {
                gc.strokeLine(sourcePoint.getX(), sourcePoint.getY(),
                        destPoint.getX(), destPoint.getY());
            }
        }
    }

    private Point2D trouverPointSortie(List<Composant> sources) {
        if (!sources.isEmpty()) {
            Composant src = sources.getFirst();
            if (src instanceof PorteET || src instanceof PorteOU || src instanceof PorteNON) {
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
        if (dest instanceof PorteET) {
            PorteET et = (PorteET) dest;
            if (fil == et.getEntree1())
                return new Point2D(dest.getX() - 5, dest.getY() + 15);
            else if (fil == et.getEntree2())
                return new Point2D(dest.getX() - 5, dest.getY() + 50);
        } else if (dest instanceof PorteOU) {
            PorteOU ou = (PorteOU) dest;
            if (fil == ou.getEntree1())
                return new Point2D(dest.getX() - 5, dest.getY() + 15);
            else if (fil == ou.getEntree2())
                return new Point2D(dest.getX() - 5, dest.getY() + 50);
        } else if (dest instanceof PorteNON) {
            return new Point2D(dest.getX() - 5, dest.getY() + 35);
        } else if (dest instanceof Sortie) {
            return new Point2D(dest.getX() - 5, dest.getY() + 10);
        } else if (dest instanceof Constante) {
            return new Point2D(dest.getX() + 20, dest.getY() + 10);
        }
        return null;
    }

    private Color determinerCouleurComposant(Composant c) {
        QuBool valeur = c.evaluer();
        if (valeur == QuBool.TRUE) return Color.LIGHTGREEN;
        if (valeur == QuBool.FALSE) return Color.DARKGREEN;
        if (valeur == QuBool.ERROR) return Color.RED;
        return Color.BLUE; // NOTHING ou autre
    }

    private Color determinerCouleurFil(Fil fil) {
        QuBool valeur = fil.getValeur();
        if (valeur == QuBool.TRUE) return Color.LIGHTGREEN;
        if (valeur == QuBool.FALSE) return Color.DARKGREEN;
        if (valeur == QuBool.ERROR) return Color.RED;
        return Color.BLUE; // NOTHING ou autre
    }
}
