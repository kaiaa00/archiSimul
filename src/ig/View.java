package ig;

import circuit.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.util.Arrays;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

//je dois trouver un moyen de faire : que le composant source prend aussi la valeur du composant dest,
// je dois trouver un moyen pour qu'un fil parte à chaque point de connexion
public class View extends Application {
    private ControllerView controller;
    private Canvas canvas;
    private GraphicsContext gc;
    private boolean simulateActive = false; // pour savoir si le bouton de simulation a été activé
    private Composant composantSelect = null;  // le composant qui a ete cliqué
    private double offsetX, offsetY; // pour le déplacement des composants sur canvas
    private boolean surPoint = false;  // le point de connexion qui a ete cliqué
    private final Map<Fil,Point2D>filsSansDes=new HashMap<>();
    private double posX = -1, posY = -1; // Coordonnées de la ligne temporaire

    @Override
    public void start(Stage primaryStage) {
        controller = new ControllerView(this, new Circuit());
        canvas = new Canvas(800, 800);
        gc = canvas.getGraphicsContext2D();
        dessinerCanvas();

        //  les Boutons
        Button ConstanteButton = StyledButton("CONSTANT");
        Button SortieButton = StyledButton("OUTPUT");
        Button EtButton = StyledButton("AND");
        Button OuButton = StyledButton("OR");
        Button NonButton = StyledButton("NOT");
        Button SimulateButton = StyledButton("SIMULATE");
        Button ResetButton = StyledButton("RESET");
        // barre de Menu
        MenuBar menuBar = new MenuBar();

        Menu fileMenu =StyleMenu("File");
        MenuItem newItem=new MenuItem("New");
        MenuItem openItem=new MenuItem("Open");
        MenuItem saveItem=new MenuItem("Save");
        MenuItem importItem = new MenuItem("Import");
        MenuItem exitItem = new MenuItem("Exit");
        fileMenu.getItems().addAll(newItem,openItem,saveItem,importItem,exitItem);

        Menu projetMenu =StyleMenu("Projet");
        MenuItem addCircuit=new MenuItem("Add Circuit");
        MenuItem rmCircuit=new MenuItem("Remove Circuit");
        projetMenu.getItems().addAll(addCircuit,rmCircuit);

        Menu helpMenu=StyleMenu("Help");
        MenuItem tutorialItem = new MenuItem("Tutorial");
        MenuItem userGuideItem = new MenuItem("User Guide");
        helpMenu.getItems().addAll(tutorialItem,userGuideItem);

        menuBar.setStyle("-fx-background-color: #2C3E50; -fx-border-color: #1A252F;-fx-padding: 8px ");
        menuBar.getMenus().addAll(fileMenu,projetMenu,helpMenu);



        menuBar.setStyle("-fx-background-color: transparent;");
        menuBar.setOnMouseEntered(e -> menuBar.setStyle("-fx-background-color: transparent;"));
        menuBar.setOnMouseExited(e -> menuBar.setStyle("-fx-background-color: transparent;"));


        HBox buttonBox = new HBox(20, ConstanteButton, SortieButton, EtButton, OuButton, NonButton, SimulateButton, ResetButton);
        buttonBox.setPadding(new Insets(20,100,15,0));
        buttonBox.setAlignment(Pos.TOP_RIGHT);
        buttonBox.setStyle("-fx-background-color: #2C3E50;");



        HBox topToolbar = new HBox(15);
        topToolbar.setAlignment(Pos.CENTER_LEFT);
        topToolbar.setPadding(new Insets(5, 10, 5, 10));
        topToolbar.setStyle("-fx-background-color: #2C3E50;"); // Fond sombre

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        topToolbar.getChildren().addAll(menuBar, spacer,buttonBox);

        // la bibliothèque

        // racine de l'arborescence

        TreeItem<String> rootV =new TreeItem<>("Library");
        rootV.setExpanded(true);

        //categories principales

        TreeItem<String>main=new TreeItem<>("Main");
        TreeItem<String>gates=new TreeItem<>("Gates");
            TreeItem<String>gate1= new TreeItem<>("AND Gate");
            TreeItem<String>gate2=new TreeItem<>("OR Gate");
            TreeItem<String>gate3=new TreeItem<>("NOT Gate");
            TreeItem<String>gate4=new TreeItem<>("XOR Gate");
            TreeItem<String>gate5=new TreeItem<>("NAND Gate");
       // gates.getChildren().addAll(gate1, gate2, gate3, gate4, gate5);


       gates.getChildren().addAll(Arrays.asList(gate1, gate2, gate3, gate4, gate5));
        TreeItem<String>wiring=new TreeItem<>("Wiring");
        TreeItem<String>arithmetic=new TreeItem<>("Arithmetic");
            TreeItem<String>somm=new TreeItem<>(" + Adder");
            TreeItem<String>soust=new TreeItem<>(" - Subtractor");
            TreeItem<String>multi=new TreeItem<>(" x Multiplier");
            TreeItem<String> div=new TreeItem<>(" ± Negator");
            TreeItem<String > neg=new TreeItem<>(" ÷ Divider");

              //  arithmetic.getChildren().addAll(somm,soust,multi,div,neg);
        arithmetic.getChildren().addAll(Arrays.asList(somm, soust, multi, div, neg));

        TreeItem<String>memory=new TreeItem<>("Memory");

               // rootV.getChildren().addAll(main,wiring,gates,arithmetic,memory);
        rootV.getChildren().addAll(Arrays.asList(main, wiring, gates, arithmetic, memory));
 TreeView<String> treeL=new TreeView<>(rootV);
 treeL.setShowRoot(true);
 treeL.setPrefWidth(230);
 treeL.setStyle("""
            -fx-background-color: #2C3E50;
            -fx-border-radius: 10px;
            -fx-border-color: #1A252F;
            -fx-font-family: Arial;
            -fx-font-size: 14px;
        """);

        treeL.setCellFactory(tv -> new TreeCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item);
                    setFont(Font.font("Arial", 14));
                    setStyle("-fx-text-fill: #2C3E50; -fx-padding: 5px;");

                    // Effet de survol
                    setOnMouseEntered(e -> setStyle("""
                        -fx-background-color: #2980B9;
                        -fx-background-radius: 5px;
                        -fx-text-fill: #2C3E50;
                        -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.7), 8, 0, 0, 2);
                    """));
                    setOnMouseExited(e -> setStyle("-fx-text-fill:#2C3E50; -fx-padding: 5px;"));
                }
            }
        });

