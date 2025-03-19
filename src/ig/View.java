package ig;

import circuit.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Pair;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class View extends Application {
    private ControllerView  controller;
    private Canvas canvas;
    private GraphicsContext gc;
    private boolean simulateActive = false; // pour savoir si le bouton de simulation a etait activé
    private Composant composantSelect = null;  // le composant qui a ete cliqué
    private double offsetX, offsetY; // pour le deplacement des composants sur canvas
    private boolean surPoint=false;  // le point de connexion qui a ete cliqué
   private boolean entree1=false;

    private double posX = -1, posY = -1; // Coordonnées de la ligne temporaire

    @Override
    public void start(Stage primaryStage) {
        controller = new ControllerView(this, new Circuit());
        canvas = new Canvas(900, 600);
        gc = canvas.getGraphicsContext2D();
        dessinerCanvas();

        //  les  Boutons
        Button ConstanteButton = StyledButton("CONSTANTE");
        Button SortieButton=StyledButton("Sortie");
        Button EtButton = StyledButton("AND");
        Button OuButton = StyledButton("OR");
        Button NonButton = StyledButton("NOT");
        Button SimulateButton = StyledButton("SIMULATE");
        Button ResetButton = StyledButton("RESET");
        Button helpButton = StyledButton("HELP");

        HBox buttonBox = new HBox(15,ConstanteButton, SortieButton, EtButton, OuButton, NonButton, SimulateButton, ResetButton, helpButton);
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

        GestionnairesEvenements(ConstanteButton, SortieButton,EtButton, OuButton, NonButton, SimulateButton, ResetButton);
        redrawCanvas();
    }

  // methode pour styliser les boutons
    private Button StyledButton(String text) {
        Button button = new Button(text);
        button.setFont(new Font("Arial", 14));
        button.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-padding: 15px 20px; -fx-background-radius: 10;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #2980B9; -fx-text-fill: white; -fx-padding: 10px 15px; -fx-background-radius: 5;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-padding: 10px 15px; -fx-background-radius: 5;"));
        return button;
    }
// si un bouton composant a ete cliqué , on va creer directement une instance de ce composant

    private void GestionnairesEvenements(Button ConstanteButton,Button SortieButton ,Button EtButton, Button OuButton, Button NonButton, Button SimulateButton, Button ResetButton) {
        ConstanteButton.setOnAction(e -> {
            controller.ajouterConstant();
            redrawCanvas();
        });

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
        SortieButton.setOnAction(e->{
            controller.ajouterSortie();
            redrawCanvas();
        });
        SimulateButton.setOnAction(e -> {
            controller.simulerCircuit();
            simulateActive = !simulateActive;
            redrawCanvas();

        });

        ResetButton.setOnAction(e -> {
            controller.resetCircuit();
            redrawCanvas();
        });
      // la gestion  de  la souris
        canvas.setOnMousePressed(e -> gererPressionSouris(e.getX(), e.getY()));
        canvas.setOnMouseDragged(e -> gererGlisserSouris(e.getX(), e.getY()));
        canvas.setOnMouseReleased(e ->gererRelachementSouris(e.getX(),e.getY()));
    }
    // methode pour personaliser le canvas
public  void dessinerCanvas()
{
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
// pour redessiner le canvas
    public void redrawCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        dessinerCanvas();

        // Dessiner les composants
        for (Composant c : controller.getComposants()) {
            if (c instanceof Constante) {
                // Récupérer la valeur de la constante
                QuBool valeur = c.evaluer();
                // Définir la couleur du carré en fonction de la valeur
                Color couleurValeur = (valeur == QuBool.TRUE) ? Color.LIGHTGREEN : Color.DARKGREEN;

                // Dessiner le carré rempli avec la couleur correspondante
                gc.setFill(couleurValeur);
                gc.fillRect(c.getX(), c.getY(), 20, 20);  // Remplir le carré

                // Dessiner le contour du carré en noir
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRect(c.getX(), c.getY(), 20, 20);

                // Dessiner l'ovale de l'état
                gc.setFill(couleurValeur);
                gc.fillOval(c.getX() + 15, c.getY() + 6, 10, 10);

                // Dessiner le texte au centre du carré
                gc.setFill(Color.WHITE);  // Couleur du texte en blanc
                gc.setFont(new Font("Arial", 15));
                gc.fillText((valeur == QuBool.TRUE) ? "1" : "0", c.getX() + 7, c.getY() + 16);
            }
            else if(c instanceof Sortie)
            {
                QuBool val = c.evaluer();
                Color C ;
                if (val == QuBool.TRUE)
                      C=Color.LIGHTGREEN;
                else  if (val == QuBool.FALSE)
                    C=Color.DARKGREEN;
                else  if (val == QuBool.NOTHING)
                    C = Color.BLUE;
                else
                    C=Color.RED ;

                gc.setStroke(Color.BLACK); // Couleur du contour
                gc.setLineWidth(3);
                gc.strokeOval(c.getX(), c.getY(),25, 25 );

                gc.setFill(C); // Couleur de remplissage
                gc.fillOval(c.getX()+5, c.getY()+5, 15, 15);
                gc.fillOval(c.getX()-5,c.getY()+7,10,10);

                String texte = "";
                if (C == Color.BLUE) {
                    texte = "X";
                } else if (C == Color.RED) {
                    texte = "E";
                } else if (C == Color.LIGHTGREEN) {
                    texte = "1";
                } else {
                    texte = "0";
                }

                // Dessiner le texte au centre du cercle
                gc.setFill(Color.WHITE); // Texte en blanc pour un bon contraste
                gc.setFont(new Font("Arial", 15)); // Taille du texte
                gc.fillText(texte, c.getX() + 10, c.getY() + 20); // Centrage approximatif
            }
            else if (c instanceof PorteOU)
            {

                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRoundRect(c.getX(),c.getY(),100,70,10,40);

                QuBool val = c.evaluer();
                Color C ;
                if (val == QuBool.TRUE)
                    C=Color.LIGHTGREEN;
                else  if (val == QuBool.FALSE)
                    C=Color.DARKGREEN;
                else  if (val == QuBool.NOTHING)
                    C = Color.BLUE;
                else
                    C=Color.RED ;
                gc.setFill(C);
                gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);

                val=((PorteOU) c).getEntree1().getSignal();
                if (val == QuBool.TRUE)
                    C=Color.LIGHTGREEN;
                else  if (val == QuBool.FALSE)
                    C=Color.DARKGREEN;
                else  if (val == QuBool.NOTHING)
                    C = Color.BLUE;
                else
                    C=Color.RED ;
                gc.setFill(C);
                gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10);

                val=((PorteOU) c).getEntree2().getSignal();
                if (val == QuBool.TRUE)
                    C=Color.LIGHTGREEN;
                else  if (val == QuBool.FALSE)
                    C=Color.DARKGREEN;
                else  if (val == QuBool.NOTHING)
                    C = Color.BLUE;
                else
                    C=Color.RED ;
                gc.setFill(C);
                gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
            }

            else if (c instanceof PorteET et)
            {

                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRoundRect(c.getX(),c.getY(),100,70,40,40);

                QuBool val = c.evaluer();
                Color C ;
                if (val == QuBool.TRUE)
                    C=Color.LIGHTGREEN;
                else  if (val == QuBool.FALSE)
                    C=Color.DARKGREEN;
                else  if (val == QuBool.NOTHING)
                    C = Color.BLUE;
                else
                    C=Color.RED ;
                gc.setFill(C);
                gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);

                val=((PorteET) c).getEntree1().getSignal();
                if (val == QuBool.TRUE)
                    C=Color.LIGHTGREEN;
                else  if (val == QuBool.FALSE)
                    C=Color.DARKGREEN;
                else  if (val == QuBool.NOTHING)
                    C = Color.BLUE;
                else
                    C=Color.RED ;
                gc.setFill(C);
                gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10);

                val=((PorteET) c).getEntree2().getSignal();
                if (val == QuBool.TRUE)
                    C=Color.LIGHTGREEN;
                else  if (val == QuBool.FALSE)
                    C=Color.DARKGREEN;
                else  if (val == QuBool.NOTHING)
                    C = Color.BLUE;
                else
                    C=Color.RED ;
                gc.setFill(C);
                gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
            }

            else  if (c instanceof PorteNON){

                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRoundRect(c.getX(),c.getY(),100,70,50,50);

                QuBool val = c.evaluer();
                Color C ;
                if (val == QuBool.TRUE)
                    C=Color.LIGHTGREEN;
                else  if (val == QuBool.FALSE)
                    C=Color.DARKGREEN;
                else  if (val == QuBool.NOTHING)
                    C = Color.BLUE;
                else
                    C=Color.RED ;
                gc.setFill(C);
                gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);

                val=((PorteNON) c).getEntree().getSignal();
                if (val == QuBool.TRUE)
                    C=Color.LIGHTGREEN;
                else  if (val == QuBool.FALSE)
                    C=Color.DARKGREEN;
                else  if (val == QuBool.NOTHING)
                    C = Color.BLUE;
                else
                    C=Color.RED ;
                gc.setFill(C);
                gc.fillOval(c.getX() - 5, c.getY() + 30, 10, 10);

            }

        }

      //Dessiner les fils
        for (Fil  fil : controller.getfils())
        {
            Color couleur =determinerCouleur(fil);
            gc.setStroke(couleur);
            gc.setLineWidth(3);

            //trouver les points de connexion actuels
            Point2D sourcePoint =trouverPointSortie(fil.getSource());
            Point2D destPoint = trouverPointEntree(fil.getDestination());
            if (sourcePoint != null && destPoint != null) {
                gc.strokeLine(sourcePoint.getX(), sourcePoint.getY(),
                        destPoint.getX(), destPoint.getY());
            }
        }

    }
 // pour determiner la couleur du fil
 private Color determinerCouleur(Fil fil) {

       if (simulateActive) {
         controller.simulerCircuit();
            for (Fil f : controller.getfils()) {
                  if(f.equals(fil)) {
                      return switch (fil.getSignal()) {
                          case FALSE -> Color.DARKGREEN;
                          case TRUE -> Color.LIGHTGREEN;
                          case ERROR -> Color.RED;
                          default -> Color.BLUE;
                      };
                  }
            }

    }
     return Color.BLUE;
 }
  // gestion des clics souris pour dessiner des lignes et deplacer les composants
    private void gererPressionSouris(double x, double y) {
        for (Composant c : controller.getComposants()) {
            // Vérifie si la souris est sur un point de connexion (avant de sélectionner le composant)
            if (estSurLePoint(x, y, c.getX() + 95, c.getY() + 30,5) || // Point de sortie
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 30,5) ||  // Entrée unique pour NOT
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 45,5) ||  // Entrée 1 pour AND/OR
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 15,5) ||   // Entrée 2 pour AND/OR
                    estSurLePoint(x,y,c.getX()+15 ,c.getY()+6,5) ||          //sortie de la constante
                    estSurLePoint(x,y,c.getX()-5,c.getY()+7,5)
            )

            {

                composantSelect = c;
                surPoint = true;  // un point de connexion a ete cliqué
                // la position de la souris , le point ou la ligne va commencer
                posX = x;
                posY = y;
                return; // On sort dès qu'on trouve un point
            }

            // Vérifie si la souris est sur un composant  pour pouvoir le deplacer
            if(c instanceof Constante)
            {
                if (x >= c.getX() && x <= c.getX() + 20 && y >= c.getY() && y <= c.getY() + 20) {
                    composantSelect = c;
                    offsetX = x - c.getX();
                    offsetY = y - c.getY();
                    surPoint = false;
                    return; // On sort dès qu'on trouve un composant
                }
            }
                else
            {
                if(x >= c.getX() && x <= c.getX() + 100 && y >= c.getY() && y <= c.getY() + 70) {
                    composantSelect = c;
                    offsetX = x - c.getX();
                    offsetY = y - c.getY();
                    surPoint = false;
                    return; // On sort dès qu'on trouve un composant
                }
            }



        }
    }
 //
    private void gererGlisserSouris(double x, double y) {

        //deplacer le composant avec la souris
        if (!surPoint && composantSelect != null)
        {
            composantSelect.setX(x - offsetX);
            composantSelect.setY(y - offsetY);
            redrawCanvas();
        }
        //dessiner une ligne
            if (surPoint) {
                redrawCanvas();
                gc.setStroke(Color.BLUE);
                gc.setLineWidth(3);
                gc.strokeLine(posX, posY,x,y);

            }

        }
        // gerer le rechalement de la souris
        private void gererRelachementSouris(double x, double y) {
            if (surPoint) {
                Composant cible = trouverComposantCible(x, y);  // Trouver le composant cible
                Fil fil=new Fil();
                    if (cible != null) {
                        if (cible instanceof PorteET et) {
                            if ( et.getEntree1().getSource().isEmpty() && et.getEntree2().getDestination().isEmpty()){
                                fil = ((PorteET) cible).getEntree1();
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);

                            }
                            else if ( et.getEntree2().getSource().isEmpty() && et.getEntree2().getDestination().isEmpty())
                            {   fil = ((PorteET) cible).getEntree2();
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);
                              ;
                            }
                        } else if (cible instanceof PorteOU ou) {
                            if ( ou.getEntree1().getSource().isEmpty() && ou.getEntree2().getDestination().isEmpty()) {
                                fil = ((PorteOU) cible).getEntree1();
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);

                            }
                            else if ( ou.getEntree2().getSource().isEmpty() && ou.getEntree2().getDestination().isEmpty())
                            {   fil = ((PorteOU) cible).getEntree2();
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);

                            }
                        } else if (cible instanceof PorteNON non) {
                            if (non.getEntree().getSource().isEmpty() && non.getEntree().getDestination().isEmpty()){
                                fil = ((PorteNON) cible).getEntree();
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);

                            }

                        }

                        else if (cible instanceof Sortie sortie)
                        {
                            if (sortie.getEntree().getSource().isEmpty() && sortie.getEntree().getDestination().isEmpty())
                            {
                                fil=((Sortie)cible).getEntree();
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);

                            }
                        }
                    }
                   else {
                        fil.ajouterSource(composantSelect);
                        controller.ajouterFil(fil);

                    }

            }
            // Nettoyage du fil temporaire
            posX = -1;
            posY = -1;


            // Désélectionner le composant sélectionné et le point de connexion cliqué
            composantSelect = null;
            surPoint = false;
            redrawCanvas(); // Toujours redessiner après le relâchement
        }

    // pour verifier si la souris est sur un point
    private  boolean estSurLePoint(double mouseX ,double mouseY,double pointX,double pointY,double rayon) {

        return Math.abs(mouseX - pointX) <= rayon && Math.abs(mouseY - pointY) <= rayon;

    }

    // pour trouver un composant cible
    private Composant trouverComposantCible(double mouseX, double mouseY) {
        double rayon = 10; // Tolérance pour cliquer sur un point de connexion

        for (Composant c : controller.getComposants()) {
            // Vérifier chaque point de connexion possible
            if (c instanceof Constante) {
                if (estSurLePoint(mouseX, mouseY, c.getX() + 15, c.getY() + 6, rayon)) {
                    return c;
                }
            } else {
                if (estSurLePoint(mouseX, mouseY, c.getX() + 95, c.getY() + 30, rayon) || // Sortie
                        estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 30, rayon) ||  // Entrée unique (NOT)
                        estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 45, rayon) ||  // Entrée 1 (AND/OR)
                        estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 15, rayon)||
                        estSurLePoint(mouseX,mouseY,c.getX()-5,c.getY()+7,rayon)) {  // Entrée 2 (AND/OR)
                    return c;
                }
            }
        }
        return null;
    }
    private Point2D trouverPointSortie(List<Composant> sources) {
        if (!sources.isEmpty()) {
            Composant src = sources.get(0);
            if (src instanceof PorteET || src instanceof PorteOU) {
                return new Point2D(src.getX() + 100, src.getY() + 35);
            } else if (src instanceof PorteNON) {
                return new Point2D(src.getX() + 100, src.getY() + 35);
            } else if (src instanceof Constante) {
                return new Point2D(src.getX() + 20, src.getY() + 10);
            }
        }
        return null;
    }

    private Point2D trouverPointEntree(List<Composant> destinations) {
        if (!destinations.isEmpty()) {
            Composant dest = destinations.get(0);
            if (dest instanceof PorteET || dest instanceof PorteOU) {
                if(entree1)

                    return new Point2D(dest.getX() - 5, dest.getY() + 15);
                else {
                    entree1=true;
                    return new Point2D(dest.getX() - 5, dest.getY() + 40);
                }
            } else if (dest instanceof PorteNON) {
                return new Point2D(dest.getX() - 5, dest.getY() + 35);
            }
            else if (dest instanceof Sortie)
            {
                return new Point2D(dest.getX()-5,dest.getY()+10);
            }
        }
        return null;
    }
    public static void main(String[] args) {
        launch(args);
    }


}

