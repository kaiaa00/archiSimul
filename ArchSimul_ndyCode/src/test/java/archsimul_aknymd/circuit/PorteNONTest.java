package circuit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PorteNONTest {

    private Fil fil;
    private PorteNON porteNON;

    @BeforeEach
    public void setUp() {
        fil = new Fil();
        porteNON = new PorteNON("PorteNONTest", 1.0, 2.0, fil);
    }

    @Test
    public void testConstructeurValide() {
        assertEquals("PorteNONTest", porteNON.getNom());
        assertEquals(1.0, porteNON.getX());
        assertEquals(2.0, porteNON.getY());
        assertSame(fil, porteNON.getEntree());
    }

    @Test
    public void testConstructeurEntreeNull() {
        assertThrows(NullPointerException.class, () -> {
            new PorteNON("PorteNONTest", 1.0, 2.0, null);
        });
    }

    @Test
    public void testEvaluerSignalTrue() {
        fil.setSignal(QuBool.TRUE);
        assertEquals(QuBool.FALSE, porteNON.evaluer());
    }

    @Test
    public void testEvaluerSignalFalse() {
        fil.setSignal(QuBool.FALSE);
        assertEquals(QuBool.TRUE, porteNON.evaluer());
    }

    @Test
    public void testEvaluerSignalError() {
        fil.setSignal(QuBool.ERROR);
        assertEquals(QuBool.ERROR, porteNON.evaluer());
    }

    @Test
    public void testEvaluerSignalNothing() {
        fil.setSignal(QuBool.NOTHING);
        assertEquals(QuBool.ERROR, porteNON.evaluer());
    }
}
