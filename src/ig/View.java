package ig;
import Rec.*;
import java.util.*;
import Fich.ComposantAvecTableVerite;
import Rec.SuperComposantView;
import Rec.SuperComposant;

import circuit.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/*  j'ai toujours le probleme des fils (PorteET/PorteNON)
 * et dois trouver un moyen de faire  : que  le composant source prend aussi la valeur du composant destgit    */

import javafx.scene.text.Text;
import java.util.*;
import java.util.List;


//je dois trouver un moyen de faire : que le composant source prend aussi la valeur du composant dest,
// je dois trouver un moyen pour qu'un fil parte à chaque point de connexion

public class View extends Application {
    private static ControllerView controller;
    private Canvas canvas;
    private GraphicsContext gc;
    private boolean simulateActive = false; // pour savoir si le bouton de simulation a été activé
    private  Fil filselect=null;
    private Composant composantSelect = null;  // le composant qui a ete cliqué
    private double offsetX, offsetY; // pour le déplacement des composants sur canvas
    private boolean surPoint = false;  // le point de connexion qui a ete cliqué
    private SuperComposantView superComposantView;
    private int closestEntreeIndex = -1; //
    private int closestSortieIndex = -1;
    private final Map<Fil, Point2D> filsSansDes = new HashMap<>();
    private final Map<Fil, Integer> filEntreeIndices = new HashMap<>(); // Associe chaque fil à son index de point d'entrée
    private final Map<Fil, Integer> filSortieIndices = new HashMap<>();


    private double posX = -1, posY = -1; // Coordonnées de la ligne temporaire
    //
    TreeView<String> treeL;
    BorderPane root = new BorderPane();
    Text statusText = new Text();
    TreeItem<String>compimp;
    private TreeItem<String> main;
    private TreeItem<String> project;
    private Map<TreeItem<String>, Canvas> circuitCanvases;


    @Override
    public void start(Stage primaryStage) {
        controller = new ControllerView(this, new Circuit());
        circuitCanvases = new HashMap<>();
        canvas = new Canvas(800, 800);
        gc = canvas.getGraphicsContext2D();
        dessinerCanvas();

        SuperComposant superComposant = new SuperComposant("SuperComposant1", 0, 0, controller.getCircuit());
        superComposantView = new SuperComposantView(canvas, gc, superComposant);

        //  les Boutons
        Image logo = new Image("/icons/icons8-circuit-48.png");

        //  les Boutons

        Button superComposantButton = StyledButton("SUPER-COMP");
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
        MenuItem importJson=new MenuItem("Import Config");
        /*action sur import*/
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e->System.exit(0));
        fileMenu.getItems().addAll(newItem,openItem,saveItem,importItem,importJson,exitItem);




        Menu projetMenu =StyleMenu("Project");
        MenuItem addCircuit=new MenuItem("Add Circuit");
        MenuItem rmCircuit=new MenuItem("Remove Circuit");
        projetMenu.getItems().addAll(addCircuit,rmCircuit);

        Menu editMenu =StyleMenu("Edit");
        MenuItem deleteItem=new MenuItem("Delete       Ctrl+D");
        deleteItem.setOnAction(e->controller.deleteComposant());
        MenuItem selectAllItem=new MenuItem("Selected All         supprimer");
        editMenu.getItems().addAll(deleteItem,selectAllItem);
        Menu helpMenu=StyleMenu("Help");
       // helpMenu.setGraphic(imageView5);

        MenuItem userGuideItem = new MenuItem("User Guide /Tutorial");
        helpMenu.getItems().add(userGuideItem);

        menuBar.getMenus().addAll(fileMenu,editMenu,projetMenu,helpMenu);



        HBox buttonBox = new HBox(20, ConstanteButton, SortieButton, EtButton, OuButton, NonButton, SimulateButton, superComposantButton,ResetButton);
        buttonBox.setPadding(new Insets(20,40,15,0));

        buttonBox.setAlignment(Pos.TOP_RIGHT);



        HBox topToolbar = new HBox(15);
        topToolbar.setAlignment(Pos.CENTER_LEFT);
        topToolbar.setPadding(new Insets(5, 10, 5, 10));


        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topToolbar.getChildren().addAll(menuBar, spacer,buttonBox);

        // la bibliothèque

        TreeItem<String> rootV =new TreeItem<>("Library");
        rootV.setExpanded(true);

