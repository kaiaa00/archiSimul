package Fich;
import circuit.*;
import Rec.*;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.util.*;

@JsonDeserialize
/**
 *
 */
public class ComposantAvecTableVerite extends Composant {
    // @JsonDeserialize(keyUsing = DeserialiserCleEnQuBool.class) // Spécifie le désérialiseur pour les clés
    /**
     *
     */
    private Map<List<QuBool>, QuBool> tableDeVerite;
    @JsonIgnore
    private List<Fil> filsEntree;
    int nbrfils;

    /**
     *
     * @param nom
     * @param x
     * @param y
     * @param truthTableEntries
     */
    @JsonCreator
    public ComposantAvecTableVerite(
            @JsonProperty("nom") String nom,
            @JsonProperty("x") double x,
            @JsonProperty("y") double y,
            @JsonProperty("table de verité") Map<String, String> truthTableEntries
    ) {
        super(nom, x, y);
        this.tableDeVerite = new HashMap<>();

        for (Map.Entry<String, String> entry : truthTableEntries.entrySet()) {
            List<QuBool> key = convertirCle(entry.getKey());
            QuBool value = convertirValeur(entry.getValue());
            this.tableDeVerite.put(key, value);

        }
        this.filsEntree = new ArrayList<>();
        for (int i = 0; i < nbrfils; i++) {
            this.filsEntree.add(new Fil());  // Crée un nouvel objet Fil pour chaque entrée
        }

    }


    /**
     *
     * @param key
     * @return
     */
    // Méthode pour convertir une clé sous forme de String "[FALSE, FALSE]" en List<QuBool>
    private List<QuBool> convertirCle(String key) {
        key = key.replaceAll("[\\[\\]]", "");
        String[] parts = key.split(", ");
        nbrfils=parts.length;
        List<QuBool> result = new ArrayList<>();
        for (String part : parts) {
            result.add(convertirValeur(part.trim()));
        }

        return result;
    }

    /**
     *
     * @param value
     * @return
     */
    private QuBool convertirValeur(String value) {
        switch (value.toUpperCase()) {
            case "TRUE": return QuBool.TRUE;
            case "FALSE": return QuBool.FALSE;
            default: return QuBool.ERROR;
        }
    }

    /**
     *
     * @return
     */
    public Map<List<QuBool>, QuBool> getTableDeVerite() {
        return tableDeVerite;
    }

    /**
     *
     * @return
     */
    public List<Fil> getFilsEntree() {
        return filsEntree;
    }

    /**
     *
     * @return
     */
    public List<QuBool> obtenirEntreeActuelle() {
        List<QuBool> valeursEntree = new ArrayList<>();
        for (Fil fil : filsEntree) {
            valeursEntree.add(fil.getSignal());
        }
        return valeursEntree;
    }

    /**
     *
     * @return
     */
    @Override
    public QuBool evaluer() {
        List<QuBool> entreeActuelle = obtenirEntreeActuelle();
        return tableDeVerite.getOrDefault(entreeActuelle, QuBool.ERROR); // Récupérer la valeur de la table de vérité

    }
    public String afficher() {
        StringBuilder sb = new StringBuilder();

        sb.append("Nom : ").append(super.getNom()).append("\n");
        sb.append("Position : (").append(super.getX()).append(", ").append(super.getY()).append(")\n");
        sb.append("Table de Vérité :\n");

        // Parcourir la table de vérité
        for (Map.Entry<List<QuBool>, QuBool> entry : tableDeVerite.entrySet()) {
            sb.append("Entrée : ").append(entry.getKey()).append("  Sortie : ").append(entry.getValue()).append("\n");
        }

        return sb.toString();
    }

}
