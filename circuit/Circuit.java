package circuit;
import java.util.*;

/**
 * Représente un circuit composé de composants interconnectés par des fils.
 * Gère la simulation de la propagation des signaux logiques à travers le circuit.
 *  @invariant composants != null
 *  @invariant fils != null
 *  @invariant MAX_ITERATIONS > 0
 *
 */
public class Circuit {
    private ArrayList<Composant> composants;
    private ArrayList<Fil> fils;
    private static final int MAX_ITERATIONS=100;
    /**
     * Construit un circuit sans composants ni fils.
     * @ensures  getComposants().isEmpty()
     * @ensures  getFils().isEmpty()
     */


    public Circuit() {
        composants = new ArrayList<>();
        fils = new ArrayList<>();
    }

    /**
     * Ajoute un composant au circuit
     * @param composant Composant à ajouter
     * @requires  composant != null
     * @ensures   getComposants().contains (composant)
     */
    public void ajouterComposant(Composant composant) {
        composants.add(composant);
    }
    /**
     * Ajoute un Fil au circuit
     * @param fil fil à ajouter
     * @requires  fil != null
     * @ensures   getFils().contains (fil)
     */
    public void ajouterFil(Fil fil) {
        fils.add(fil);
    }
   /**
    * @return La liste modifiable des composants du circuit
    */
    public ArrayList<Composant> getComposants(){
        return composants;
    }
    /**
     * @return La liste modifiable des fils du circuit
     */
    public ArrayList<Fil> getFils(){
        return fils;
    }

    /**
     * Définit la liste des composants circuit
     * @param composants   nouvelle liste des composants
     * @ensures getComposants()==composants
     */
    public void setComposants(ArrayList<Composant> composants) {
        this.composants = composants;
    }

    /**
     * Definit la liste des fils du circuit
     * @param fils  nouvelle liste des fils
     * @ensures  getFils()==fils
     */
    public void setFils(ArrayList<Fil> fils) {
        this.fils = fils;
    }
    /**
     * Exécute la simulation du circuit selon les règles suivantes :
     * 1. Initialise tous les fils à QuBool.NOTHING
     * 2. Propage les signaux des composants sources vers les fils
     * 3. Détecte les conflits de signaux (ERROR)
     * 4. Itère jusqu'à stabilisation ou jusqu'à MAX_ITERATIONS
     *
     * @requires !getComposants().isEmpty() || !getFils().isEmpty()
     * @ensures  Tous les fils ont atteint un état stable OU exception levée
     * @throws IllegalStateException si le circuit ne se stabilise pas après MAX_ITERATIONS
     */
    public void simuler() {
        boolean b;
        int i=0; //nb d'itérations


        //Initialiser tous les fils à I
        for(Fil f : fils){
            f.setSignal(QuBool.NOTHING); //On initialise les fils avant de simuler
        }

        while(i<MAX_ITERATIONS){
            b=true; //on suppose que le circuit est stable puis on commence à vérifier si elle le reste avant MAX_IT

            //On vérifie pour chaque fil du circuit
            for(Fil f : fils){
                QuBool vs; //valeur de sortie du composant lié au fil
                QuBool valeurmax=QuBool.NOTHING;
                QuBool v = f.getSignal();

                    for(Composant c : f.getSource()){ //On parcourt les composants sources du fil
                         vs=c.evaluer();   //on calcule la valeur de sortie de ce composant en particulier, lié au fil
                        if(vs==QuBool.ERROR){
                            valeurmax=QuBool.ERROR; //error emporte dans le sup avec n'importe quel QuBool nothing<0<err et nothing<1<err
                            break;
                        }
                        else if(vs==QuBool.TRUE && valeurmax!=QuBool.FALSE){  //ensuite true emporte le sup s'il n'est pas comparé à false
                            valeurmax=QuBool.TRUE;
                        }
                        else if(vs==QuBool.FALSE && valeurmax!=QuBool.TRUE){ // ensuite false emporte le sup s'il n'est pas comparé à true
                            valeurmax=QuBool.FALSE;
                        }
                        else if(valeurmax!=QuBool.NOTHING){
                            valeurmax=QuBool.ERROR;//true_false donne une erreur
                            break;
                        }
                     }
                    //Comparer la valeur v de f au sup v' de tous les valeurs de sorties possibles
                    if(v!=valeurmax){
                    f.setSignal(valeurmax);
                    b=false; //le circuit n'est pour le moment pas stable
                }
            }
            if(b){
                return;
            }
            i++;
        }
        //on a fini MAX itérations et les fils changent toujours de valeur donc le circuit est instable
        throw new IllegalStateException("On a fini MAX_ITERATIONS : le circuit est instable");
    }

    /**
     * Affiche l'état complet du circuit dans la console :
     * - Liste des composants avec leurs positions
     * - État détaillé de chaque fil
     * @ensures  Affiche une représentation textuelle sur System.out
     */
    public void afficher() {
        System.out.println("Composants du circuit :");
        for (Composant composant : composants) {
            System.out.printf("Composant: %s (x: %.2f, y: %.2f)%n", 
                          composant.getNom(), composant.getX(), composant.getY());
        }

        System.out.println("Fils du circuit :");
        for (Fil fil : fils) {
            fil.afficherFil();  // Appel de la méthode `afficherFil()` de la classe Fil
        }
    }
   
   
}