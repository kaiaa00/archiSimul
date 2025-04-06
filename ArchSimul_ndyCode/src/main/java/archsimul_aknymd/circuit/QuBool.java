package circuit;

/**
 * L'énumération "QuBool"représente les différentes valeurs
 * possibles pour un signal dans le contexte de ce mini logiciel
 *
 * Les valeurs possibles sont :
 *
 *   -TRUE : Représente une valeur vraie.
 *   -FALSE : Représente une valeur fausse.
 *   -ERROR : Indique une erreur.
 *   -NOTHING : Indique l'absence de valeur ( un état neutre).
 */
public enum QuBool {
    TRUE, FALSE, ERROR, NOTHING,
}
