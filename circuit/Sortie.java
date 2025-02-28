package circuit;
import java.util.*;


public class Sortie extends Composant {
    private Fil entree
    
    public Constante(String nom, double x, double y, Fil entree) {
        if (entree == null) {
        throw new NullPointerException("Le fil d'entrée ne peut pas être null");
        }
        super(nom, x, y);
        this.entree=entree;
        
    }

    
    public QuBool evaluer() {
        return entree.getSignal();
    }
}