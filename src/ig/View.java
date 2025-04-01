package ig;
import Rec.*;
import java.util.*;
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


/*  j'ai toujours le probleme des fils (PorteET/PorteNON)
 * et dois trouver un moyen de faire  : que  le composant source prend aussi la valeur du composant destgit    */

import java.util.*;

//je dois trouver un moyen de faire : que le composant source prend aussi la valeur du composant dest,
// je dois trouver un moyen pour qu'un fil parte à chaque point de connexion

public class View extends Application {
    private static ControllerView controller;
    private Canvas canvas;
    private GraphicsContext gc;
    private boolean simulateActive = false; // pour savoir si le bouton de simulation a été activé
    private Composant composantSelect = null;  // le composant qui a ete cliqué
    private double offsetX, offsetY; // pour le déplacement des composants sur canvas
    private boolean surPoint = false;  // le point de connexion qui a ete cliqué

    private boolean entree1 = false;
    private SuperComposantView superComposantView;
    private int closestEntreeIndex = -1; //
    private int closestSortieIndex = -1;
    private final Map<Fil, Point2D> filsSansDes = new HashMap<>();
    private final Map<Fil, Integer> filEntreeIndices = new HashMap<>(); // Associe chaque fil à son index de point d'entrée
    private final Map<Fil, Integer> filSortieIndices = new HashMap<>();

    private double posX = -1, posY = -1; // Coordonnées de la ligne temporaire

