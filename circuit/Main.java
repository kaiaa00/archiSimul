package circuit;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


public class Main {
    public static List<Fil> chercherchemin(Circuit circuit, Composant depart, Composant arrivee) {
        // Vérification des préconditions
        if (circuit == null || depart == null || arrivee == null) {
            throw new IllegalArgumentException("Les paramètres ne peuvent pas être null");
        }
        
        if (!circuit.getComposants().contains(depart) || !circuit.getComposants().contains(arrivee)) {
            throw new IllegalArgumentException("Les composants doivent appartenir au circuit");
        }

        // Initialisation des structures
        Queue<List<Fil>> file = new LinkedList<>(); 
        List<Composant> visites = new ArrayList<>(); // Liste des composants visités
        
        // Création du chemin initial avec le composant de départ
        List<Fil> cheminInitial = new ArrayList<>();
        file.add(cheminInitial);
        visites.add(depart);

        while (!file.isEmpty()) {
            // 1. Défiler le chemin actuel
            List<Fil> cheminActuel = file.poll();
            // 2. Trouver le dernier composant du chemin
            Composant dernierComposant = depart;
            if (!cheminActuel.isEmpty()) {
                Fil dernierFil = cheminActuel.get(cheminActuel.size() - 1);
                dernierComposant = dernierFil.getDestination().get(0); 
            }
            
            // 3. Si on a atteint la destination, retourner le chemin
            if (dernierComposant.equals(arrivee)) {
                return cheminActuel;
            }
            
            // 4. Explorer tous les fils sortants du dernier composant
            for (Fil fil : circuit.getFils()) {
                if (fil.getSource().contains(dernierComposant)) {
                    Composant composantSuivant = fil.getDestination().get(0); 
                    
                    // 5. Si déjà visité, on continue
                    if (visites.contains(composantSuivant)) {
                        continue;
                    }
                    
                    // 6. Marquer comme visité
                    visites.add(composantSuivant);
                    
                    // 7. Créer une copie du chemin actuel et ajouter le nouveau fil
                    List<Fil> nouveauChemin = new ArrayList<>(cheminActuel);
                    nouveauChemin.add(fil);
                    
                    // 8. Enfiler le nouveau chemin
                    file.add(nouveauChemin);
                    }
            }
        }
        
        // Aucun chemin trouvé
        return null;
    }
}