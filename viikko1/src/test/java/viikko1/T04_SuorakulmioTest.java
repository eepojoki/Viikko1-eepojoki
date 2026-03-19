package viikko1;

/**
 * Tehtävä 4: Suorakulmio (T4)
 * Testejä: 5 kpl — Piste: 1p jos vähintään 4/5 testiä menee läpi
 *
 * Näin ajat testit IntelliJ IDEA:ssa:
 * 1. Klikkaa tätä tiedostoa hiiren oikealla painikkeella
 * 2. Valitse "Run 'T04_SuorakulmioTest'"
 * 3. Vihreä = testi meni läpi, punainen = testi ei mennyt läpi
 */

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("T4: Suorakulmio-luokka")
public class T04_SuorakulmioTest {

    @Test
    @DisplayName("Konstruktori asettaa leveyden ja korkeuden oikein")
    void konstruktoriAsettaaKentatOikein() {
        Suorakulmio s = new Suorakulmio(5.0, 3.0);

        assertEquals(5.0, s.leveys, 0.001, "Leveyden pitäisi olla 5.0");
        assertEquals(3.0, s.korkeus, 0.001, "Korkeuden pitäisi olla 3.0");
    }

    @Test
    @DisplayName("pintaAla() laskee pinta-alan oikein")
    void pintaAlaLaskeeOikein() {
        Suorakulmio s = new Suorakulmio(5.0, 3.0);
        assertEquals(15.0, s.pintaAla(), 0.001, "Pinta-alan pitäisi olla 15.0 (5.0 * 3.0)");
    }

    @Test
    @DisplayName("piiri() laskee piirin oikein")
    void piiriLaskeeOikein() {
        Suorakulmio s = new Suorakulmio(5.0, 3.0);
        assertEquals(16.0, s.piiri(), 0.001, "Piirin pitäisi olla 16.0 (2 * (5.0 + 3.0))");
    }

    @Test
    @DisplayName("pintaAla() toimii desimaaliluvuilla")
    void pintaAlaToimiiDesimaaliluvuilla() {
        Suorakulmio s = new Suorakulmio(2.5, 4.2);
        assertEquals(10.5, s.pintaAla(), 0.001, "Pinta-alan pitäisi olla 10.5 (2.5 * 4.2)");
    }

    @Test
    @DisplayName("piiri() toimii desimaaliluvuilla")
    void piiriToimiiDesimaaliluvuilla() {
        Suorakulmio s = new Suorakulmio(2.5, 4.2);
        assertEquals(13.4, s.piiri(), 0.001, "Piirin pitäisi olla 13.4 (2 * (2.5 + 4.2))");
    }
}
