/**
 * SetupTests
 * <p>
 * Autor: Hendrik Wenau
 * Mitwirkend: Jonas Schick
 */

package de.hsos.sq.madn;

import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.model.Spielfigur;
import de.hsos.sq.madn.util.Farbe;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class SetupTests {

    private static Spiel spiel;

    @BeforeAll
    public static void setUp() {
        ArrayList<Spieler> spieler = new ArrayList<>();
        Spielfeld spielfeld = new Spielfeld();

        spieler.add(new Spieler("Alice", Farbe.GRUEN));
        spieler.add(new Spieler("Bob", Farbe.GELB));
        spieler.add(new Spieler("Carol", Farbe.ROT));
        spieler.add(new Spieler("Dave", Farbe.BLAU));
        spiel = new Spiel(spieler, spielfeld);
    }

//Spielsetup Tests

    @Test
    public void testSpieleranzahl() {
        Assertions.assertEquals(4, spiel.getSpieler().size());
    }

    @Test
    public void testSpieleranzahlFalscheAnzahl() {
        Assertions.assertNotEquals(6, spiel.getSpieler().size());
    }

    @Test
    public void testSpielfigurAnzahlProSpieler() {
        Assertions.assertEquals(4, spiel.getSpieler().get(0).getFiguren().size());
        Assertions.assertEquals(4, spiel.getSpieler().get(1).getFiguren().size());
        Assertions.assertEquals(4, spiel.getSpieler().get(2).getFiguren().size());
        Assertions.assertEquals(4, spiel.getSpieler().get(3).getFiguren().size());
    }

    @Test
    public void testSpielfigurAnzahlProSpielerFalscheAnzahl() {
        Assertions.assertNotEquals(2, spiel.getSpieler().get(0).getFiguren().size());
        Assertions.assertNotEquals(3, spiel.getSpieler().get(1).getFiguren().size());
        Assertions.assertNotEquals(5, spiel.getSpieler().get(2).getFiguren().size());
        Assertions.assertNotEquals(6, spiel.getSpieler().get(3).getFiguren().size());
    }

    @Test
    public void testSpielfigurToString() {
        Spielfigur figur = spiel.getSpieler().get(0).getFiguren().get(1); // Spieler 0, Figur 1, Farbe gruen
        Assertions.assertEquals("G1", figur.toString());
    }

    @Test
    public void testSpielfigurBesitzer() {
        Spieler spieler = spiel.getSpieler().get(0);
        Spielfigur figur = spieler.getFiguren().get(0);
        Assertions.assertEquals(spieler, figur.getBesitzer());
    }
}
