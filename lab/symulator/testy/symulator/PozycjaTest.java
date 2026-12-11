package symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void testPrzemiescWStroneCelu() {
        Pozycja poz = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(3.0, 4.0);
        poz.przemiesc(0.1, 10.0, cel);
        assertEquals(0.6, poz.getX(), 0.001);
        assertEquals(0.8, poz.getY(), 0.001);
    }

    @Test
    public void testPrzemiescZatrzymujeSieWCelu() {
        Pozycja poz = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(3.0, 4.0);
        poz.przemiesc(1.0, 10.0, cel);
        assertEquals(3.0, poz.getX(), 0.001);
        assertEquals(4.0, poz.getY(), 0.001);
    }

    @Test
    public void testAktualizujPozycje() {
        Pozycja poz = new Pozycja(1.5, 2.0);
        poz.aktualizujPozycje(2.5, -0.5);
        assertEquals(4.0, poz.getX(), 0.001);
        assertEquals(1.5, poz.getY(), 0.001);
    }
}
