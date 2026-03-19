package viikko1;

/**
 * Tehtävä 3: Henkilo (T3)
 * Testejä: 4 kpl — Piste: 1p jos vähintään 3/4 testiä menee läpi
 *
 * Näin ajat testit IntelliJ IDEA:ssa:
 * 1. Klikkaa tätä tiedostoa hiiren oikealla painikkeella
 * 2. Valitse "Run 'T03_HenkiloTest'"
 * 3. Vihreä = testi meni läpi, punainen = testi ei mennyt läpi
 */

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("T3: Henkilo-luokka")
public class T03_HenkiloTest {

    @Test
    @DisplayName("Konstruktori asettaa nimen, iän ja sähköpostin oikein")
    void konstruktoriAsettaaKentatOikein() {
        Henkilo henkilo = new Henkilo("Matti", 30, "matti@example.com");

        assertEquals("Matti", henkilo.nimi, "Nimen pitäisi olla 'Matti'");
        assertEquals(30, henkilo.ika, "Iän pitäisi olla 30");
        assertEquals("matti@example.com", henkilo.sahkoposti, "Sähköpostin pitäisi olla 'matti@example.com'");
    }

    @Test
    @DisplayName("esittele() palauttaa oikean merkkijonon")
    void esittelePalauttaaOikeanMerkkijonon() {
        Henkilo henkilo = new Henkilo("Maija", 25, "maija@example.com");
        assertEquals("Maija, 25 vuotta, maija@example.com", henkilo.esittele(),
                "Esittelyn pitäisi olla 'Maija, 25 vuotta, maija@example.com'");
    }

    @Test
    @DisplayName("esittele() toimii eri arvoilla")
    void esitteleToimiiEriArvoilla() {
        Henkilo henkilo = new Henkilo("Teppo Testaaja", 40, "teppo@test.fi");
        assertEquals("Teppo Testaaja, 40 vuotta, teppo@test.fi", henkilo.esittele(),
                "Esittelyn pitäisi toimia oikein eri arvoilla");
    }

    @Test
    @DisplayName("Kenttiä voi muuttaa ja esittele() päivittyy")
    void kenttienMuutosPaivittaaEsittelyn() {
        Henkilo henkilo = new Henkilo("Matti", 30, "matti@example.com");
        henkilo.nimi = "Liisa";
        henkilo.ika = 22;
        henkilo.sahkoposti = "liisa@example.com";

        assertEquals("Liisa, 22 vuotta, liisa@example.com", henkilo.esittele(),
                "Esittelyn pitäisi päivittyä kun kenttiä muutetaan");
    }
}
