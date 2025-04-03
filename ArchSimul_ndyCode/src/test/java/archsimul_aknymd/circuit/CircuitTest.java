package circuit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class CircuitTest {

    private Circuit circuit;
    private Fil fil1;
    private Fil fil2;
    private Constante constanteTrue;
    private Constante constanteFalse;
    private PorteET porteET;
    private PorteOU porteOU;

    @BeforeEach
    public void setUp() {
        circuit = new Circuit();
        fil1 = new Fil();
        fil2 = new Fil();
        constanteTrue = new Constante("ConstanteTrue", 1.0, 2.0, true, fil1);
        constanteFalse = new Constante("ConstanteFalse", 1.0, 2.0, false, fil2);
        porteET = new PorteET("PorteET", 3.0, 4.0, fil1, fil2);
        porteOU = new PorteOU("PorteOU", 5.0, 6.0, fil1, fil2);

        circuit.ajouterComposant(constanteTrue);
        circuit.ajouterComposant(constanteFalse);
        circuit.ajouterComposant(porteET);
        circuit.ajouterComposant(porteOU);
        circuit.ajouterFil(fil1);
        circuit.ajouterFil(fil2);
    }

    @Test
    public void testSimulerStable() {
        // Set up a stable circuit
        fil1.setSignal(QuBool.TRUE);
        fil2.setSignal(QuBool.FALSE);

        circuit.simuler();

        assertEquals(QuBool.FALSE, porteET.evaluer());
        assertEquals(QuBool.TRUE, porteOU.evaluer());
    }

    @Test
    public void testSimulerUnstable() {
        // Set up an unstable circuit
        fil1.setSignal(QuBool.NOTHING);
        fil2.setSignal(QuBool.NOTHING);

        assertThrows(IllegalStateException.class, () -> {
            circuit.simuler();
        });
    }

    @Test
    public void testSimulerError() {
        // Set up a circuit with an error signal
        fil1.setSignal(QuBool.ERROR);
        fil2.setSignal(QuBool.TRUE);

        circuit.simuler();

        assertEquals(QuBool.ERROR, porteET.evaluer());
        assertEquals(QuBool.ERROR, porteOU.evaluer());
    }

    @Test
    public void testAjouterComposant() {
        PorteNON porteNON = new PorteNON("PorteNON", 7.0, 8.0, fil1);
        circuit.ajouterComposant(porteNON);
        assertTrue(circuit.getComposants().contains(porteNON));
    }

    @Test
    public void testAjouterFil() {
        Fil fil3 = new Fil();
        circuit.ajouterFil(fil3);
        assertTrue(circuit.getFils().contains(fil3));
    }
}
