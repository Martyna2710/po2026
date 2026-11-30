package symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {
    @Test
    public void testPierwszy(){
        Pozycja poz = new Pozycja(0.0, 0.0); //pozycja startowa
        Pozycja cel = new Pozycja (3.0, 4.0); //cel
        poz.przemiesc(0.1, 10.0, cel); //oblicza dlugosc jednego kroku, tutaj 1
        assertEquals(0.6, poz.x, 0.001); //delta to tolerancja bledu-potrzebna przy porownywaniu liczb zmmiennoprzecinkowych
        assertEquals(0.8, poz.y, 0.001);
    }

}