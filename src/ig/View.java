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
import java.util.HashMap;
import java.util.Map;

/*
  tout part des constante, par exemple si la constante a la valeur true ,le fil qui part de ce constant se vert claire et  la valeur d'entrer du composant sera la valeur de sortie de la constante
  dans la classe fil je dois avoir les des setters
 */
public class View extends Application {
    private ControllerView  controller;
    private Canvas canvas;
    private GraphicsContext gc;
    private boolean simulateActive = false; // pour savoir si le bouton de simulation a etait activé
    private Composant composantSelect = null;  // le composant qui a ete cliqué
    private double offsetX, offsetY; // pour le deplacement des composants sur canvas
    private boolean surPoint=false;  // le point de connexion qui a ete cliqué
     Map<LineData ,Color> fils =new HashMap<>(); // pour recuperer les coordonnees de la ligne qui est entrain d'etre tracée ainsi que sa couleur

    private double posX = -1, posY = -1; // Coordonnées de la ligne temporaire

    @Override
    public void start(Stage primaryStage) {
        controller = new ControllerView(this, new Circuit());
        canvas = new Canvas(900, 600);
        gc = canvas.getGraphicsContext2D();
        dessinerCanvas();

        //  les  Boutons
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
            simulateActive = !simulateActive;
            redrawCanvas();
        });

        ResetButton.setOnAction(e -> {
            controller.resetCircuit();
            fils.clear();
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

                gc.fillOval(c.getX() + 8, c.getY() + 3, 1, 1);
                gc.fillRect(c.getX(), c.getY(), 20, 20);  // Remplir le carré avec la couleur de fond

                // Changer la couleur du texte en blanc
                gc.setFill(Color.WHITE);  // Couleur du texte en blanc
                gc.setFont(new Font("Arial", 15));  // Taille de police pour le texte

                // Afficher la valeur à l'intérieur du carré (centrée dans le carré)
                gc.fillText((valeur ? "1" : "0"), c.getX() + 4, c.getY() + 16);  // Centrer le texte dans le carré
                 //le point de sorti vert ;
                gc.setFill(Color.GREEN);
                gc.fillOval(c.getX() + 15, c.getY() + 6, 10, 10);

            } else {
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
                    gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
                    gc.fillOval(c.getX() - 5, c.getY() + 15, 10, 10);
                }
            }

        }
 // afficher les lignes stocker dans le map
        for (LineData l : fils.keySet())
        {
            Color c =fils.get(l);
            gc.setStroke(c);
            gc.setLineWidth(3);
            gc.strokeLine(l.getStartX(),l.getStartY(),l.getEndX(),l.getEndY());
        }
       /* //dessiner les fils avec couleurs
        for (Fil f : controller.getFils()) {
            Color couleur = determinerCouleur(f);
            gc.setStroke(couleur);
            gc.setLineWidth(3);
            for (Composant source : f.getSource()) {
                for (Composant destination : f.getDestination()) {
                    gc.strokeLine(source.getX() + 95, source.getY() + 30, destination.getX() - 5, destination.getY() + 30);
                }
            }
        }
*/
    }
 // pour determiner la couleur du fil
    private Color determinerCouleur(Fil fil)
    {
        if(!simulateActive)
        {
            return  Color.BLUE ;  // si la simulation est desactivée
        }
        boolean signal = false;
        if(controller.simulerCircuit())   // si le circuit est stable , ca renvoie true
        {
            for(Composant source :fil.getSource())
            {
                if(source.evaluer())
                {
                    signal=true;
                    break;
                }
            }
            return signal ? Color.LIGHTGREEN :Color.DARKGREEN ;
        }

        return Color.RED ;   // circuit non stable
    }
  // gestion des clics souris  pour dessiner des lignes et deplacer les composants
    private void gererPressionSouris(double x, double y) {
        for (Composant c : controller.getComposants()) {
            // Vérifie si la souris est sur un point de connexion (avant de sélectionner le composant)
            if (estSurLePoint(x, y, c.getX() + 95, c.getY() + 30) || // Point de sortie
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 30) ||  // Entrée unique pour NOT
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 45) ||  // Entrée 1 pour AND/OR
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 15) ||   // Entrée 2 pour AND/OR
                    estSurLePoint(x,y,c.getX()+15 ,c.getY()+6)            //sortie de la constante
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
        if (surPoint ) {
            Composant cible = trouverComposantCible(x, y);  // pour finaliser la ligne
            if (cible==null || composantSelect == null)
                   return;
            Fil f = new Fil(composantSelect.evaluer());  // on creer un fil
            f.ajouterSource(composantSelect);
            f.ajouterDestination(cible);
            controller.ajouterFil(f);
            fils.put(new LineData(posX, posY,x,y) , determinerCouleur(f));  // on ajoute les coordonnée du fil avec sa couleur dans le map

            // Nettoyage du fil temporaire
            posX = -1;
            posY = -1;
        }

// on deselectionne le composant  selectionné et le point de connexion cliqué
        composantSelect = null;
        surPoint = false;
        redrawCanvas(); //  Toujours redessiner après le relâchement
    }
    // pour verifier si la souris est sur un point
    private  boolean estSurLePoint(double mouseX ,double mouseY,double pointX,double pointY)
    {
        double rayon =5;
        return (mouseX >= pointX - rayon && mouseX <= pointX + rayon&&
                mouseY >= pointY - rayon && mouseY <= pointY + rayon);
    }

// pour trouver un composant cible
    private Composant trouverComposantCible(double mouseX, double mouseY) {
        for (Composant c : controller.getComposants()) {
            if (c instanceof Constante) {
                if (estSurLePoint(mouseX, mouseY, c.getX() + 15, c.getY() + 6))
                    return c;
            }
            else {
                if (estSurLePoint(mouseX, mouseY, c.getX() + 95, c.getY() + 30) ||  // Point de sortie
                        estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 30) ||   // Entrée unique (NOT)
                        estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 45) ||   // Entrée 1 (AND/OR)
                        estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 15)) {   // Entrée 2 (AND/OR)
                    return c;
                }
            }
        }
        return null;
    }
// cette class permet de dessiner une ligne
    private  static class LineData{
        private  final double startX, startY, endX, endY;

        public LineData(double startX, double startY, double endX, double endY) {
            this.startX = startX;
            this.startY = startY;
            this.endX = endX;
            this.endY = endY;
        }

        // Getters
        public double getStartX() { return startX; }
        public double getStartY() { return startY; }
        public double getEndX() { return endX; }
        public double getEndY() { return endY; }

        }


    public static void main(String[] args) {
        launch(args);
    }
}

