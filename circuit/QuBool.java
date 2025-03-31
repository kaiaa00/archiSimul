package circuit;

/**
 * Représente les états logiques d'un Fil.
 * - Deux états booléens classiques (TRUE/FALSE). * Un état d'erreur (ERROR). * Un état neutre/inactif (NOTHING)
 * @invariant Les seules valeurs possibles sont : TRUE, FALSE, ERROR, NOTHING
 */


public enum QuBool {
    TRUE, FALSE, ERROR, NOTHING,
}