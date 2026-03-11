package viikko1;

/**
 * Tehtävä 5: Pankkitili (T5)
 * Testejä: 5 kpl — Piste: 1p jos vähintään 4/5 testiä menee läpi
 *
 * Näin ajat testit IntelliJ IDEA:ssa:
 * 1. Klikkaa tätä tiedostoa hiiren oikealla painikkeella
 * 2. Valitse "Run 'T05_PankkitiliTest'"
 * 3. Vihreä = testi meni läpi, punainen = testi ei mennyt läpi
 */

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("T5: Pankkitili-luokka")
public class T05_PankkitiliTest {

    @Test
    @DisplayName("Konstruktori asettaa omistajan ja saldon oikein")
    void konstruktoriAsettaaKentatOikein() {
        Pankkitili tili = new Pankkitili("Matti", 1000.0);

        assertEquals("Matti", tili.omistaja, "Omistajan pitäisi olla 'Matti'");
        assertEquals(1000.0, tili.saldo, 0.001, "Saldon pitäisi olla 1000.0");
    }

    @Test
    @DisplayName("talleta() kasvattaa saldoa oikein")
    void talletaKasvattaaSaldoa() {
        Pankkitili tili = new Pankkitili("Matti", 1000.0);
        tili.talleta(500.0);

        assertEquals(1500.0, tili.saldo, 0.001, "Saldon pitäisi olla 1500.0 talletuksen jälkeen");
    }

    @Test
    @DisplayName("talleta() ei tee mitään negatiivisella tai nolla-arvolla")
    void talletaEiTeeMitaanNegatiivisella() {
        Pankkitili tili = new Pankkitili("Matti", 1000.0);
        tili.talleta(-100.0);
        tili.talleta(0);

        assertEquals(1000.0, tili.saldo, 0.001,
                "Saldon ei pitäisi muuttua negatiivisella tai nolla-talletuksella");
    }

    @Test
    @DisplayName("nosta() vähentää saldoa ja estää liian suuren noston")
    void nostaVahentaaSaldoaJaEstaaLiianSuurenNoston() {
        Pankkitili tili = new Pankkitili("Matti", 1000.0);
        tili.nosta(300.0);
        assertEquals(700.0, tili.saldo, 0.001, "Saldon pitäisi olla 700.0 noston jälkeen");

        tili.nosta(800.0);
        assertEquals(700.0, tili.saldo, 0.001,
                "Saldo ei saa muuttua jos nostosumma on suurempi kuin saldo");

        tili.nosta(-50.0);
        assertEquals(700.0, tili.saldo, 0.001,
                "Saldo ei saa muuttua negatiivisella nostolla");
    }

    @Test
    @DisplayName("toString() palauttaa oikean merkkijonon")
    void toStringPalauttaaOikeanMerkkijonon() {
        Pankkitili tili = new Pankkitili("Matti", 1000.0);
        assertEquals("Pankkitili [omistaja=Matti, saldo=1000.0]", tili.toString(),
                "toString() pitäisi palauttaa 'Pankkitili [omistaja=Matti, saldo=1000.0]'");
    }
}
