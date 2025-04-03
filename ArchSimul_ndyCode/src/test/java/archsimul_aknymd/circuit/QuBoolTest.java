package circuit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class QuBoolTest {

    @Test
    public void testQuBoolValues() {
        // Vérifie que toutes les valeurs de l'énumération sont présentes
        QuBool[] expectedValues = {QuBool.TRUE, QuBool.FALSE, QuBool.ERROR, QuBool.NOTHING};
        QuBool[] actualValues = QuBool.values();

        assertArrayEquals(expectedValues, actualValues, "Les valeurs de l'énumération QuBool ne correspondent pas.");
    }

    @Test
    public void testQuBoolValueOf() {
        // Vérifie que la méthode valueOf fonctionne correctement pour chaque valeur
        assertEquals(QuBool.TRUE, QuBool.valueOf("TRUE"));
        assertEquals(QuBool.FALSE, QuBool.valueOf("FALSE"));
        assertEquals(QuBool.ERROR, QuBool.valueOf("ERROR"));
        assertEquals(QuBool.NOTHING, QuBool.valueOf("NOTHING"));
    }

    @Test
    public void testQuBoolToString() {
        // Vérifie que la méthode toString fonctionne correctement pour chaque valeur
        assertEquals("TRUE", QuBool.TRUE.toString());
        assertEquals("FALSE", QuBool.FALSE.toString());
        assertEquals("ERROR", QuBool.ERROR.toString());
        assertEquals("NOTHING", QuBool.NOTHING.toString());
    }
}