VBox libraryBox=new VBox();
libraryBox.getChildren().addAll(treeL);
        libraryBox.setPadding(new javafx.geometry.Insets(20));
        libraryBox.setSpacing(10);
        libraryBox.setStyle("""
            -fx-background-color: #34495E;
            -fx-border-radius: 10px;
            -fx-padding: 15px;
            -fx-border-color: #2C3E50;
        """);






        // 5️⃣ Organisation principale
        BorderPane root = new BorderPane();
        root.setTop(topToolbar);
        root.setRight(canvas);
        root.setLeft(libraryBox);
        root.setStyle("-fx-background-color: #34495E;");
        BorderPane.setMargin(canvas, new Insets(0, 50, 0, 0));

        Scene scene = new Scene(root, 1000, 650);
        primaryStage.setTitle("Logisim 2.0");
        primaryStage.setScene(scene);
        primaryStage.show();
        // ajout des raccourcis
        KeyCombination fermerApp = new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN);
        KeyCombination pleinEcran = new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN);
        KeyCombination afficherMessage = new KeyCodeCombination(KeyCode.M, KeyCombination.CONTROL_DOWN);
        KeyCombination supprimerElement = new KeyCodeCombination(KeyCode.D, KeyCombination.CONTROL_DOWN);

        // Ajouter un écouteur d'événements clavier
        //Gestionnaire d'évènement
        scene.setOnKeyPressed(event -> {
            if (fermerApp.match(event))
                primaryStage.close();
            else if (pleinEcran.match(event))
                primaryStage.setFullScreen(!primaryStage.isFullScreen());
            else if (afficherMessage.match(event)) {
                System.out.println("CTRL + M : Affichage d'un message");
            } else if (supprimerElement.match(event)) {
                System.out.println("CTRL + D : Suppression de l'élément");
                // Ici, tu peux ajouter la logique pour supprimer un élément,
                //tu peux appeler une méthode pour supprimer l'élément actuellement sélectionné.
            }
        });

        GestionnairesEvenements(ConstanteButton, SortieButton, EtButton, OuButton, NonButton, SimulateButton, ResetButton);
        redessinerCanvas();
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
    private Menu StyleMenu(String text)
    {
        Menu menu =new Menu(text);
        menu.setStyle("-fx-text-fill: white;-fx-font-family: Arial ;-fx-font-size: 14px;-fx-background-color: #3498DB;-fx-padding: 7px 13px; -fx-background-radius: 6; " );
        return menu;
    }
