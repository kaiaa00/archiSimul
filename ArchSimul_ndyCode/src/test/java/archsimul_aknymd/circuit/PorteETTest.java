package circuit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PorteETTest {

    private Fil fil1;
    private Fil fil2;
    private PorteET porteET;

    @BeforeEach
    public void setUp() {
        fil1 = new Fil();
        fil2 = new Fil();
        porteET = new PorteET("PorteETTest", 1.0, 2.0, fil1, fil2);
    }

    @Test
    public void testConstructeurValide() {
        assertEquals("PorteETTest", porteET.getNom());
        assertEquals(1.0, porteET.getX());
        assertEquals(2.0, porteET.getY());
        assertSame(fil1, porteET.getEntree1());
        assertSame(fil2, porteET.getEntree2());
    }

    @Test
    public void testConstructeurEntreeNull() {
        assertThrows(NullPointerException.class, () -> {
            new PorteET("PorteETTest", 1.0, 2.0, null, fil2);
        });

        assertThrows(NullPointerException.class, () -> {
            new PorteET("PorteETTest", 1.0, 2.0, fil1, null);
        });
    }

    @Test
    public void testEvaluerSignalTrue() {
        fil1.setSignal(QuBool.TRUE);
        fil2.setSignal(QuBool.TRUE);
        assertEquals(QuBool.TRUE, porteET.evaluer());
    }

    @Test
    public void testEvaluerSignalFalse() {
        fil1.setSignal(QuBool.FALSE);
        fil2.setSignal(QuBool.TRUE);
        assertEquals(QuBool.FALSE, porteET.evaluer());
    }

    @Test
    public void testEvaluerSignalError() {
        fil1.setSignal(QuBool.ERROR);
        fil2.setSignal(QuBool.TRUE);
        assertEquals(QuBool.ERROR, porteET.evaluer());
    }

    @Test
    public void testEvaluerSignalNothing() {
        fil1.setSignal(QuBool.NOTHING);
        fil2.setSignal(QuBool.TRUE);
        assertEquals(QuBool.ERROR, porteET.evaluer());
    }
}
