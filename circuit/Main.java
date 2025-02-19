package circuit;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Main {

    // Méthode pour effectuer un parcours en largeur sur une matrice donnée
    public static List<int[]> parcoursEnLargeur(boolean[][] matrice, int departX, int departY, int arriveeX, int arriveeY) {
        int n = matrice.length;

        // Initialiser les structures
        Queue<List<int[]>> file = new LinkedList<>();
        boolean[][] visites = new boolean[n][n];
        List<int[]> cheminInitial = new ArrayList<>();
        cheminInitial.add(new int[]{departX, departY});
        file.add(cheminInitial);
        visites[departX][departY] = true;

        // Traiter la file
        while (!file.isEmpty()) {
            // 1. Défile (deque) le chemin actuel
            List<int[]> cheminActuel = file.poll();

            // 2. Regarder la tête du chemin actuel
            int[] coordActuelles = cheminActuel.get(cheminActuel.size() - 1);
            int x = coordActuelles[0];
            int y = coordActuelles[1];

            // 3. Vérifier si les coordonnées cibles ont été atteintes
            if (x == arriveeX && y == arriveeY) {
                return cheminActuel; // Retourner le chemin si trouvé
            }

            // 4. Explorer les directions adjacentes
            for (int[] direction : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                int nouveauX = x + direction[0];
                int nouveauY = y + direction[1];

                // Vérifier les limites et l'état de la cellule
                if (nouveauX >= 0 && nouveauX < n && nouveauY >= 0 && nouveauY < n
                        && matrice[nouveauX][nouveauY] && !visites[nouveauX][nouveauY]) {

                    // Ajouter le nouveau chemin à la file
                    List<int[]> nouveauChemin = new ArrayList<>(cheminActuel);
                    nouveauChemin.add(new int[]{nouveauX, nouveauY});
                    file.add(nouveauChemin);

                    // Marquer comme visité
                    visites[nouveauX][nouveauY] = true;
                }
            }
        }

        // Retourner null si aucun chemin n'est trouvé
        return null;
    }
    }