// si un bouton composant a été cliqué, on va créer directement une instance de ce composant

    private void GestionnairesEvenements(Button ConstanteButton, Button SortieButton, Button EtButton, Button OuButton, Button NonButton, Button SimulateButton, Button ResetButton) {
        ConstanteButton.setOnAction(e -> {
            controller.ajouterConstant();
            redessinerCanvas();
        });

        EtButton.setOnAction(e -> {
            controller.ajouterComposant("ET");
            redessinerCanvas();
        });

        OuButton.setOnAction(e -> {
            controller.ajouterComposant("OU");
            redessinerCanvas();
        });

        NonButton.setOnAction(e -> {
            controller.ajouterComposant("NON");
            redessinerCanvas();
        });
        SortieButton.setOnAction(e -> {
            controller.ajouterSortie();
            redessinerCanvas();
        });
        SimulateButton.setOnAction(e -> {
            controller.simulerCircuit();
            simulateActive = !simulateActive;
            redessinerCanvas();

        });

        ResetButton.setOnAction(e -> {
            controller.resetCircuit();
            redessinerCanvas();
        });
        // la gestion de la souris
        canvas.setOnMousePressed(e -> pressionSouris(e.getX(), e.getY()));
        canvas.setOnMouseDragged(e -> glisserSouris(e.getX(), e.getY()));
        canvas.setOnMouseReleased(e -> relachementSouris(e.getX(), e.getY()));
    }

    // methode pour personnaliser le canvas
    public void dessinerCanvas() {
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
    public void redessinerCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        dessinerCanvas();
        Color  filColour;
        Color colorComp;

        // Dessiner les composants
        for (Composant c : controller.getComposants()) {
            colorComp = controller.getCouleurComp(c);

            if (c instanceof Constante) {

                // Dessiner le carré rempli avec la couleur correspondante
                gc.setFill(colorComp);
                gc.fillRect(c.getX(), c.getY(), 20, 20);  // Remplir le carré

                // Dessiner le contour du carré en noir
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRect(c.getX(), c.getY(), 20, 20);

                // Dessiner l'ovale de l'état
                gc.setFill(colorComp);
                gc.fillOval(c.getX() + 15, c.getY() + 6, 10, 10);

                // Dessiner le texte au centre du carré
                gc.setFill(Color.WHITE);  // Couleur du texte en blanc
                gc.setFont(new Font("Arial", 15));
                gc.fillText((colorComp == Color.LIGHTGREEN) ? "1" : "0", c.getX() + 7, c.getY() + 16);
            } else if (c instanceof Sortie) {

                gc.setStroke(Color.BLACK); // Couleur du contour
                gc.setLineWidth(3);
                gc.strokeOval(c.getX(), c.getY(), 25, 25);

                gc.setFill(colorComp); // Couleur de remplissage
                gc.fillOval(c.getX() + 5, c.getY() + 5, 15, 15);
                gc.fillOval(c.getX() - 5, c.getY() + 7, 10, 10);

                String texte ;
                if (colorComp == Color.BLUE) {
                    texte = "X";
                } else if (colorComp == Color.RED) {
                    texte = "E";
                } else if (colorComp == Color.LIGHTGREEN) {
                    texte = "1";
                } else {
                    texte = "0";
                }

                // Dessiner le texte au centre du cercle
                gc.setFill(Color.WHITE); // Texte en blanc pour un bon contraste
                gc.setFont(new Font("Arial", 15)); // Taille du texte
                gc.fillText(texte, c.getX() + 10, c.getY() + 20); // Centrage approximatif
            } else {
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRoundRect(c.getX(), c.getY(), 100, 70, 40, 40);
                switch (c) {
                    case PorteOU ou -> {

                        gc.setStroke(Color.BLACK);
                        gc.setLineWidth(3);
                        gc.strokeRoundRect(c.getX(), c.getY(), 100, 70, 40, 350);


                        gc.setFill(colorComp);
                        gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);

                        filColour = controller.getCouleur(ou.getEntree1());

                        gc.setFill(filColour);
                        gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10);

                        filColour = controller.getCouleur(ou.getEntree2());

                        gc.setFill(filColour);
                        gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
                    }
                    case PorteET et -> {

                        gc.setStroke(Color.BLACK);
                        gc.setLineWidth(3);
                        gc.strokeRoundRect(c.getX(), c.getY(), 100, 70, 60, 60);


                        gc.setFill(colorComp);
                        gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);

                        Color val = controller.getCouleur(et.getEntree1());

                        gc.setFill(val);
                        gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10);

                        val = controller.getCouleur(et.getEntree2());

                        gc.setFill(val);
                        gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
                    }
                    case PorteNON non -> {

                        gc.setStroke(Color.BLACK);
                        gc.setLineWidth(3);
                        gc.strokeRoundRect(c.getX(), c.getY(), 100, 70, 50, 50);


                        gc.setFill(colorComp);
                        gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);

                        Color val = controller.getCouleur(non.getEntree());

                        gc.setFill(val);
                        gc.fillOval(c.getX() - 5, c.getY() + 30, 10, 10);

                    }
                    default -> {
                    }
                }

            }
        }
        //Dessiner les fils
        for (Fil fil : controller.getFils()) {
            Color couleur = determinerCouleur(fil);
            gc.setStroke(couleur);
            gc.setLineWidth(3);

            //trouver les points de connexion actuels
            Point2D sourcePoint = trouverPointSortie(fil.getSource());
            Point2D destPoint;
            if (!fil.getDestination().isEmpty())
            {
                Composant dest =fil.getDestination().getFirst();
                destPoint=trouverPointEntree(dest,fil);
            }
            else
                destPoint=filsSansDes.get(fil);


            if (sourcePoint != null &&  destPoint != null)
                gc.strokeLine(sourcePoint.getX(), sourcePoint.getY(),
                        destPoint.getX(), destPoint.getY());

        }

    }

    // pour determiner la couleur du fil
    private Color determinerCouleur(Fil fil) {

        if (simulateActive) {
            controller.simulerCircuit();
            for (Fil f : controller.getFils())
                if (f.equals(fil))
                    return controller.getCouleur(f);

        }
        return Color.BLUE;
    }

    // gestion des clics souris pour dessiner des lignes et déplacer les composants
    private void pressionSouris(double x, double y) {
        for (Composant c : controller.getComposants()) {
            // Vérifie si la souris est sur un point de connexion (avant de sélectionner le composant)
            if (estSurLePoint(x, y, c.getX() + 95, c.getY() + 30, 5) || // Point de sortie
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 30, 5) ||  // Entrée unique pour NOT
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 50, 5) ||  // Entrée 1 pour AND/OR
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 15, 5) ||   // Entrée 2 pour AND/OR
                    estSurLePoint(x, y, c.getX() + 15, c.getY() + 6, 5) ||          //sortie de la constante
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 7, 5)
            ) {

                composantSelect = c;
                surPoint = true;  // un point de connexion a ete cliqué
                // la position de la souris , le point ou la ligne va commencer
                posX = x;
                posY = y;
                return; // On sort dès qu'on trouve un point
            }

            // Vérifie si la souris est sur un composant pour pouvoir le déplacer
            if (c instanceof Constante) {
                if (x >= c.getX() && x <= c.getX() + 20 && y >= c.getY() && y <= c.getY() + 20) {
                    composantSelect = c;
                    offsetX = x - c.getX();
                    offsetY = y - c.getY();
                    surPoint = false;
                    return; // On sort dès qu'on trouve un composant
                }
            }
            else if (c instanceof Sortie)
            {
                if (x >= c.getX() && x <= c.getX() + 25 && y >= c.getY() && y <= c.getY() + 25) {
                    composantSelect = c;
                    offsetX = x - c.getX();
                    offsetY = y - c.getY();
                    surPoint = false;
                    return; // On sort dès qu'on trouve un composant
                }
            }
            else {
                if (x >= c.getX() && x <= c.getX() + 100 && y >= c.getY() && y <= c.getY() + 70) {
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
    private void glisserSouris(double x, double y) {

        //déplacer le composant avec la souris
        if (!surPoint && composantSelect != null) {
            composantSelect.setX(x - offsetX);
            composantSelect.setY(y - offsetY);
            redessinerCanvas();
        }
        //dessiner une ligne
        if (surPoint) {
            redessinerCanvas();
            gc.setStroke(Color.BLUE);
            gc.setLineWidth(3);
            gc.strokeLine(posX, posY, x, y);

        }

    }

    // gérer le relâchement de la souris
    private void relachementSouris(double x, double y) {
        if (surPoint) {
            Composant cible = trouverComposantCible(x, y);  // Trouver le composant cible
            Fil fil = new Fil();
            if (cible != null) {
                switch (cible) {
                    case PorteET et -> {
                        if (et.getEntree1().getSource().isEmpty() && et.getEntree2().getDestination().isEmpty()) {
                            fil = ((PorteET) cible).getEntree1();
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            controller.ajouterFil(fil);

                        } else if (et.getEntree2().getSource().isEmpty() && et.getEntree2().getDestination().isEmpty()) {
                            fil = ((PorteET) cible).getEntree2();
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            controller.ajouterFil(fil);

                        }
                    }
                    case PorteOU ou -> {
                        if (ou.getEntree1().getSource().isEmpty() && ou.getEntree2().getDestination().isEmpty()) {
                            fil = ((PorteOU) cible).getEntree1();
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            controller.ajouterFil(fil);

                        } else if (ou.getEntree2().getSource().isEmpty() && ou.getEntree2().getDestination().isEmpty()) {
                            fil = ((PorteOU) cible).getEntree2();
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            controller.ajouterFil(fil);

                        }
                    }
                    case PorteNON non -> {
                        if (non.getEntree().getSource().isEmpty() && non.getEntree().getDestination().isEmpty()) {
                            fil = ((PorteNON) cible).getEntree();
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            controller.ajouterFil(fil);

                        }
                    }
                    case Sortie sortie -> {
                        if (sortie.getEntree().getSource().isEmpty() && sortie.getEntree().getDestination().isEmpty()) {
                            fil = ((Sortie) cible).getEntree();
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            controller.ajouterFil(fil);

                        }
                    }
                    case Constante c -> {
                        if (c.getSortie().getSource().isEmpty() && c.getSortie().getDestination().isEmpty()) {
                            fil = ((Constante) cible).getSortie();
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            controller.ajouterFil(fil);
                        }
                    }
                    default -> {
                    }
                }

            } else {
                fil.ajouterSource(composantSelect);
                controller.ajouterFil(fil);
                filsSansDes.put(fil,new Point2D(x,y));

            }

        }
        // Nettoyage du fil temporaire
        posX = -1;
        posY = -1;


        // Désélectionner le composant sélectionné et le point de connexion cliqué
        composantSelect = null;
        surPoint = false;
        redessinerCanvas(); // Toujours redessiner après le relâchement
    }

    // pour verifier si la souris est sur un point
    private boolean estSurLePoint(double mouseX, double mouseY, double pointX, double pointY, double rayon) {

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
                        estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 15, rayon) ||
                        estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 7, rayon)) {  // Entrée 2 (AND/OR)
                    return c;
                }
            }
        }
        return null;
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
            }
            else if (src instanceof Sortie)
            {
                return new Point2D(src.getX() - 5, src.getY() + 10);
            }
        }
        return null;
    }

    private Point2D trouverPointEntree(Composant dest ,Fil fil) {
        switch (dest) {
            case null -> {
                return null;
            }
            case PorteET et -> {
                if (fil == et.getEntree1())
                    return new Point2D(dest.getX() - 5, dest.getY() + 15);
                else if (fil == et.getEntree2()) {
                    return new Point2D(dest.getX() - 5, dest.getY() + 50);
                }
            }
            case PorteOU ou ->{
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
            case Constante sortie -> {
                return new Point2D(sortie.getX() + 20, sortie.getY() + 10);
            }
            default -> {
            }
        }

        return null ;

    }
    public static void main(String[] args) {
        launch(args);
    }

}
