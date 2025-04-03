package circuit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PorteOUTest {

    private Fil fil1;
    private Fil fil2;
    private PorteOU porteOU;

    @BeforeEach
    public void setUp() {
        fil1 = new Fil();
        fil2 = new Fil();
        porteOU = new PorteOU("PorteOUTest", 1.0, 2.0, fil1, fil2);
    }

    @Test
    public void testConstructeurValide() {
        assertEquals("PorteOUTest", porteOU.getNom());
        assertEquals(1.0, porteOU.getX());
        assertEquals(2.0, porteOU.getY());
        assertSame(fil1, porteOU.getEntree1());
        assertSame(fil2, porteOU.getEntree2());
    }

    @Test
    public void testConstructeurEntreeNull() {
        assertThrows(NullPointerException.class, () -> {
            new PorteOU("PorteOUTest", 1.0, 2.0, null, fil2);
        });

        assertThrows(NullPointerException.class, () -> {
            new PorteOU("PorteOUTest", 1.0, 2.0, fil1, null);
        });
    }

    @Test
    public void testEvaluerSignalTrue() {
        fil1.setSignal(QuBool.TRUE);
        fil2.setSignal(QuBool.FALSE);
        assertEquals(QuBool.TRUE, porteOU.evaluer());
    }

    @Test
    public void testEvaluerSignalFalse() {
        fil1.setSignal(QuBool.FALSE);
        fil2.setSignal(QuBool.FALSE);
        assertEquals(QuBool.FALSE, porteOU.evaluer());
    }

    @Test
    public void testEvaluerSignalError() {
        fil1.setSignal(QuBool.ERROR);
        fil2.setSignal(QuBool.TRUE);
        assertEquals(QuBool.ERROR, porteOU.evaluer());
    }

    @Test
    public void testEvaluerSignalNothing() {
        fil1.setSignal(QuBool.NOTHING);
        fil2.setSignal(QuBool.NOTHING);
        assertEquals(QuBool.NOTHING, porteOU.evaluer());
    }
}
