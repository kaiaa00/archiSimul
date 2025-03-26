package circuit;
import java.util.*;

import java.io.Serializable;


public class Sortie extends Composant implements Serializable{
    private Fil entree;
    
    public Sortie(String nom, double x, double y, Fil entree) {
        super(nom, x, y);
        if (entree == null) {
        throw new NullPointerException("Le fil d'entrée ne peut pas être null");
        }
        this.entree=entree;
        
    }

    public void setEntree(Fil entree) {
        this.entree = entree;
    }

    public Fil getEntree()
    {
        return  this.entree;
    }


    @Override
    public QuBool evaluer() {
        return entree.getSignal();
    }
}