        //categories principales
        // ajouté ****
        // Modifier la création de l'élément Main pour le garder en référence
        project = new TreeItem<>("Project");
        project.setExpanded(true);
        main = new TreeItem<>("Main");
        circuitCanvases.put(main, canvas);
        main.setExpanded(true); // Pour afficher ses enfants par défaut
        project.getChildren().add(main);
// Ajouter un listener pour les clics sur les éléments Main
       /* treeL.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
           /* if(newVal != null && newVal.getParent() == main) {
                // Mettre à jour le canvas avec le circuit correspondant
                controller.switchCircuit(newVal.getValue());
                redessinerCanvas();
            }
            redessinerCanvas();
        });*/
       // **** fin
        //TreeItem<String>main=new TreeItem<>("Main");
        /*pour import */
        TreeItem<String>gates=new TreeItem<>("Logique (Gates)");
        TreeItem<String>gate1= new TreeItem<>("Porte ET");
        TreeItem<String>gate2=new TreeItem<>("Porte OU");
        TreeItem<String>gate3=new TreeItem<>("Porte NON");
        TreeItem<String>gate4=new TreeItem<>("Porte XOR");
        TreeItem<String>gate5=new TreeItem<>("Porte NAND");
        TreeItem<String>gate6=new TreeItem<>("Porte NOR");
        gates.getChildren().addAll(Arrays.asList(gate1,gate2,gate3,gate4,gate5,gate6));

        TreeItem<String>Composants=new TreeItem<>("Composants pré-implémentés");
        TreeItem<String>arithmetic=new TreeItem<>("Arithmétique");
        TreeItem<String>somm=new TreeItem<>("Additionneur 8-bit");
        TreeItem<String>add=new TreeItem<>("Additionneur 1-bit");
        TreeItem<String>multi=new TreeItem<>("Multiplicateur 8-bit");
        TreeItem<String>memory=new TreeItem<>("Memory");
        compimp=new TreeItem<>("Composants personnalisés");
        arithmetic.getChildren().addAll(Arrays.asList(add,somm,multi));
        Composants.getChildren().addAll(Arrays.asList(gates,arithmetic,memory));
        Composants.setExpanded(true);
        gates.setExpanded(true);

        rootV.getChildren().addAll(Arrays.asList(project,Composants,compimp));

