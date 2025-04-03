package circuit;
import java.util.*;

import java.io.Serializable;

/**
 *
 */
public class Circuit implements Serializable {
    private ArrayList<Composant> composants;
    private ArrayList<Fil> fils;
    private static final int MAX_ITERATIONS=100;


    /**
     *
     */
    public Circuit() {
        composants = new ArrayList<>();
        fils = new ArrayList<>();
    }

    /**
     *
     * @param composant
     */
    public void ajouterComposant (Composant composant) {
        composants.add(composant);
    }

    /**
     *
     * @param fil
     */
    public void ajouterFil(Fil fil) {
        fils.add(fil);
    }

    /**
     *
     * @param composants
     */
    public void setComposants(ArrayList<Composant> composants) {
        this.composants = composants;
    }

    /**
     *
     * @param fils
     */
    public void setFils(ArrayList<Fil> fils) {
        this.fils = fils;
    }

    /**
     *
     * @return
     */
    public ArrayList<Composant> getComposants(){
        return composants;
    }

    /**
     *
     * @return
     */
    public ArrayList<Fil> getFils(){
        return fils;
    }

    /**
     *
     */
    public void  simuler() {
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
                    }
                    //sinon valeurmax=nothing

                }
                //Comparer la valeur v de f au sup v' de tous les valeurs de sorties possibles
                if(v!=valeurmax){
                    f.setSignal(valeurmax);

                    b=false; //le circuit n'est pour le moment pas stable
                }
            }
            if(b==true){
                return;
            }
            i++;
        }
        //on a fini MAX itérations et les fils changent toujours de valeur donc le circuit est instable
        throw new IllegalStateException("On a fini MAX_ITERATIONS : le circuit est instable");
    }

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
