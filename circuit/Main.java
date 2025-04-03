package circuit;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


public class Main {
    public static List<Fil> chercherchemin(Circuit circuit, Composant depart, Composant arrivee) {
        if (circuit == null || depart == null || arrivee == null) {
            throw new IllegalArgumentException("Les paramètres ne peuvent pas être null");
        }
        
        if (!circuit.getComposants().contains(depart) || !circuit.getComposants().contains(arrivee)) {
            throw new IllegalArgumentException("Les composants doivent appartenir au circuit");
        }

        // Initialisation des structures
        Queue<List<Fil>> file = new LinkedList<>(); 
        List<Composant> visites = new ArrayList<>(); // Liste des composants visités
        
        List<Fil> cheminInitial = new ArrayList<>();
        file.add(cheminInitial);
        visites.add(depart);

        while (!file.isEmpty()) {
           
            List<Fil> cheminActuel = file.poll();
            Composant dernierComposant = depart;
            if (!cheminActuel.isEmpty()) {
                Fil dernierFil = cheminActuel.get(cheminActuel.size() - 1);
                dernierComposant = dernierFil.getDestination().get(0); 
            }
            
            if (dernierComposant.equals(arrivee)) {
                return cheminActuel;
            }
            
            for (Fil fil : circuit.getFils()) {
                if (fil.getSource().contains(dernierComposant)) {
                    Composant composantSuivant = fil.getDestination().get(0); 
                    
                    if (visites.contains(composantSuivant)) {
                        continue;
                    }
                    
                    visites.add(composantSuivant);
                    
                    List<Fil> nouveauChemin = new ArrayList<>(cheminActuel);
                    nouveauChemin.add(fil);
                    
                    file.add(nouveauChemin);
                    }
            }
        }
        
        // Aucun chemin trouvé
        return null;
    }
}