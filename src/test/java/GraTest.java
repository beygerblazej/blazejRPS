import org.example.Gra;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class GraTest {

    @Test
    public void testTablicaZnakow() {
        Gra g = new Gra("A Y");
        char[] wynik = g.pobierzZnaki();
        Assertions.assertArrayEquals(new char[]{'A','Y'}, wynik);
    }

    @Test
    public void testZamienNaPolski() {
        Gra g = new Gra("A Y");
        char znak = 'A';
        char wynikPL = g.naPolski(znak);
        Assertions.assertEquals('K', wynikPL);
    }

    @Test
    public void testTablicaZnakowPl() {
        Gra g = new Gra("A Y");
        char[] wynikPL = g.pobierzZnakiPL();
        Assertions.assertArrayEquals(new char[]{'K','P'}, wynikPL);
    }

    @Test
    public void testWynikRundy() {
        Gra g = new Gra("A Y");
        int wynik = g.wynikTury();
        Assertions.assertEquals(6, wynik);
    }

    @Test
    public void testWynikPojedynczejRundy() {
        Gra g = new Gra("A Y");
        Assertions.assertEquals(8, g.wynikJednejTury('A','Y'));
        Assertions.assertEquals(1, g.wynikJednejTury('B','X'));
        Assertions.assertEquals(6, g.wynikJednejTury('C','Z'));
    }

    @Test
    public void testWynikCalejGry() {
        Gra g = new Gra("A Y");
        List<String> wszystkieRundy = List.of("A Y","B X","C Z");
        Assertions.assertEquals(15, g.wynikCalosci(wszystkieRundy));
    }
}
