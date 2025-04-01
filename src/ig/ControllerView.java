package ig;
import java.io.*;
import Rec.*;
import Rec.SuperComposant;
import circuit.*;
import javafx.scene.paint.Color;
import Fich.*;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.util.ArrayList;


public class ControllerView {

    private final View vue;
    private final Circuit circuit;
    private boolean val =true;
    private final SauvgardeSession sauvgardeSession = new SauvgardeSession();
    private final ImportSession importerSession=new ImportSession();
    Text statusText = new Text();
    public ControllerView(View vue, Circuit circuit) {
        this.vue = vue;
        this.circuit = circuit;
    }


    public void ajouterComposant(String nom) {
        Composant composant  ;
        Fil f1 =new Fil();
        Fil f2 =new Fil();
        switch (nom) {
            case "ET":
                composant = new PorteET("ET", 100, 100,f1,f2);
                break;
            case "OU":
                composant = new PorteOU("OU", 150, 100,f1,f2 );
                break;
            case "NON":
                composant=new PorteNON("NON", 500, 100,f1);
                break;

            default:
                return;
        }
        circuit.ajouterComposant(composant);

        vue.redessinerCanvas();
    }
   public SuperComposant importerCircuit(){
       FileChooser fileChooser = new FileChooser();
       Stage newStage = new Stage();
       fileChooser.setTitle("Importer");
       fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("ArchSimul files (*.archsimul)", "*.archsimul"));
       File file = fileChooser.showOpenDialog(newStage);

<<<<<<< HEAD


=======
       if (file != null) {
           try {
               // Ouvrir le circuit
               SuperComposant c=importerSession.ImporterFichiercirc(file.getPath());
               if (c != null) {
                   return c;
                  // statusText.setText("Circuit ouvert avec succès !");
               } else {
                   statusText.setText("Erreur lors de l'ouverture du circuit.");
               }
           } catch (Exception ex) {
               statusText.setText("Erreur lors de l'ouverture : " + ex.getMessage());
           }
       }
       return null;
    }
    public ComposantAvecTableVerite importerFichJson(){
        FileChooser fileChooser = new FileChooser();
        Stage newStage = new Stage();
        fileChooser.setTitle("Importer un fichier de Configuration");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Json files (*.json)","*.json"));
        File file = fileChooser.showOpenDialog(newStage);

        if (file != null) {
            try {
                // Ouvrir le circuit
                System.out.println("debut de la deserialisation");
                ComposantAvecTableVerite c=importerSession.ImporterFichierJson(file.getPath());
                System.out.println(c.getNom());
                      //  importerSession.ImporterFichiercirc(file.getPath());
                if (c != null) {
                    return c;
                    // statusText.setText("Circuit ouvert avec succès !");
                } else {
                    statusText.setText("Erreur lors de l'ouverture du circuit.");
                }
            } catch (Exception ex) {
                statusText.setText("Erreur lors de l'ouverture : " + ex.getMessage());
            }
        }
        return null;
    }
>>>>>>> 33bca25af9f317bc0b9f6aad3ec6a78cf6e187dc
    public void ouvrirCircuit() {
        FileChooser fileChooser = new FileChooser();
        Stage newStage = new Stage();
        fileChooser.setTitle("Ouvrir");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("ArchSimul files (*.archsimul)", "*.archsimul"));
        File file = fileChooser.showOpenDialog(newStage);

        if (file != null) {
            try {
                // Ouvrir le circuit
                Circuit c = sauvgardeSession.open(file.getPath());
                if (c != null) {
                    this.circuit.setComposants(c.getComposants());
                    this.circuit.setFils(c.getFils());
                    // Logs de débogage
                    System.out.println("Circuit ouvert avec succès !");
                    System.out.println("Nombre de composants : " + this.circuit.getComposants().size());
                    System.out.println("Nombre de fils : " + this.circuit.getFils().size());

                    vue.redessinerCanvas();
                    statusText.setText("Circuit ouvert avec succès !");
                } else {
                    statusText.setText("Erreur lors de l'ouverture du circuit.");
                }
            } catch (Exception ex) {
                statusText.setText("Erreur lors de l'ouverture : " + ex.getMessage());
            }
        }
    }
    public void sauvgarderCircuit(){
        FileChooser fileChooser = new FileChooser();
        Stage newStage = new Stage();
        fileChooser.setTitle("Sauvegarder");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("ArchSimul files (*.archsimul)", "*.archsimul"));
        File file = fileChooser.showSaveDialog(newStage);

        if (file != null) {
            if (!file.getPath().endsWith(".archsimul")) {
                file = new File(file.getPath() + ".archsimul");
            }
            try {
                // Sauvegarder le circuit
                Circuit c = this.circuit; // Remplacez par votre objet circuit
                // Log de débogage : vérifier le contenu du circuit
                System.out.println("Nombre de composants à sauvegarder : " + c.getComposants().size());
                System.out.println("Nombre de fils à sauvegarder : " + c.getFils().size());

                sauvgardeSession.save(c, file.getPath());
                statusText.setText("Circuit sauvegardé avec succès !");
            } catch (IOException ex) {
                statusText.setText("Erreur lors de la sauvegarde : " + ex.getMessage());
            }
        }
    }


    public void  ajouterSortie()
    {
        Fil f2 =new Fil();
        Composant s =new Sortie("Sortie" ,50,70,f2) ;
        circuit.ajouterComposant(s);
        vue.redessinerCanvas();
    }
    public  void ajouterConstant()
