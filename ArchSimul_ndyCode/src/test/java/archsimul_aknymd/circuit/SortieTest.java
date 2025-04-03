package circuit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SortieTest {

    private Fil fil;
    private Sortie sortie;

    @BeforeEach
    public void setUp() {
        fil = new Fil();
        sortie = new Sortie("SortieTest", 1.0, 2.0, fil);
    }

    @Test
    public void testConstructeurValide() {
        assertEquals("SortieTest", sortie.getNom());
        assertEquals(1.0, sortie.getX());
        assertEquals(2.0, sortie.getY());
        assertSame(fil, sortie.getEntree());
    }

    @Test
    public void testConstructeurEntreeNull() {
        assertThrows(NullPointerException.class, () -> {
            new Sortie("SortieTest", 1.0, 2.0, null);
        });
    }

    @Test
    public void testEvaluer() {
        fil.setSignal(QuBool.TRUE);
        assertEquals(QuBool.TRUE, sortie.evaluer());
    }

    @Test
    public void testSetEntree() {
        Fil newFil = new Fil();
        sortie.setEntree(newFil);
        assertSame(newFil, sortie.getEntree());
    }
}
