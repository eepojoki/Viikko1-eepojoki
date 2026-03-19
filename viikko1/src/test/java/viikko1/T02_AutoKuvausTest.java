package viikko1;

/**
 * Tehtävä 2: Auto kuvaus-metodi (T2)
 * Testejä: 4 kpl — Piste: 1p jos vähintään 3/4 testiä menee läpi
 *
 * Näin ajat testit IntelliJ IDEA:ssa:
 * 1. Klikkaa tätä tiedostoa hiiren oikealla painikkeella
 * 2. Valitse "Run 'T02_AutoKuvausTest'"
 * 3. Vihreä = testi meni läpi, punainen = testi ei mennyt läpi
 */

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("T2: Auto-luokan kuvaus()-metodi")
public class T02_AutoKuvausTest {

    @Test
    @DisplayName("kuvaus() palauttaa oikean merkkijonon")
    void kuvausPalauttaaOikeanMerkkijonon() {
        Auto auto = new Auto("Toyota", "Corolla", 2020);
        assertEquals("Toyota Corolla, vuosimalli: 2020", auto.kuvaus(),
                "Kuvauksen pitäisi olla 'Toyota Corolla, vuosimalli: 2020'");
    }

    @Test
    @DisplayName("kuvaus() toimii eri arvoilla")
    void kuvausToimiiEriArvoilla() {
        Auto auto = new Auto("Volkswagen", "Golf", 2019);
        assertEquals("Volkswagen Golf, vuosimalli: 2019", auto.kuvaus(),
                "Kuvauksen pitäisi olla 'Volkswagen Golf, vuosimalli: 2019'");
    }

    @Test
    @DisplayName("kuvaus() päivittyy kenttien muuttuessa")
    void kuvausPaivittyyKenttienMuuttuessa() {
        Auto auto = new Auto("Ford", "Focus", 2021);
        auto.merkki = "Honda";
        auto.malli = "Civic";
        auto.vuosimalli = 2023;

        assertEquals("Honda Civic, vuosimalli: 2023", auto.kuvaus(),
                "Kuvauksen pitäisi päivittyä kun kenttiä muutetaan");
    }

    @Test
    @DisplayName("kuvaus() sisältää kaikki osat oikeassa järjestyksessä")
    void kuvausSisaltaaKaikkiOsat() {
        Auto auto = new Auto("Tesla", "Model 3", 2022);
        String kuvaus = auto.kuvaus();

        assertTrue(kuvaus.contains("Tesla"), "Kuvauksen pitäisi sisältää merkki");
        assertTrue(kuvaus.contains("Model 3"), "Kuvauksen pitäisi sisältää malli");
        assertTrue(kuvaus.contains("2022"), "Kuvauksen pitäisi sisältää vuosimalli");
        assertTrue(kuvaus.contains("vuosimalli:"), "Kuvauksen pitäisi sisältää teksti 'vuosimalli:'");
    }
}
