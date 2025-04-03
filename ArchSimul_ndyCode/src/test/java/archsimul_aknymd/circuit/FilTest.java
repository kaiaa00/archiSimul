package circuit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;

public class FilTest {
/*
    private Fil fil;
    private Composant composant1;
    private Composant composant2;

    @BeforeEach
    public void setUp() {
        fil = new Fil();
        composant1 = new Composant();
        composant2 = new Composant();
    }

    @Test
    public void testAjouterSource() {
        fil.ajouterSource(composant1);
        List<Composant> sources = fil.getSource();
        assertEquals(1, sources.size());
        assertTrue(sources.contains(composant1));
    }

    @Test
    public void testAjouterDestination() {
        fil.ajouterDestination(composant2);
        List<Composant> destinations = fil.getDestination();
        assertEquals(1, destinations.size());
        assertTrue(destinations.contains(composant2));
    }
*/
private Fil fil;
    private PorteNON porteNON1;
    private PorteNON porteNON2;

    @BeforeEach
    public void setUp() {
        fil = new Fil();
        porteNON1 = new PorteNON("PorteNON1", 1.0, 2.0, fil);
        porteNON2 = new PorteNON("PorteNON2", 3.0, 4.0, fil);
    }

    @Test
    public void testAjouterSource() {
        fil.ajouterSource(porteNON1);
        List<Composant> sources = fil.getSource();
        assertEquals(1, sources.size());
        assertTrue(sources.contains(porteNON1));
    }

    @Test
    public void testAjouterDestination() {
        fil.ajouterDestination(porteNON2);
        List<Composant> destinations = fil.getDestination();
        assertEquals(1, destinations.size());
        assertTrue(destinations.contains(porteNON2));
    }

    @Test
    public void testSetEntreeIndex() {
        fil.setEntreeIndex(5);
        assertEquals(5, fil.getEntreeIndex());
    }

    @Test
    public void testSetSortieIndex() {
        fil.setSortieIndex(10);
        assertEquals(10, fil.getSortieIndex());
    }

    @Test
    public void testSetSignal() {
        for (QuBool signal : QuBool.values()) {
            fil.setSignal(signal);
            assertEquals(signal, fil.getSignal());
        }
    }

    @Test
    public void testDefaultValues() {
        assertEquals(QuBool.NOTHING, fil.getSignal());
        assertEquals(-1, fil.getEntreeIndex());
        assertEquals(-1, fil.getSortieIndex());
        assertNotNull(fil.getSource());
        assertNotNull(fil.getDestination());
    }
}
