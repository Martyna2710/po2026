package symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SilnikTest {

    @Test
    public void testUruchomIZatrzymaj() {
        Silnik silnik = new Silnik(5000, 0);

        silnik.uruchom();
        assertEquals(800, silnik.getObroty());

        silnik.zatrzymaj();
        assertEquals(0, silnik.getObroty());
    }

    @Test
    public void testZwiekszObrotyDoMaksimum() {
        Silnik silnik = new Silnik(3000, 1000);

        silnik.zwiekszObroty(500);
        assertEquals(1500, silnik.getObroty());

        silnik.zwiekszObroty(5000);
        assertEquals(3000, silnik.getObroty());
    }

    @Test
    public void testZmniejszObrotyDoZera() {
        Silnik silnik = new Silnik(3000, 1000);

        silnik.zmniejszObroty(400);
        assertEquals(600, silnik.getObroty());

        silnik.zmniejszObroty(2000);
        assertEquals(0, silnik.getObroty());
    }
}
