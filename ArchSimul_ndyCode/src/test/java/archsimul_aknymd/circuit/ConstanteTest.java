package circuit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ConstanteTest {

    private Fil fil;
    private Constante constante;

    @BeforeEach
    public void setUp() {
        fil = new Fil();
        constante = new Constante("ConstanteTest", 1.0, 2.0, true, fil);
    }

    @Test
    public void testConstructeurValide() {
        assertEquals("ConstanteTest", constante.getNom());
        assertEquals(1.0, constante.getX());
        assertEquals(2.0, constante.getY());
        assertSame(fil, constante.getSortie());
        assertEquals(QuBool.TRUE, constante.evaluer());
    }

    @Test
    public void testEvaluer() {
        constante.evaluer();
        assertEquals(QuBool.TRUE, fil.getSignal());
    }

    @Test
    public void testEvaluerFalse() {
        Constante constanteFalse = new Constante("ConstanteTestFalse", 1.0, 2.0, false, fil);
        constanteFalse.evaluer();
        assertEquals(QuBool.FALSE, fil.getSignal());
    }
}
