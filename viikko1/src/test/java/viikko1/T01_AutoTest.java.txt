package viikko1;

/**
 * Tehtävä 1: Auto (T1)
 * Testejä: 4 kpl — Piste: 1p jos vähintään 3/4 testiä menee läpi
 *
 * Näin ajat testit IntelliJ IDEA:ssa:
 * 1. Klikkaa tätä tiedostoa hiiren oikealla painikkeella
 * 2. Valitse "Run 'T01_AutoTest'"
 * 3. Vihreä = testi meni läpi, punainen = testi ei mennyt läpi
 */

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("T1: Auto-luokan kentät ja konstruktori")
public class T01_AutoTest {

    @Test
    @DisplayName("Konstruktori asettaa merkin oikein")
    void konstruktoriAsettaaMerkinOikein() {
        Auto auto = new Auto("Toyota", "Corolla", 2020);
        assertEquals("Toyota", auto.merkki, "Auton merkin pitäisi olla 'Toyota'");
    }

    @Test
    @DisplayName("Konstruktori asettaa mallin oikein")
    void konstruktoriAsettaaMallinOikein() {
        Auto auto = new Auto("Volkswagen", "Golf", 2019);
        assertEquals("Golf", auto.malli, "Auton mallin pitäisi olla 'Golf'");
    }

    @Test
    @DisplayName("Konstruktori asettaa vuosimallin oikein")
    void konstruktoriAsettaaVuosimallinOikein() {
        Auto auto = new Auto("Ford", "Focus", 2021);
        assertEquals(2021, auto.vuosimalli, "Auton vuosimallin pitäisi olla 2021");
    }

    @Test
    @DisplayName("Kenttien arvoja voi muuttaa suoraan")
    void kenttienArvojaVoiMuuttaaSuoraan() {
        Auto auto = new Auto("Toyota", "Corolla", 2020);
        auto.merkki = "Honda";
        auto.malli = "Civic";
        auto.vuosimalli = 2022;

        assertEquals("Honda", auto.merkki, "Merkin pitäisi olla muuttunut arvoon 'Honda'");
        assertEquals("Civic", auto.malli, "Mallin pitäisi olla muuttunut arvoon 'Civic'");
        assertEquals(2022, auto.vuosimalli, "Vuosimallin pitäisi olla muuttunut arvoon 2022");
    }
}
