package circuit;
import java.util.*;


/**
 * Represent la sortie du circuit, connectée à un fil d'entrée .
 * La valeur de la sortie correspond au signal propagé par le fil d'entrée.
 * @invariant  entree != null
 */
public class Sortie extends Composant {
    private Fil entree;

    /**
     *
     * @param nom identifiant de la sortie
     * @param x   coordonnée horizontale
     * @param y   coordonnée verticale
     * @param entree Fil connecté en entrée
     * @requires  entree!= null
     * @ensures  getEntree()==entree si le Fil d'entrée est null
     */
    public Sortie(String nom, double x, double y, Fil entree) {
        super(nom, x, y);
        if (entree == null) {
        throw new NullPointerException("Le fil d'entrée ne peut pas être null");
        }
        this.entree=entree;
        
    }

    /**
     *
     * @return le fil d'entrée
     */
  public Fil getEntree() {return entree;}
    /**
     * Évalue l'état de la sortie en propagant le signal du fil d'entrée.
     * @return signal QuBool actuel du fil
     * @pure
     */
    @Override
    public QuBool evaluer() {
        return entree.getSignal();
    }
}