         treeL = getStringTreeView(rootV);
        treeL.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                selectCircuit(newValue);
            }
        });

        VBox libraryBox=new VBox();
        libraryBox.getChildren().addAll(treeL);
        libraryBox.setPadding(new javafx.geometry.Insets(20));
        libraryBox.setSpacing(10);

        // Organisation principale
       // BorderPane root = new BorderPane();
        root.setTop(topToolbar);
        root.setRight(canvas);
        root.setLeft(libraryBox);
        BorderPane.setMargin(canvas, new Insets(20, 50, 0, 0));

        Scene scene = new Scene(root, 1000, 650);
        primaryStage.setTitle("ArchSimul");
        primaryStage.setScene(scene);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("styles.css")).toExternalForm());
        primaryStage.getIcons().add(logo);
        primaryStage.show();


        // ajout des raccourcis
        KeyCombination fermerApp = new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN);
        KeyCombination pleinEcran = new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN);
        KeyCombination suppAll = new KeyCodeCombination(KeyCode.DELETE);
        KeyCombination supprimerElement = new KeyCodeCombination(KeyCode.D, KeyCombination.CONTROL_DOWN);


        // Ajouter un écouteur d'événements clavier
        //Gestionnaire d'évènement
        scene.setOnKeyPressed(event -> {
            if (fermerApp.match(event))
                primaryStage.close();
            else if (pleinEcran.match(event))
                primaryStage.setFullScreen(!primaryStage.isFullScreen());
            else if (supprimerElement.match(event)) {
                if (composantSelect!=null)
                {  controller.deleteComposant(composantSelect);
                    composantSelect=null;
                } else if (filselect!=null) {
                    controller.deleteFil(filselect);
                    filselect=null;
                }
            }

            else if (suppAll.match(event)) {
                controller.resetCircuit();
            }
        });


        GestionnairesEvenements(ConstanteButton, SortieButton, EtButton, OuButton, NonButton, SimulateButton, superComposantButton,ResetButton,openItem,saveItem, importItem,newItem ,importJson ,addCircuit,rmCircuit);
        redessinerCanvas();
    }


    private  TreeView<String> getStringTreeView(TreeItem<String> rootV) {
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
                            case "Porte ET" -> controller.ajouterComposant("ET");
                            case "Porte OU" -> controller.ajouterComposant("OU");
                            case "Porte NON" -> controller.ajouterComposant("NON");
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


    private void GestionnairesEvenements(Button ConstanteButton, Button SortieButton, Button EtButton, Button OuButton, Button NonButton, Button SimulateButton, Button superComposantButton, Button ResetButton, MenuItem openItem, MenuItem saveItem, MenuItem importItem, MenuItem newItem, MenuItem importJson, MenuItem addCircuit, MenuItem rmCircuit) {

        importJson.setOnAction(e -> {
            ComposantAvecTableVerite c = controller.importerFichJson();
            if (c != null) {
                String nom = c.getNom();

                // Ajouter directement le composant importé à la liste des composants
                controller.getComposants().add(c);

                // Vérifier si l'ajout a bien été fait
                System.out.println("Ajout du composant importé : " + c.getNom());

                // Créer un nouvel élément TreeItem avec le nom du fichier
                TreeItem<String> newI = new TreeItem<>(nom);
                compimp.getChildren().add(newI);
                System.out.println("Composant importé : " + c.getNom());
                System.out.println("Nombre de fils d'entrée calculé : " + c.getFilsEntree().size());

                // Redessiner immédiatement après l'ajout
                redessinerCanvas();
                dessinerPointsEntree(c,c.getFilsEntree());
            } else {
                statusText.setText("Erreur lors de l'ouverture du Fichier");
            }

           /* ComposantAvecTableVerite c=controller.importerFichJson();

            if (c != null) {
                String nom = c.getNom();
                // Créer un nouvel élément TreeItem avec le nom du fichier
                TreeItem<String> newI = new TreeItem<>(nom);


                // Ajouter l'élément dans "Composants personnalisés"
                compimp.getChildren().add(newI);
            } else {
                statusText.setText("Erreur lors de l'ouverture du Fichier");
            }
            // s.afficherSuperComposant();
            treeL.setOnMouseClicked(event -> {
                TreeItem<String> selectedItem = treeL.getSelectionModel().getSelectedItem();
                String nom = c.getNom();
                if (selectedItem != null) {
                    String nomSelectionne = selectedItem.getValue();

                    // Vérifier si ce nom correspond à un composant importé
                    for (TreeItem<String> item : compimp.getChildren()) {
                        if (item.getValue().equals(nomSelectionne) && item.getValue().equals(nom)) {
                            // Si on trouve l'élément, afficher son SuperComposant
                            //  SuperComposantView c = new SuperComposantView(canvas, gc, controller.importerCircuit());
                            controller.ajouterComposant("json");
                            redessinerCanvas();
                            System.out.println("Position : " + c.getX() + ", " + c.getY());

                            break;
                        }
                    }
                }
            });*/
        });
        importItem.setOnAction(e -> {

            SuperComposantView s=new SuperComposantView(canvas, gc,  controller.importerCircuit());
            String nom=s.getSuperComposant().getNom();
            if (s != null) {
                // Créer un nouvel élément TreeItem avec le nom du fichier
                TreeItem<String> newI = new TreeItem<>(nom);


                // Ajouter l'élément dans "Composants personnalisés"
                compimp.getChildren().add(newI);
            } else {
                statusText.setText("Erreur lors de l'ouverture du circuit.");
            }
           // s.afficherSuperComposant();
            treeL.setOnMouseClicked(event -> {
                TreeItem<String> selectedItem = treeL.getSelectionModel().getSelectedItem();

                if (selectedItem != null) {
                    String nomSelectionne = selectedItem.getValue();

                    // Vérifier si ce nom correspond à un composant importé
                    for (TreeItem<String> item : compimp.getChildren()) {
                        if (item.getValue().equals(nomSelectionne) && item.getValue().equals(nom)) {
                            // Si on trouve l'élément, afficher son SuperComposant
                          //  SuperComposantView c = new SuperComposantView(canvas, gc, controller.importerCircuit());
                            s.afficherSuperComposant();
                            break;
                        }
                    }
                }
            });
        });
        newItem.setOnAction(e -> {
            try {
                Stage newStage = new Stage();
                View newBut = new View();
                newBut.start(newStage);
            } catch (Exception ex) {
                System.out.println(ex);
            }
        });
      /*  newItem.setOnAction(e ->
            TextField texto = new TextField();
            texto.setPromptText("Nom du circuit");
            Button buttonC = new Button("Creer");
            HBox inputBox = new HBox(10, texto, buttonC);
            inputBox.setAlignment(Pos.CENTER);
            inputBox.setPadding(new Insets(10));
            // appliquer les styles:
            inputBox.setStyle("-fx-background-color: #8AA1B1; " + // Bleu grisâtre
                    "-fx-border-color: #5D737E; " +     // Bleu foncé désaturé
                    "-fx-border-radius: 8px; " +
                    "-fx-background-radius: 8px; " +
                    "-fx-padding: 10px;");

            texto.setStyle("-fx-background-color: #B0C4DE; " +  // Bleu lavande
                    "-fx-text-fill: #2C3E50; " +
                    "-fx-border-color: #5D737E; " +
                    "-fx-border-radius: 5px;");
            buttonC.setStyle("-fx-background-color: #5D737E; " + // Bleu gris plus foncé
                    "-fx-text-fill: white; " +
                    "-fx-border-radius: 5px; " +
                    "-fx-background-radius: 5px; " +
                    "-fx-padding: 5px 10px;");

            // Ajout de l'inputBox à la scène (exemple : en bas de l'arbre)
            VBox parent = (VBox) treeL.getParent(); // Supposons que treeL est dans un VBox
            parent.getChildren().add(inputBox);

            // Gestion du bouton valider
            buttonC.setOnAction(ev -> {
                String nom = texto.getText().trim();
                if (!nom.isEmpty()) {
                    TreeItem<String> newCircuit = new TreeItem<>(nom);
                    main.getChildren().add(newCircuit);
                    redessinerCanvas();
                }
                parent.getChildren().remove(inputBox); // Supprime la boîte après validation
            });
        });*/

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
            }
            else if (c instanceof Constante) {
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
            } else if( c instanceof ComposantAvecTableVerite){
                double x = c.getX();
                double y = c.getY();
                double largeur = 100; // Même largeur que PorteET/PorteOU
                double hauteur = 70;  // Même hauteur que PorteET/PorteOU
                double arrondi = 20;  // Un arrondi légèrement plus petit

                // Dessiner le contour du rectangle
                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRoundRect(x, y, largeur, hauteur, arrondi, arrondi);

                // Remplir le rectangle avec une couleur bleue foncée
                gc.setFill(Color.DARKGRAY);
                gc.fillRoundRect(x, y, largeur, hauteur, arrondi, arrondi);

                // Ajouter un petit cercle à droite du rectangle (sortie)
                gc.setFill(colorComp);
                gc.fillOval(x + largeur - 5, y + (hauteur / 2) - 5, 10, 10); // Plus petit pour correspondre aux autres

                // Dessiner les points d'entrée
                List<Fil> filsEntree = ((ComposantAvecTableVerite) c).getFilsEntree();
                if (filsEntree != null && !filsEntree.isEmpty()) {
                    dessinerPointsEntree(c, filsEntree);
                }
            }

            else{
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

                        Color val = controller.getCouleur(et.getEntree1());
                        dessinerPoint(val, c, et.getEntree2());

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


                    }
                    default -> {}
                }
            }
        }

        // Dessiner les fils
        for (Fil fil : controller.getFils()) {
            Color couleur = determinerCouleur(fil);
            gc.setStroke(couleur);
            gc.setLineWidth(3);

            Point2D sourcePoint = trouverPointSortie(fil.getSource()); // Passer le fil
            Point2D destPoint;
            if (!fil.getDestination().isEmpty()) {
                Composant dest = fil.getDestination().getFirst();
                destPoint = trouverPointEntree(dest, fil);
            } else {
                destPoint = filsSansDes.get(fil);
            }

            if (sourcePoint != null &&  destPoint != null)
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
    //méthode qui calcule dynamiquement où placer les points d’entrée si on a plusieurs ( pour Composant avec table de verité)
    private void dessinerPointsEntree(Composant c, List<Fil> entrees) {
        int nombreEntrees = entrees.size();
        double hauteurTotale = 70; // Hauteur du composant
        double espaceEntrePoints = hauteurTotale / (nombreEntrees + 1); // Espacement

        for (int i = 0; i < nombreEntrees; i++) {
            Color couleurFil = controller.getCouleur(entrees.get(i));
            gc.setFill(couleurFil);

            double posY = c.getY() + (i + 1) * espaceEntrePoints; // Position Y calculée
            gc.fillOval(c.getX() - 5, posY, 10, 10); // Dessiner le point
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

    private boolean isSortiePoint = false;
    private void pressionSouris(double x, double y) {
        filselect = trouverFilClique(x, y);
        if (filselect != null) {
            composantSelect = null;
        }
        else {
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

                    // Gestion de la sélection pour les points de connexion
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
                 }
                if (c instanceof ComposantAvecTableVerite) {
                    ComposantAvecTableVerite autre = (ComposantAvecTableVerite) c;
                    double espaceEntrePoints = 70 / (autre.getFilsEntree().size() + 1);
                    for (int i = 0; i < autre.getFilsEntree().size(); i++) {
                        double posY = c.getY() + (i + 1) * espaceEntrePoints;
                        if (estSurLePoint(x, y, c.getX() - 5, posY, 5)) {
                            composantSelect = c;
                            filselect = null;
                            surPoint = true;
                            posX = x;
                            posY = y;
                            return;
                        }
                    }
                    // Vérifier le corps du composant pour le déplacement
                    if (x >= c.getX() && x <= c.getX() + 100 && y >= c.getY() && y <= c.getY() + 70) {
                        composantSelect = c;
                        offsetX = x - c.getX();
                        offsetY = y - c.getY();

                        surPoint = false;
                        return;
                    }
                }
                if (c instanceof Sortie) {
                    if ( estSurLePoint(x, y, c.getX() - 5, c.getY() + 7, 5)) {
                        composantSelect = c;
                        filselect=null;
                        surPoint = true;
                        posX = x;
                        posY = y;
                        return;

                    }
                    else if (x >= c.getX() && x <= c.getX() + 25 && y >= c.getY() && y <= c.getY() + 25) {
                        composantSelect = c;
                        offsetX = x - c.getX();
                        offsetY = y - c.getY();
                        surPoint = false;
                        return; // On sort dès qu'on trouve un composant
                    }

                }
                if (c instanceof Constante) {
                    if (estSurLePoint(x, y, c.getX() + 20, c.getY() + 10, 5)) {
                        composantSelect = c;
                        filselect = null;
                        surPoint = true;
                        posX = x;
                        posY = y;
                        return;

                    }
                    else if (x >= c.getX() && x <= c.getX() + 20 && y >= c.getY() && y <= c.getY() + 20) {
                        composantSelect = c;
                        offsetX = x - c.getX();
                        offsetY = y - c.getY();
                        surPoint = false;
                        return; // On sort dès qu'on trouve un composant
                    }
                }
                else if (c instanceof PorteET || c instanceof PorteNON || c instanceof PorteOU) {
                    if (estSurLePoint(x, y, c.getX() + 100, c.getY() + 35, 10) || // Point de sortie
                            estSurLePoint(x, y, c.getX() - 5, c.getY() + 30, 10) ||  // Entrée unique pour NOT
                            estSurLePoint(x, y, c.getX() - 5, c.getY() + 50, 10) ||  // Entrée 1 pour AND/OR
                            estSurLePoint(x, y, c.getX() - 5, c.getY() + 15, 10)    // Entrée 2 pour AND/OR
                    )
                    {
                        composantSelect = c;
                        filselect = null;
                        surPoint = true;
                        posX = x;
                        posY = y;
                        return;
                    }
                    else if (x >= c.getX() && x <= c.getX() + 100 && y >= c.getY() && y <= c.getY() + 70) {
                        composantSelect = c;
                        offsetX = x - c.getX();
                        offsetY = y - c.getY();
                        surPoint = false;
                        return; // On sort dès qu'on trouve un composant
                    }
                }


            }

                }
            }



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
            Composant cible = trouverComposantCible(x, y);
            Fil fil = new Fil();

            if (cible != null) {
                if (cible instanceof SuperComposant sc) {
                    Circuit circuit = sc.getCircuit();
                    List<Composant> entrees = circuit.getComposants().stream()
                            .filter(c -> c instanceof Constante)
                            .sorted(Comparator.comparingDouble(Composant::getY))
                            .toList();
                    List<Composant> sorties = circuit.getComposants().stream()
                            .filter(c -> c instanceof Sortie)
                            .sorted(Comparator.comparingDouble(Composant::getY))
                            .toList();

                    double yRelatif = y - cible.getY();
                    int index;

                    if (isSortiePoint) {
                        index = (int) Math.round((yRelatif - 5) / (60.0 / Math.max(1, sorties.size() - 1)));
                        if (index >= 0 && index < sorties.size()) {
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            filSortieIndices.put(fil, index);
                            controller.ajouterFil(fil);
                        }
                    } else {
                        index = (int) Math.round((yRelatif - 5) / (60.0 / Math.max(1, entrees.size() - 1)));
                        if (index >= 0 && index < entrees.size()) {
                            fil.ajouterSource(composantSelect);
                            fil.ajouterDestination(cible);
                            filEntreeIndices.put(fil, index);
                            controller.ajouterFil(fil);
                        }
                    }
                } else {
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
                                break;
                            }
                        }
                        case ComposantAvecTableVerite t -> {
                            List<Fil> entrees = t.getFilsEntree();
                            for (Fil entree : entrees) {
                                if (entree.getSource().isEmpty() && entree.getDestination().isEmpty()) {
                                    fil = entree;
                                    fil.ajouterSource(composantSelect);
                                    fil.ajouterDestination(cible);
                                    controller.ajouterFil(fil);
                                    break;
                                }
                            }
                        }
                        default -> {}
                    }
                }
            } else {
                fil.ajouterSource(composantSelect);
                controller.ajouterFil(fil);
                filsSansDes.put(fil, new Point2D(x, y));
            }

            // Réinitialisation des variables liées à la création de fil
            posX = -1;
            posY = -1;
            surPoint = false;
            closestEntreeIndex = -1;
            closestSortieIndex = -1;
            isSortiePoint = false;
        }

        redessinerCanvas();
    }

            // pour verifier si la souris est sur un point de connexion
            private boolean estSurLePoint ( double mouseX, double mouseY, double pointX, double pointY, double rayon){

                return Math.abs(mouseX - pointX) <= rayon && Math.abs(mouseY - pointY) <= rayon;

<<<<<<< HEAD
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
            } else if (c instanceof ComposantAvecTableVerite) {
                ComposantAvecTableVerite t = (ComposantAvecTableVerite) c;
                double espaceEntrePoints = 70 / (t.getFilsEntree().size() + 1);
                for (int i = 0; i < t.getFilsEntree().size(); i++) {
                    double posY = c.getY() + (i + 1) * espaceEntrePoints;
                    if (estSurLePoint(mouseX, mouseY, c.getX() - 5, posY, rayon)) {
                        return c;
                    }
                }
            } else if (c instanceof SuperComposant sc) {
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
            }else {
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

=======
            }
            /*
            private Composant trouverComposantCible ( double mouseX, double mouseY) {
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

                        } else if (c instanceof ComposantAvecTableVerite) {
                            ComposantAvecTableVerite t = (ComposantAvecTableVerite) c;
                            double espaceEntrePoints = 70 / (t.getFilsEntree().size() + 1);
                            for (int i = 0; i < t.getFilsEntree().size(); i++) {
                                double posY = c.getY() + (i + 1) * espaceEntrePoints;
                                if (estSurLePoint(mouseX, mouseY, c.getX() - 5, posY, rayon)) {
                                    return c;
                                }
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
                        return null;
                    }
                }
                return null;
            }*/
            // pour trouver un composant cible
            private Composant trouverComposantCible(double mouseX, double mouseY) {
                double rayon = 10; // Tolérance pour cliquer sur un point de connexion

                for (Composant c : controller.getComposants()) {
                    // Vérifier chaque point de connexion possible
                    if (c instanceof Constante) {
                        if (estSurLePoint(mouseX, mouseY, c.getX() + 15, c.getY() + 6, rayon)) {
                            return c;
                        }
                    } else if (c instanceof ComposantAvecTableVerite) {
                                ComposantAvecTableVerite t = (ComposantAvecTableVerite) c;
                                double espaceEntrePoints = 70 / (t.getFilsEntree().size() + 1);
                                for (int i = 0; i < t.getFilsEntree().size(); i++) {
                                    double posY = c.getY() + (i + 1) * espaceEntrePoints;
                                    if (estSurLePoint(mouseX, mouseY, c.getX() - 5, posY, rayon)) {
                                        return c;
                                    }
                                }
                            } else if (c instanceof SuperComposant sc) {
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
                            }else {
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
>>>>>>> afefd1f894305ed92e33bbc58680c9c2a5c81928


    private Point2D trouverPointSortie(List<Composant> sources) {
<<<<<<< HEAD
    if (!sources.isEmpty()) {
        Composant src = sources.getFirst();
        if (src instanceof SuperComposant sc) {
=======
        if (!sources.isEmpty()) {
            Composant src = sources.getFirst();
            if (src instanceof SuperComposant sc) {
                Circuit circuit = sc.getCircuit();
                List<Composant> sorties = circuit.getComposants().stream()
                        .filter(comp -> comp instanceof Sortie)
                        .sorted(Comparator.comparingDouble(Composant::getY))
                        .toList();
                int nbSorties = sorties.size();
                double ySpacingSortie = nbSorties > 1 ? 60.0 / (nbSorties - 1) : 0;
                int index = (closestSortieIndex >= 0 && closestSortieIndex < nbSorties) ? closestSortieIndex : 0;
                double yPos = src.getY() + 5 + index * ySpacingSortie;
                return new Point2D(src.getX() + 145 + 5, yPos + 5);
            } else if (src instanceof PorteET || src instanceof PorteOU) {
                return new Point2D(src.getX() + 100, src.getY() + 35);
            } else if (src instanceof PorteNON) {
                return new Point2D(src.getX() + 100, src.getY() + 35);
            } else if (src instanceof Constante) {
                return new Point2D(src.getX() + 20, src.getY() + 10);
            } else if (src instanceof Sortie) {
                return new Point2D(src.getX() - 5, src.getY() + 10);
            } else if (src instanceof ComposantAvecTableVerite) {
                return new Point2D(src.getX() + 95 + 5, src.getY() + 35);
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
            case ComposantAvecTableVerite c ->{ // faut verifier qu'elle marche bien
                List<Fil> entrees = c.getFilsEntree(); // la liste des entrées du composant
                int index = entrees.indexOf(fil); // Trouver l'index du fil dans les entrées

                if (index != -1) { // Vérifier que le fil est bien une entrée de ce composant
                    double hauteurTotale = 70; // Hauteur totale du composant
                    double espaceEntrePoints = hauteurTotale / (entrees.size() + 1); // Espacement dynamique

                    double posY = c.getY() + (index + 1) * espaceEntrePoints; // Position dynamique
                    return new Point2D(c.getX() - 5, posY); // Retourne la position correcte
                }
            }
            case SuperComposant sc -> {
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
            }
            default -> {
            }
        }

        return null ;

    }
    /*
    // renvoie le point d'entrée du fil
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
            case ComposantAvecTableVerite c ->{ // faut verifier qu'elle marche bien
                List<Fil> entrees = c.getFilsEntree(); // la liste des entrées du composant
                int index = entrees.indexOf(fil); // Trouver l'index du fil dans les entrées

                if (index != -1) { // Vérifier que le fil est bien une entrée de ce composant
                    double hauteurTotale = 70; // Hauteur totale du composant
                    double espaceEntrePoints = hauteurTotale / (entrees.size() + 1); // Espacement dynamique

                    double posY = c.getY() + (index + 1) * espaceEntrePoints; // Position dynamique
                    return new Point2D(c.getX() - 5, posY); // Retourne la position correcte
                }
            }
            default -> {}
        }

        if (dest instanceof SuperComposant sc) {
>>>>>>> afefd1f894305ed92e33bbc58680c9c2a5c81928
            Circuit circuit = sc.getCircuit();
            List<Composant> sorties = circuit.getComposants().stream()
                    .filter(comp -> comp instanceof Sortie)
                    .sorted(Comparator.comparingDouble(Composant::getY))
                    .toList();
            int nbSorties = sorties.size();
            double ySpacingSortie = nbSorties > 1 ? 60.0 / (nbSorties - 1) : 0;
            int index = (closestSortieIndex >= 0 && closestSortieIndex < nbSorties) ? closestSortieIndex : 0;
            double yPos = src.getY() + 5 + index * ySpacingSortie;
            return new Point2D(src.getX() + 145 + 5, yPos + 5); // Centre du cercle de sortie
        } else if (src instanceof PorteET || src instanceof PorteOU) {
            return new Point2D(src.getX() + 95 + 5, src.getY() + 30 + 5); // Centre du cercle de sortie
        } else if (src instanceof PorteNON) {
            return new Point2D(src.getX() + 95 + 5, src.getY() + 30 + 5); // Centre du cercle de sortie
        } else if (src instanceof Constante) {
            return new Point2D(src.getX() + 15 + 5, src.getY() + 6 + 5); // Centre du cercle de sortie
        } else if (src instanceof Sortie) {
            return new Point2D(src.getX() - 5 + 5, src.getY() + 7 + 5); // Centre du cercle d'entrée
        } else if (src instanceof ComposantAvecTableVerite) {
            return new Point2D(src.getX() + 95 + 5, src.getY() + 35); // Centre du cercle de sortie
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
        case ComposantAvecTableVerite c ->{ // faut verifier qu'elle marche bien
            List<Fil> entrees = c.getFilsEntree(); // la liste des entrées du composant
            int index = entrees.indexOf(fil); // Trouver l'index du fil dans les entrées

            if (index != -1) { // Vérifier que le fil est bien une entrée de ce composant
                double hauteurTotale = 70; // Hauteur totale du composant
                double espaceEntrePoints = hauteurTotale / (entrees.size() + 1); // Espacement dynamique

                double posY = c.getY() + (index + 1) * espaceEntrePoints; // Position dynamique
                return new Point2D(c.getX() - 5, posY); // Retourne la position correcte
            }
        }
        case SuperComposant sc -> {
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
        }
        default -> {
        }
    }

    return null ;

}


// renvoie le fil qui a été cliqué
private Fil trouverFilClique(double x, double y) {
    double tolerance = 5; // Tolérance en pixels

    // Vérifier les fils connectés ou temporaires
    for (Fil fil : controller.getFils()) {
        Point2D source = trouverPointSortie(fil.getSource());
        Point2D dest;

        // Utiliser la position temporaire si la destination est vide
        if (fil.getDestination().isEmpty()) {
            dest = filsSansDes.get(fil);
        } else {
            dest = trouverPointEntree(fil.getDestination().getFirst(),fil);
        }

        if (source == null || dest == null) continue;

<<<<<<< HEAD
        // Calculer la distance du click à la ligne
        double distance = distancePointALigne(x, y, source.getX(), source.getY(), dest.getX(), dest.getY());
        if (distance < tolerance) {
            return fil;
=======
    // renvoie le fil qui a été cliqué
    private Fil trouverFilClique(double x, double y) {
        double tolerance = 5; // Tolérance en pixels

          // Vérifier les fils connectés ou temporaires
        for (Fil fil : controller.getFils()) {
            Point2D source = trouverPointSortie(fil.getSource());
            Point2D dest;

            // Utiliser la position temporaire si la destination est vide
            if (fil.getDestination().isEmpty()) {
                dest = filsSansDes.get(fil);
            } else {
                dest = trouverPointEntree(fil.getDestination().getFirst(),fil);
            }

            if (source == null || dest == null) continue;

            // Calculer la distance du click à la ligne
            double distance = distancePointALigne(x, y, source.getX(), source.getY(), dest.getX(), dest.getY());
            if (distance < tolerance) {
                return fil;
            }
>>>>>>> afefd1f894305ed92e33bbc58680c9c2a5c81928
        }
    }
    return null;
}
// cette methode permet de calculer  la distance entre le point  (px,py) la droite ((x1,y1),(x2,y2))
private double distancePointALigne(double px, double py, double x1, double y1, double x2, double y2) {
    // Équation de la ligne : ax + by + c = 0
    double a = y2 - y1;
    double b = x1 - x2;
    double c = x2*y1 - x1*y2;

    return Math.abs(a*px + b*py + c) / Math.sqrt(a*a + b*b);
}
//  renvoie  le Map des fils qui n'ont pas de composant destination
public Map<Fil, Point2D> getFilsansDest() {
    return filsSansDes;
}
private void addCircuit() {
    TreeItem<String> newCircuit = new TreeItem<>("Circuit " + (project.getChildren().size() + 1));
    project.getChildren().add(newCircuit);

    Canvas newCanvas = new Canvas(800, 800);
    circuitCanvases.put(newCircuit, newCanvas);

    root.setRight(newCanvas);
    gc = newCanvas.getGraphicsContext2D();
    dessinerCanvas();
    redessinerCanvas();
}

private void removeCircuit() {
    TreeItem<String> selectedItem = treeL.getSelectionModel().getSelectedItem();
    if (selectedItem != null && selectedItem != project && selectedItem!=main) {
        project.getChildren().remove(selectedItem);
        circuitCanvases.remove(selectedItem);

        if (!project.getChildren().isEmpty()) {
            root.setRight(circuitCanvases.get(project.getChildren().get(project.getChildren().size() - 1)));
        } else {
            root.setRight(circuitCanvases.get(project));
        }
    }
}
private void selectCircuit(TreeItem<String> selectedItem) {
    Canvas selectedCanvas = circuitCanvases.get(selectedItem);
    if (selectedCanvas != null) {
        root.setRight(selectedCanvas);
        gc = selectedCanvas.getGraphicsContext2D();
        dessinerCanvas();
    }
}

public static void main(String[] args) {
    launch(args);
}
}