<<<<<<< HEAD
    {
        Fil f2 =new Fil();
        boolean nouvelleValeur= val;
        val =!val;
        Composant constante =new Constante("CONSTANT", 20,20,nouvelleValeur,f2);
        circuit.ajouterComposant(constante);


        vue.redessinerCanvas();
=======
  {
      Fil f2 =new Fil();
      boolean nouvelleValeur= val;
      val =!val;
      Composant constante =new Constante("CONSTANT", 20,20,nouvelleValeur,f2);
      circuit.ajouterComposant(constante);
        vue.redessinerCanvas();
    }
    public void ajouterComposantAvecTableVerite(){

>>>>>>> 33bca25af9f317bc0b9f6aad3ec6a78cf6e187dc
    }
    public void ajouterFil(Fil f ) {

        circuit.ajouterFil(f);

        vue.redessinerCanvas();
    }


    public ArrayList<Composant> getComposants() {
        return circuit.getComposants();
    }

<<<<<<< HEAD
=======

>>>>>>> 33bca25af9f317bc0b9f6aad3ec6a78cf6e187dc
    public  ArrayList<Fil> getFils()
    {
        return  circuit.getFils();
    }
<<<<<<< HEAD
=======

>>>>>>> 33bca25af9f317bc0b9f6aad3ec6a78cf6e187dc
    public void simulerCircuit() {
        circuit.simuler();
    }

    public void resetCircuit() {

        circuit.getFils().clear();
        circuit.getComposants().clear();
        vue.redessinerCanvas();
    }
 public  void  deleteComposant() {
        if(!getComposants().isEmpty())
         {
         getComposants().remove(circuit.getComposants().size() - 1);
         vue.redessinerCanvas();
       }
 }

<<<<<<< HEAD
    public  void  deleteFil(Fil f)
    {
        getFils().remove(f);
    }
=======
>>>>>>> 33bca25af9f317bc0b9f6aad3ec6a78cf6e187dc
    public  void deleteComposant(Composant c)
    {
        if(!getComposants().isEmpty()){
            getComposants().remove(c);
            
            vue.redessinerCanvas();
        }

    }
    public  Color getCouleurComp(Composant c)
    {
        return switch (c.evaluer()) {
            case FALSE -> Color.DARKGREEN;
            case TRUE -> Color.LIGHTGREEN;
            case ERROR -> Color.RED;
            default -> Color.BLUE;
        };
    }
    public  Circuit getCircuit()
    {
        return this.circuit;
    }
    public Color getCouleur(Fil fil) {
        return switch (fil.getSignal()) {
            case FALSE -> Color.DARKGREEN;
            case TRUE -> Color.LIGHTGREEN;
            case ERROR -> Color.RED;
            default -> Color.BLUE;
        };
    }

<<<<<<< HEAD
}
=======
    public void deleteFil(Fil f) {
        if (!getFils().isEmpty()) {
            getFils().remove(f);
            vue.getFilsansDest().remove(f);
            f.getSource().clear();
            f.getDestination().clear();
            vue.redessinerCanvas();
        }
    }
}
>>>>>>> 33bca25af9f317bc0b9f6aad3ec6a78cf6e187dc
