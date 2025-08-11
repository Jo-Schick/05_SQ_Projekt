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

        spieler.add(new Spieler("A", Farbe.GRUEN, spielfeld));
        spieler.add(new Spieler("B", Farbe.GELB, spielfeld));
        spieler.add(new Spieler("C", Farbe.ROT, spielfeld));
        spieler.add(new Spieler("D", Farbe.BLAU, spielfeld));
        spiel = new Spiel(spieler, spielfeld);
    }

//Spielsetup Tests

    @Test
    public void testSpieleranzahl() {
        Assertions.assertEquals(spiel.getSpieler().size(), 4);
    }

    @Test
    public void testSpieleranzahlFalscheAnzahl() {
        Assertions.assertNotEquals(spiel.getSpieler().size(), 6);
    }

    @Test
    public void testSpielfigurAnzahlProSpieler() {
        Assertions.assertEquals(spiel.getSpieler().get(0).getFiguren().size(), 4);
        Assertions.assertEquals(spiel.getSpieler().get(1).getFiguren().size(), 4);
        Assertions.assertEquals(spiel.getSpieler().get(2).getFiguren().size(), 4);
        Assertions.assertEquals(spiel.getSpieler().get(3).getFiguren().size(), 4);
    }

    @Test
    public void testSpielfigurAnzahlProSpielerFalscheAnzahl() {
        Assertions.assertNotEquals(spiel.getSpieler().get(0).getFiguren().size(), 2);
        Assertions.assertNotEquals(spiel.getSpieler().get(1).getFiguren().size(), 3);
        Assertions.assertNotEquals(spiel.getSpieler().get(2).getFiguren().size(), 5);
        Assertions.assertNotEquals(spiel.getSpieler().get(3).getFiguren().size(), 6);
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