package Fich;
import circuit.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;

public class ComposantAvecTableVeriteTest {

    private ComposantAvecTableVerite composant;

    @BeforeEach
    public void setUp() {
        Map<String, String> tabledeVerite = new HashMap<>();
        tabledeVerite.put("[FALSE, FALSE]", "TRUE");
        tabledeVerite.put("[FALSE, TRUE]", "FALSE");
        tabledeVerite.put("[TRUE, FALSE]", "FALSE");
        tabledeVerite.put("[TRUE, TRUE]", "TRUE");

        composant = new ComposantAvecTableVerite("Composant1", 0, 0, tabledeVerite);
    }

    @Test
    public void testConstructeur() {
        assertNotNull(composant);
        assertEquals("Composant1", composant.getNom());
        assertEquals(0, composant.getX());
        assertEquals(0, composant.getY());
        assertEquals(2, composant.getFilsEntree().size());
    }

    @Test
    public void testConvertirCle() {
        List<QuBool> key = composant.convertirCle("[FALSE, TRUE]");
        assertEquals(2, key.size());
        assertEquals(QuBool.FALSE, key.get(0));
        assertEquals(QuBool.TRUE, key.get(1));
    }

    @Test
    public void testConvertirValeur() {
        assertEquals(QuBool.TRUE, composant.convertirValeur("TRUE"));
        assertEquals(QuBool.FALSE, composant.convertirValeur("FALSE"));
        assertEquals(QuBool.ERROR, composant.convertirValeur("ERR"));
    }

    @Test
    public void testEvaluer() {
        // Mock des signaux d'entrée
        composant.getFilsEntree().get(0).setSignal(QuBool.FALSE);
        composant.getFilsEntree().get(1).setSignal(QuBool.TRUE);

        assertEquals(QuBool.FALSE, composant.evaluer());
    }


}
