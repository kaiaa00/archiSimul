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
    private ControllerView  controller;
    private Canvas canvas;
    private GraphicsContext gc;
    private boolean simulateEnabled = false;
    private Composant selectedComponent = null;
    private double offsetX, offsetY;

    private boolean surPoint=false;

    @Override
    public void start(Stage primaryStage) {
        controller = new ControllerView(this, new Circuit());
        canvas = new Canvas(900, 600);
        gc = canvas.getGraphicsContext2D();

        // Boutons stylisés
        Button ConstanteButton = StyledButton("CONSTANTE");
        Button EtButton = StyledButton("AND");
        Button OuButton = StyledButton("OR");
        Button NonButton = StyledButton("NOT");
        Button SimulateButton = StyledButton("SIMULATE");
        Button ResetButton = StyledButton("RESET");
        Button helpButton = StyledButton("HELP");

        HBox buttonBox = new HBox(15,ConstanteButton, EtButton, OuButton, NonButton, SimulateButton, ResetButton, helpButton);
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

        GestionnairesEvenements(ConstanteButton,EtButton, OuButton, NonButton, SimulateButton, ResetButton);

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

    private void GestionnairesEvenements(Button ConstanteButton ,Button EtButton, Button OuButton, Button NonButton, Button SimulateButton, Button ResetButton) {
        ConstanteButton.setOnAction(e -> controller.ajouterConstant());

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
            if(c ==null) {
                return;
            }
            else if (c instanceof Constante) {
                // Récupérer la valeur de la constante
                boolean valeur = c.evaluer();

                // Choisir la couleur de fond en fonction de la valeur
                if (valeur) {
                    gc.setFill(Color.LIGHTGREEN); // Vert clair pour la valeur 1
                } else {
                    gc.setFill(Color.DARKGREEN);  // Vert foncé pour la valeur 0
                }

                // Dessiner un carré autour de la constante avec un côté de 10
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.fillRect(c.getX(), c.getY(), 20, 20);  // Remplir le carré avec la couleur de fond

                // Changer la couleur du texte en blanc
                gc.setFill(Color.WHITE);  // Couleur du texte en blanc
                gc.setFont(new Font("Arial", 15));  // Taille de police pour le texte

                // Afficher la valeur à l'intérieur du carré (centrée dans le carré)
                gc.fillText((valeur ? "1" : "0"), c.getX() + 4, c.getY() + 16);  // Centrer le texte dans le carré
            }

            else {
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
        //dessiner les fils avec couleurs
        for( Fil f :controller.getFils())
        {
            Color couleur =determinerCouleur(f);
            gc.setStroke(couleur);
            gc.setLineWidth(2);
            for (Composant source :f.getSource())
            {
               for (Composant destination :f.getDestination())
               {
                   gc.strokeLine(source.getX()+95 , source.getY()+30 , destination.getX()-5 , destination.getY() +30);
               }
            }
        }

    }
    private Color determinerCouleur(Fil fil)
    {
        if(!simulateEnabled)
        {
            return  Color.BLUE ;
        }
        return fil.getSignal() ?Color.LIGHTGREEN : Color.DARKGREEN ;

    }
    private double ligneTemporaireX = -1, ligneTemporaireY = -1; // Coordonnées de la ligne temporaire

    private void gererPressionSouris(double x, double y) {

        for (Composant c : controller.getComposants()) {
            if (x >= c.getX() && x <= c.getX() + 100 && y >= c.getY() && y <= c.getY() + 70) {
                selectedComponent = c;
                offsetX = x - c.getX();
                offsetY = y - c.getY();
                surPoint=false;
                return;
            }


        // je verifie si la souris est sur un point point de composant

           if (selectedComponent != null) {
               if (estSurLePoint(x, y, selectedComponent.getX() + 95, selectedComponent.getY() + 30) || // Point de sortie
                       estSurLePoint(x, y, selectedComponent.getX() - 5, selectedComponent.getY() + 30) ||  // Entrée unique pour NOT
                       estSurLePoint(x, y, selectedComponent.getX() - 5, selectedComponent.getY() + 45) ||  // Entrée 1 pour AND/OR
                       estSurLePoint(x, y, selectedComponent.getX() - 5, selectedComponent.getY() + 15)) {


                   surPoint = true;

               }
           }
        }

    }

    private void gererGlisserSouris(double x, double y) {
        if (selectedComponent != null) {

            if (surPoint) {
                ligneTemporaireX = x;
                ligneTemporaireY = y;
            }
            else {
                selectedComponent.setX(x - offsetX);
                selectedComponent.setY(y - offsetY);
            }
                redrawCanvas();


        }
    }

private  boolean estSurLePoint(double mouseX ,double mouseY,double pointX,double pointY)
{
    double rayon =5 ;
    return (mouseX >= pointX - rayon && mouseX <= pointX + rayon&&
            mouseY >= pointY - rayon && mouseY <= pointY + rayon);
}
    private void gererRelachementSouris() {
       if (selectedComponent != null)
       {
           Composant cible =trouverComposantCible(ligneTemporaireX,ligneTemporaireY);
           if (cible!=null  && cible != selectedComponent)
           {
               controller.ajouterFil(selectedComponent, cible);
           }
       }
       //reinitialise les etat
        selectedComponent = null;
        surPoint = false;
        ligneTemporaireX = -1;
        ligneTemporaireY = -1;
        redrawCanvas();
    }
    private Composant trouverComposantCible(double x ,double y)
    {
        for(Composant c : controller.getComposants()) {
            if (x >= c.getX() && x <= c.getX() + 100 && y >= c.getY() && y <= c.getY() + 70) {
                return c;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
