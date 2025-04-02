package circuit;
import Fich.*;
import circuit.*;
import java.io.IOException;


public class Main{

    public static void main(String[] args){
        if(args.length==0){
            System.out.println("Veuillez indiquer le circuit dont vous voulez savoir la valeur de sortie");
        }
        SauvegardeSession session = new SauvegardeSession();

        try{
            Circuit circuit_selectionne = (Circuit) session.open(args[0]);
            for(Composant c : circuit_selectionne.getComposants()){
                if(c instanceof Sortie){
                    System.out.println("Résultat du circuit :"+c.evaluer());
                }
                else{
                    System.out.println("Le circuit n'a pas de valeur de sortie");
                }
            }
        }
        catch(Exception e){
            System.out.println(e); //Affiche les détails de l'erreur
        }

    }
}