    @Override
    public void start(Stage primaryStage) {
        controller = new ControllerView(this, new Circuit());
        canvas = new Canvas(800, 800);
        gc = canvas.getGraphicsContext2D();
        dessinerCanvas();

        SuperComposant superComposant = new SuperComposant("SuperComposant1", 0, 0, controller.getCircuit());
        superComposantView = new SuperComposantView(canvas, gc, superComposant);
        //  le  Bouton supercomp
        Button superComposantButton = StyledButton("SUPER-COMP");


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
        exitItem.setOnAction(e->System.exit(0));
        fileMenu.getItems().addAll(newItem,openItem,saveItem,importItem,exitItem);


        Menu projetMenu =StyleMenu("Project");
        MenuItem addCircuit=new MenuItem("Add Circuit");
        MenuItem rmCircuit=new MenuItem("Remove Circuit");
        projetMenu.getItems().addAll(addCircuit,rmCircuit);

        Menu helpMenu=StyleMenu("Help");
        MenuItem tutorialItem = new MenuItem("Tutorial");
        MenuItem userGuideItem = new MenuItem("User Guide");
        helpMenu.getItems().addAll(tutorialItem,userGuideItem);

        menuBar.getMenus().addAll(fileMenu,projetMenu,helpMenu);





        HBox buttonBox = new HBox(20, ConstanteButton, SortieButton, EtButton, OuButton, NonButton, SimulateButton, ResetButton,superComposantButton);
        buttonBox.setPadding(new Insets(20,100,15,0));
        buttonBox.setAlignment(Pos.TOP_RIGHT);




        HBox topToolbar = new HBox(15);
        topToolbar.setAlignment(Pos.CENTER_LEFT);
        topToolbar.setPadding(new Insets(5, 10, 5, 10));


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
        gates.getChildren().addAll(Arrays.asList(gate1,gate2,gate3,gate4,gate5));

        TreeItem<String>wiring=new TreeItem<>("Wiring");
        TreeItem<String>arithmetic=new TreeItem<>("Arithmetic");
        TreeItem<String>somm=new TreeItem<>(" + Adder");
        TreeItem<String>soust=new TreeItem<>(" - Subtractor");
        TreeItem<String>multi=new TreeItem<>(" x Multiplier");
        TreeItem<String> div=new TreeItem<>(" ± Negator");
        TreeItem<String > neg=new TreeItem<>(" ÷ Divider");
        arithmetic.getChildren().addAll(Arrays.asList(somm,soust,multi,div,neg));

        TreeItem<String>memory=new TreeItem<>("Memory");
        rootV.getChildren().addAll(Arrays.asList(main,wiring,gates,arithmetic,memory));

        TreeView<String> treeL = getStringTreeView(rootV);
        VBox libraryBox=new VBox();
        libraryBox.getChildren().addAll(treeL);
        libraryBox.setPadding(new javafx.geometry.Insets(20));
        libraryBox.setSpacing(10);

        // Organisation principale
        BorderPane root = new BorderPane();
        root.setTop(topToolbar);
        root.setRight(canvas);
        root.setLeft(libraryBox);
        BorderPane.setMargin(canvas, new Insets(20, 50, 0, 0));

        Scene scene = new Scene(root, 1000, 650);
        primaryStage.setTitle("Logisim 2.0");
        primaryStage.setScene(scene);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("styles.css")).toExternalForm());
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

            }
        });



        GestionnairesEvenements(ConstanteButton, SortieButton, EtButton, OuButton, NonButton, SimulateButton, ResetButton,superComposantButton,openItem,saveItem);

        redessinerCanvas();
    }


    private static TreeView<String> getStringTreeView(TreeItem<String> rootV) {
        TreeView<String> treeL = new TreeView<>(rootV);
        treeL.setShowRoot(true);
        treeL.setPrefWidth(230);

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
                    setOnMouseEntered(e -> setStyle("-fx-background-color: #2980B9; -fx-background-radius: 5px; -fx-text-fill: #2C3E50; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.7), 8, 0, 0, 2);"));
                    setOnMouseExited(e -> setStyle("-fx-text-fill:#2C3E50; -fx-padding: 5px;"));
                    setOnMouseClicked(e -> {
                        switch (item) {
                            case "AND Gate" -> controller.ajouterComposant("ET");
                            case "OR Gate" -> controller.ajouterComposant("OU");
                            case "NOT Gate" -> controller.ajouterComposant("NON");
                        }
                    });
                }
            }
        });
        return treeL;
    }

    // Methode pour styliser les boutons
    private Button StyledButton(String text) {
        Button button = new Button(text);
        button.setFont(new Font("Arial", 14));
        button.setOnMouseEntered(e -> button.setStyle(" -fx-padding: 10px 15px; -fx-background-radius: 5;"));
        button.setOnMouseExited(e -> button.setStyle(" -fx-padding: 10px 15px; -fx-background-radius: 5;"));
        return button;
    }
    // Methode pour styler le menu
    private Menu StyleMenu(String text) {
        Menu menu= new Menu(text);
        menu.setStyle(" -fx-padding: 7px 13px; -fx-background-radius: 6;");
        return menu ;
    }




    private void GestionnairesEvenements(Button ConstanteButton, Button SortieButton, Button EtButton, Button OuButton, Button NonButton, Button SimulateButton, Button ResetButton,Button superComposantButton , MenuItem openItem ,MenuItem saveItem) {
        ConstanteButton.setOnAction(e -> {
            controller.ajouterConstant();
            redessinerCanvas();
        });

        //action pour le superComposant
        superComposantButton.setOnAction(e -> {
            // Sauvegarder le circuit actuel
            Circuit circuitActuel = new Circuit();
            circuitActuel.setComposants(new ArrayList<>(controller.getComposants()));
            circuitActuel.setFils(new ArrayList<>(controller.getFils()));

            // Créer le SuperComposant avec le circuit actuel
            SuperComposant superComposant = new SuperComposant("SuperComposant1", 200, 200, circuitActuel);
            superComposantView = new SuperComposantView(canvas, gc, superComposant);

            // Effacer le circuit actuel du canvas principal
            controller.resetCircuit(); // Réinitialise les composants et les fils

            // Ajouter uniquement le SuperComposant au circuit principal
            controller.getComposants().add(superComposant);

            // Afficher le circuit interne dans une nouvelle fenêtre via CircuitDetailView
            CircuitDetailView detailView = new CircuitDetailView(superComposant, controller);
            detailView.afficherDansNouvelleFenetre();

            // Redessiner le canvas principal avec uniquement le SuperComposant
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
            filEntreeIndices.clear(); // Nettoyer les indices
            filSortieIndices.clear(); // Nettoyer les indices
            redessinerCanvas();
        });



        openItem.setOnAction(e ->{
            controller.ouvrirCircuit();
            redessinerCanvas();
        } );
        saveItem.setOnAction(e ->{
            controller.sauvgarderCircuit();
            redessinerCanvas();
        } );

        // la gestion de la souris

        canvas.setOnMousePressed(e -> pressionSouris(e.getX(), e.getY()));
        canvas.setOnMouseDragged(e -> glisserSouris(e.getX(), e.getY()));
        canvas.setOnMouseReleased(e -> relachementSouris(e.getX(), e.getY()));
    }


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


    public void redessinerCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        dessinerCanvas();
        Color filColour;
        Color colorComp;

        // Dessiner les composants
        for (Composant c : controller.getComposants()) {
            colorComp = controller.getCouleurComp(c);

            if (c instanceof SuperComposant sc) {
                // Dessiner le SuperComposant comme une boîte avec entrées/sorties
                gc.setFill(Color.WHITE);
                gc.fillRect(c.getX(), c.getY(), 150, 70);
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(4);
                gc.strokeRect(c.getX(), c.getY(), 150, 70);

                // Dessiner le nom du SuperComposant
                gc.setFill(Color.BLACK);
                gc.setFont(new Font("Arial", 12));
                gc.fillText(sc.getNom(), c.getX() + 30, c.getY() + 35);

                // Dessiner les points d'entrée/sortie
                Circuit circuit = sc.getCircuit();
                List<Composant> entrees = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Constante).toList();
                List<Composant> sorties = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Sortie).toList();

                int nbEntrees = entrees.size();
                int nbSorties = sorties.size();
                double ySpacingEntree = nbEntrees > 1 ? 60.0 / (nbEntrees - 1) : 0;
                double ySpacingSortie = nbSorties > 1 ? 60.0 / (nbSorties - 1) : 0;

                // Entrées à gauche
                for (int i = 0; i < nbEntrees; i++) {
                    double yPos = c.getY() + 5 + i * ySpacingEntree;
                    gc.setFill(controller.getCouleurComp(entrees.get(i)));
                    gc.fillOval(c.getX() - 5, yPos, 10, 10);
                }

                // Sorties à droite
                for (int i = 0; i < nbSorties; i++) {
                    double yPos = c.getY() + 5 + i * ySpacingSortie;
                    gc.setFill(controller.getCouleurComp(sorties.get(i)));
                    gc.fillOval(c.getX() + 145, yPos, 10, 10);
                }
            } else if (c instanceof Constante) {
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
                        gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10); // Corrected y position

                        filColour = controller.getCouleur(ou.getEntree2());
                        gc.setFill(filColour);
                        gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);

                        // Label
                        gc.setFill(Color.BLACK);
                        gc.setFont(new Font("Arial", 18));
                        gc.fillText("OR", c.getX() + 40, c.getY() + 40);
                    }
                    case PorteET et -> {
                        gc.setStroke(Color.BLACK);
                        gc.setLineWidth(3);
                        gc.strokeRoundRect(c.getX(), c.getY(), 100, 70, 60, 60);

                        gc.setFill(colorComp);
                        gc.fillOval(c.getX() + 95, c.getY() + 30, 10, 10);

                        filColour = controller.getCouleur(et.getEntree1());
                        gc.setFill(filColour);
                        gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10); // Corrected y position

                        filColour = controller.getCouleur(et.getEntree2());
                        gc.setFill(filColour);
                        gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);

                        // Label
                        gc.setFill(Color.BLACK);
                        gc.setFont(new Font("Arial", 18));
                        gc.fillText("AND", c.getX() + 35, c.getY() + 40);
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

                        // Label
                        gc.setFill(Color.BLACK);
                        gc.setFont(new Font("Arial", 18));
                        gc.fillText("NOT", c.getX() + 35, c.getY() + 40);
                    }
                    default -> {
                    }
                }
            }
        }

        // Dessiner les fils
        for (Fil fil : controller.getFils()) {
            Color couleur = determinerCouleur(fil);
            gc.setStroke(couleur);
            gc.setLineWidth(3);

            Point2D sourcePoint = trouverPointSortie(fil.getSource(), fil); // Passer le fil
            Point2D destPoint;
            if (!fil.getDestination().isEmpty()) {
                Composant dest = fil.getDestination().getFirst();
                destPoint = trouverPointEntree(dest, fil);
            } else {
                destPoint = filsSansDes.get(fil);
            }

            if (sourcePoint != null && destPoint != null)
                gc.strokeLine(sourcePoint.getX(), sourcePoint.getY(),
                        destPoint.getX(), destPoint.getY());
        }
    }

    private void dessinerPoint(Color filColour, Composant c, Fil entree2) {
        gc.setFill(filColour);
        gc.fillOval(c.getX() - 5, c.getY() + 10, 10, 10);

        filColour = controller.getCouleur(entree2);

        gc.setFill(filColour);
        gc.fillOval(c.getX() - 5, c.getY() + 45, 10, 10);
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

    private boolean isSortiePoint = false;
    private void pressionSouris(double x, double y) {
        closestEntreeIndex = -1; // Reset the closest input index
        closestSortieIndex = -1; // Reset the closest output index

        for (Composant c : controller.getComposants()) {
            if (c instanceof SuperComposant sc) {
                Circuit circuit = sc.getCircuit();
                List<Composant> entrees = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Constante).toList();
                List<Composant> sorties = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Sortie).toList();

                int nbEntrees = entrees.size();
                int nbSorties = sorties.size();
                double ySpacingEntree = nbEntrees > 1 ? 60.0 / (nbEntrees - 1) : 0;
                double ySpacingSortie = nbSorties > 1 ? 60.0 / (nbSorties - 1) : 0;

                // Vérifier les points d'entrée
                double minDistanceEntree = Double.MAX_VALUE;
                for (int i = 0; i < nbEntrees; i++) {
                    double yPos = c.getY() + 5 + i * ySpacingEntree;
                    double distance = Math.sqrt(Math.pow(x - (c.getX() - 5), 2) + Math.pow(y - yPos, 2));
                    if (distance < minDistanceEntree && distance <= 10) {
                        minDistanceEntree = distance;
                        closestEntreeIndex = i;
                    }
                }

                // Vérifier les points de sortie
                double minDistanceSortie = Double.MAX_VALUE;
                for (int i = 0; i < nbSorties; i++) {
                    double yPos = c.getY() + 5 + i * ySpacingSortie;
                    double distance = Math.sqrt(Math.pow(x - (c.getX() + 150), 2) + Math.pow(y - yPos, 2));
                    if (distance < minDistanceSortie && distance <= 10) {
                        minDistanceSortie = distance;
                        closestSortieIndex = i;
                        isSortiePoint = true;
                    }
                }

                // Gestion de la sélection
                if (closestEntreeIndex != -1 || closestSortieIndex != -1) {
                    composantSelect = c;
                    surPoint = true;
                    if (closestEntreeIndex != -1) {
                        posX = c.getX() - 5;
                        posY = c.getY() + 5 + closestEntreeIndex * ySpacingEntree;
                    } else {
                        posX = c.getX() + 150;
                        posY = c.getY() + 5 + closestSortieIndex * ySpacingSortie;
                    }
                    return;
                }

                // Vérifier le déplacement du SuperComposant
                if (x >= c.getX() && x <= c.getX() + 150 && y >= c.getY() && y <= c.getY() + 70) {
                    composantSelect = c;
                    offsetX = x - c.getX();
                    offsetY = y - c.getY();
                    surPoint = false;
                    return;
                }
            } else if (estSurLePoint(x, y, c.getX() + 95, c.getY() + 30, 5) || // Point de sortie
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 30, 5) ||  // Entrée unique pour NOT
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 45, 5) ||  // Entrée 1 pour AND/OR
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 10, 5) ||   // Entrée 2 pour AND/OR
                    estSurLePoint(x, y, c.getX() + 15, c.getY() + 6, 5) ||   // Sortie de la constante
                    estSurLePoint(x, y, c.getX() - 5, c.getY() + 7, 5)) {
                composantSelect = c;
                surPoint = true;

                // Set posX and posY to the exact connection point
                if (estSurLePoint(x, y, c.getX() + 95, c.getY() + 30, 5)) {
                    posX = c.getX() + 95;
                    posY = c.getY() + 30;
                } else if (estSurLePoint(x, y, c.getX() - 5, c.getY() + 30, 5)) {
                    posX = c.getX() - 5;
                    posY = c.getY() + 30;
                } else if (estSurLePoint(x, y, c.getX() - 5, c.getY() + 45, 5)) {
                    posX = c.getX() - 5;
                    posY = c.getY() + 45;
                } else if (estSurLePoint(x, y, c.getX() - 5, c.getY() + 10, 5)) {
                    posX = c.getX() - 5;
                    posY = c.getY() + 10;
                } else if (estSurLePoint(x, y, c.getX() + 15, c.getY() + 6, 5)) {
                    posX = c.getX() + 15;
                    posY = c.getY() + 6;
                } else if (estSurLePoint(x, y, c.getX() - 5, c.getY() + 7, 5)) {
                    posX = c.getX() - 5;
                    posY = c.getY() + 7;
                }
                return;
            }

            if (c instanceof Constante) {
                if (x >= c.getX() && x <= c.getX() + 20 && y >= c.getY() && y <= c.getY() + 20) {
                    composantSelect = c;
                    offsetX = x - c.getX();
                    offsetY = y - c.getY();
                    surPoint = false;
                    return;
                }
            } else if (c instanceof Sortie) {
                if (x >= c.getX() && x <= c.getX() + 25 && y >= c.getY() && y <= c.getY() + 25) {
                    composantSelect = c;
                    offsetX = x - c.getX();
                    offsetY = y - c.getY();
                    surPoint = false;
                    return;
                }
            } else {
                if (x >= c.getX() && x <= c.getX() + 100 && y >= c.getY() && y <= c.getY() + 70) {
                    composantSelect = c;
                    offsetX = x - c.getX();
                    offsetY = y - c.getY();
                    surPoint = false;
                    return;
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
        if (surPoint && composantSelect != null) {
            Composant cible = trouverComposantCible(x, y);
            Fil fil = new Fil();

            if (cible != null) {
                if (cible instanceof SuperComposant sc) {
                    // Gestion spécifique des SuperComposants
                    Circuit circuit = sc.getCircuit();
                    List<Composant> entrees = circuit.getComposants().stream()
                            .filter(c -> c instanceof Constante)
                            .sorted(Comparator.comparingDouble(Composant::getY))
                            .toList();
                    List<Composant> sorties = circuit.getComposants().stream()
                            .filter(c -> c instanceof Sortie)
                            .sorted(Comparator.comparingDouble(Composant::getY))
                            .toList();

                    // Calcul de l'index
                    double yRelatif = y - cible.getY();
                    int index;

                    if (isSortiePoint) {
                        // Connexion à une sortie
                        index = (int)Math.round((yRelatif - 5) / (60.0 / Math.max(1, sorties.size() - 1)));
                        if (index >= 0 && index < sorties.size()) {
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            filSortieIndices.put(fil, index); // Stocker l'index de sortie
                            controller.ajouterFil(fil);
                        }
                    } else {
                        // Connexion à une entrée
                        index = (int)Math.round((yRelatif - 5) / (60.0 / Math.max(1, entrees.size() - 1)));
                        if (index >= 0 && index < entrees.size()) {
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            filEntreeIndices.put(fil, index); // Stocker l'index d'entrée
                            controller.ajouterFil(fil);
                        }
                    }
                } else {
                    // Gestion standard des autres composants
                    switch (cible) {
                        case PorteET et -> {
                            // Hauteur d'une PorteET : 70
                            double hauteur = 70;
                            if (y < cible.getY() + hauteur / 2) {
                                fil = et.getEntree1();
                            } else {
                                fil = et.getEntree2();
                            }
                            if (fil.getSource().isEmpty()) {
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);
                            }
                        }
                        case PorteOU ou -> {
                            // Hauteur d'une PorteOU : 70
                            double hauteur = 70;
                            if (y < cible.getY() + hauteur / 2) {
                                fil = ou.getEntree1();
                            } else {
                                fil = ou.getEntree2();
                            }
                            if (fil.getSource().isEmpty()) {
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);
                            }
                        }
                        case PorteNON non -> {
                            if (non.getEntree().getSource().isEmpty()) {
                                fil = non.getEntree();
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);
                            }
                        }
                        case Sortie sortie -> {
                            if (sortie.getEntree().getSource().isEmpty()) {
                                fil = sortie.getEntree();
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);
                            }
                        }
                        case Constante c -> {
                            if (c.getSortie().getSource().isEmpty()) {
                                fil = c.getSortie();
                                fil.ajouterSource(composantSelect);
                                fil.ajouterDestination(cible);
                                controller.ajouterFil(fil);
                            }
                        }
                        default -> {}
                    }
                }
            } else {
                // Gestion des fils non connectés
                fil.ajouterSource(composantSelect);
                controller.ajouterFil(fil);
                filsSansDes.put(fil, new Point2D(x, y));
            }
        }

        // Réinitialisation
        posX = -1;
        posY = -1;
        composantSelect = null;
        surPoint = false;
        closestEntreeIndex = -1;
        closestSortieIndex = -1;
        isSortiePoint = false;

        redessinerCanvas();
    }

    // pour verifier si la souris est sur un point
    private boolean estSurLePoint(double mouseX, double mouseY, double pointX, double pointY, double rayon) {

        return Math.abs(mouseX - pointX) <= rayon && Math.abs(mouseY - pointY) <= rayon;

    }
    private Composant trouverComposantCible(double mouseX, double mouseY) {
        double rayon = 10; // Tolérance pour cliquer sur un point de connexion

        for (Composant c : controller.getComposants()) {
            if (c instanceof SuperComposant sc) {
                Circuit circuit = sc.getCircuit();
                List<Composant> entrees = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Constante).toList();
                List<Composant> sorties = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Sortie).toList();

                int nbEntrees = entrees.size();
                int nbSorties = sorties.size();
                double ySpacingEntree = nbEntrees > 1 ? 60.0 / (nbEntrees - 1) : 0;
                double ySpacingSortie = nbSorties > 1 ? 60.0 / (nbSorties - 1) : 0;

                // Vérifier les points d'entrée
                double minDistanceEntree = Double.MAX_VALUE;
                for (int i = 0; i < nbEntrees; i++) {
                    double yPos = c.getY() + 5 + i * ySpacingEntree;
                    if (estSurLePoint(mouseX, mouseY, c.getX() - 5, yPos, rayon)) {
                        double distance = Math.sqrt(Math.pow(mouseX - (c.getX() - 5), 2) + Math.pow(mouseY - yPos, 2));
                        if (distance < minDistanceEntree) {
                            minDistanceEntree = distance;
                            closestEntreeIndex = i; // Update du plus proche index
                        }
                        return c;
                    }
                }

                // Vérifier les points de sortie
                double minDistanceSortie = Double.MAX_VALUE;
                for (int i = 0; i < nbSorties; i++) {
                    double yPos = c.getY() + 5 + i * ySpacingSortie;
                    if (estSurLePoint(mouseX, mouseY, c.getX() + 150, yPos, rayon)) {
                        double distance = Math.sqrt(Math.pow(mouseX - (c.getX() + 150), 2) + Math.pow(mouseY - yPos, 2));
                        if (distance < minDistanceSortie) {
                            minDistanceSortie = distance;
                            closestSortieIndex = i; // update du plus proche index
                        }
                        return c;
                    }
                }
            } else if (c instanceof Constante) {
                if (estSurLePoint(mouseX, mouseY, c.getX() + 15, c.getY() + 6, rayon)) {
                    return c;
                }
            } else if (c instanceof Sortie) {
                if (estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 7, rayon)) {
                    return c;
                }
            } else if (c instanceof PorteET || c instanceof PorteOU) {
                if (estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 10, rayon) ||
                        estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 45, rayon) ||
                        estSurLePoint(mouseX, mouseY, c.getX() + 95, c.getY() + 30, rayon)) {
                    return c;
                }
            } else if (c instanceof PorteNON) {
                if (estSurLePoint(mouseX, mouseY, c.getX() - 5, c.getY() + 30, rayon) ||
                        estSurLePoint(mouseX, mouseY, c.getX() + 95, c.getY() + 30, rayon)) {
                    return c;
                }
            }
        }
        return null;
    }

    private Point2D trouverPointSortie(List<Composant> sources, Fil fil) {
        if (!sources.isEmpty()) {
            Composant src = sources.getFirst();
            if (src instanceof SuperComposant sc) {
                Circuit circuit = sc.getCircuit();
                List<Composant> sorties = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Sortie).toList();
                int nbSorties = sorties.size();

                double ySpacingSortie = nbSorties > 1 ? 60.0 / (nbSorties - 1) : 0;
                int index = filSortieIndices.getOrDefault(fil, 0); // Utiliser l'index stocké
                double yPos = src.getY() + 5 + index * ySpacingSortie;

                return new Point2D(src.getX() + 150, yPos);
            } else if (src instanceof PorteET || src instanceof PorteOU) {
                return new Point2D(src.getX() + 95, src.getY() + 30);
            } else if (src instanceof PorteNON) {
                return new Point2D(src.getX() + 95, src.getY() + 30);
            } else if (src instanceof Constante) {
                return new Point2D(src.getX() + 15, src.getY() + 6);
            } else if (src instanceof Sortie) {
                return new Point2D(src.getX() - 5, src.getY() + 7);
            }
        }
        return null;
    }

    private Point2D trouverPointEntree(Composant dest, Fil fil) {
        if (dest == null) {
            return null;
        }

        if (dest instanceof SuperComposant sc) {
            Circuit circuit = sc.getCircuit();
            List<Composant> entrees = circuit.getComposants().stream()
                    .filter(comp -> comp instanceof Constante).toList();
            int nbEntrees = entrees.size();

            if (nbEntrees > 0) {
                double ySpacingEntree = nbEntrees > 1 ? 60.0 / (nbEntrees - 1) : 0;
                int index = filEntreeIndices.getOrDefault(fil, 0); // Utiliser l'index stocké
                double yPos = dest.getY() + 5 + index * ySpacingEntree;
                return new Point2D(dest.getX() - 5, yPos);
            }
            return new Point2D(dest.getX() - 5, dest.getY() + 5);
        } else if (dest instanceof PorteET et) {
            if (fil == et.getEntree1())
                return new Point2D(dest.getX() - 5, dest.getY() + 10);
            else if (fil == et.getEntree2()) {
                return new Point2D(dest.getX() - 5, dest.getY() + 45);
            }
        } else if (dest instanceof PorteOU ou) {
            if (fil == ou.getEntree1())
                return new Point2D(dest.getX() - 5, dest.getY() + 10);
            else if (fil == ou.getEntree2()) {
                return new Point2D(dest.getX() - 5, dest.getY() + 45);
            }
        } else if (dest instanceof PorteNON non) {
            return new Point2D(non.getX() - 5, non.getY() + 30);
        } else if (dest instanceof Sortie sortie) {
            return new Point2D(sortie.getX() - 5, sortie.getY() + 7);
        } else if (dest instanceof Constante constante) {
            return new Point2D(constante.getX() + 15, constante.getY() + 6);
        }

        return null;
    }

    public static void main(String[] args) {
        launch(args);
    }


}