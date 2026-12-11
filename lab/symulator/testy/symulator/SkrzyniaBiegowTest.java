package symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {

    @Test
    public void testZwiekszBiegDoMaksimum() {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0, 5);
        skrzynia.getSprzeglo().wcisnij();

        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getPrzelozenie());

        for (int i = 0; i < 10; i++) {
            skrzynia.zwiekszBieg();
        }
        assertEquals(5, skrzynia.getPrzelozenie());
    }

    @Test
    public void testZmniejszBiegDoZera() {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(2, 5);
        skrzynia.getSprzeglo().wcisnij();

        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getPrzelozenie());

        // Próba zejścia poniżej biegu jałowego (0)
        skrzynia.zmniejszBieg();
        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getPrzelozenie());
    }

    @Test
    public void testBiegJalowyZerujeBieg() {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(4, 6);

        skrzynia.biegJalowy();
        assertEquals(0, skrzynia.getPrzelozenie());
    }

    @Test(expected = IllegalStateException.class)
    public void testZwiekszBiegBezSprzeglaRzucaWyjatek() {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0, 5);
        skrzynia.zwiekszBieg();
    }

    @Test(expected = IllegalStateException.class)
    public void testZmniejszBiegBezSprzeglaRzucaWyjatek() {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(2, 5);
        skrzynia.zmniejszBieg();
    }
}
