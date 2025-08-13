/**
 * RegelwerkTests
 * <p>
 * Autor: Hendrik Wenau
 * Mitwirkend: Jonas Schick
 */

package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.model.Spielfigur;
import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.model.feld.ZielFeld;
import de.hsos.sq.madn.util.Farbe;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests des Regelwerks mit echtem Feld & Stub-Spielfeld.
 * Wir mocken nur Spieler/Spielfigur (leichte Value-Objekte).
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class RegelwerkTest {

    private Spieler spieler(Farbe farbe, List<Spielfigur> figuren) {
        Spieler s = mock(Spieler.class);
        when(s.getFarbe()).thenReturn(farbe);
        when(s.getFiguren()).thenReturn(figuren);
        return s;
    }

    private Spielfigur figur(Farbe farbe, boolean imHaus, boolean imZiel) {
        Spielfigur f = mock(Spielfigur.class);
        when(f.getFarbe()).thenReturn(farbe);
        when(f.istImHaus()).thenReturn(imHaus);
        when(f.istImZiel()).thenReturn(imZiel);
        return f;
    }

    // --- kleine Helfer --------------------------------------------------------

    private Feld feldMitFigur(Spielfigur f) {
        Feld feld = new TestFeld();
        feld.setFigur(f);
        return feld;
    }

    private Feld leeresFeld() {
        return feldMitFigur(null);
    }

    @Test
    void darfFigurSetzen_mitSechs_undStartfeldLeer() {
        StubSpielfeld board = new StubSpielfeld()
                .withStartfeld(Farbe.ROT, leeresFeld());

        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());
        Spielfigur spielfigur = figur(Farbe.ROT, true, false);

        assertTrue(Regelwerk.darfFigurSetzen(board, spieler, spielfigur, 6));
    }

    @Test
    void darfFigurSetzen_mitSechs_undGegnerAufStart() {
        Spielfigur gegner = figur(Farbe.BLAU, false, false);
        StubSpielfeld board = new StubSpielfeld()
                .withStartfeld(Farbe.ROT, feldMitFigur(gegner));
        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());
        Spielfigur spielfigur = figur(Farbe.ROT, true, false);

        assertTrue(Regelwerk.darfFigurSetzen(board, spieler, spielfigur, 6));
    }

    // --- darfFigurSetzen -----------------------------------------------------

    @Test
    void darfFigurSetzen_mitSechs_aberEigeneAufStart_blockiert() {
        Spielfigur eigene = figur(Farbe.ROT, false, false);
        Feld belegtesStart = feldMitFigur(eigene);

        StubSpielfeld board = new StubSpielfeld()
                .withStartfeld(eigene.getFarbe(), belegtesStart);

        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());
        Spielfigur spielfigur = figur(Farbe.ROT, true, false);

        assertFalse(Regelwerk.darfFigurSetzen(board, spieler, spielfigur, 6));
    }

    @Test
    void darfFigurSetzen_ohneSechs_oderNichtImHaus() {
        StubSpielfeld board = new StubSpielfeld()
                .withLaufweg(List.of(leeresFeld()));
        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());
        Spielfigur spielfigur = figur(Farbe.ROT, false, false); // nicht im Haus

        assertFalse(Regelwerk.darfFigurSetzen(board, spieler, spielfigur, 6)); // nicht im Haus
        when(spielfigur.istImHaus()).thenReturn(true);
        assertFalse(Regelwerk.darfFigurSetzen(board, spieler, spielfigur, 5)); // kein 6er
    }

    @Test
    void darfZiehen_standardfeld_frei() {
        StubSpielfeld board = new StubSpielfeld()
                .withBerechnetePosition(leeresFeld())
                .withIstZielbereich(false);
        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());
        Spielfigur spielfigur = figur(Farbe.ROT, false, false);

        assertTrue(Regelwerk.darfZiehen(board, spieler, spielfigur, 3));
    }

    @Test
    void darfZiehen_standardfeld_blockiertDurchEigenen() {
        Spielfigur eigene = figur(Farbe.ROT, false, false);
        StubSpielfeld board = new StubSpielfeld()
                .withBerechnetePosition(feldMitFigur(eigene))
                .withIstZielbereich(false);
        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());
        Spielfigur spielfigur = figur(Farbe.ROT, false, false);

        assertFalse(Regelwerk.darfZiehen(board, spieler, spielfigur, 2));
    }

    // --- darfZiehen (Standard) ------------------------------------------------

    @Test
    void darfZiehen_zielbereich_keinUeberschreiten_undFrei() {
        StubSpielfeld board = new StubSpielfeld()
                .withBerechnetePosition(leeresFeld())
                .withIstZielbereich(true)
                .withUeberschreitetZiel(false);
        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());
        Spielfigur spielfigur = figur(Farbe.ROT, false, false);

        assertTrue(Regelwerk.darfZiehen(board, spieler, spielfigur, 4));
    }

    @Test
    void darfZiehen_zielbereich_ueberschreitetZiel_oderBelegt() {
        // belegt
        StubSpielfeld boardBelegt = new StubSpielfeld()
                .withBerechnetePosition(feldMitFigur(figur(Farbe.BLAU, false, false)))
                .withIstZielbereich(true)
                .withUeberschreitetZiel(false);
        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());
        Spielfigur spielfigur = figur(Farbe.ROT, false, false);
        assertFalse(Regelwerk.darfZiehen(boardBelegt, spieler, spielfigur, 1));

        // überschreitet Ziel
        StubSpielfeld boardUeber = new StubSpielfeld()
                .withBerechnetePosition(leeresFeld())
                .withIstZielbereich(true)
                .withUeberschreitetZiel(true);
        assertFalse(Regelwerk.darfZiehen(boardUeber, spieler, spielfigur, 5));
    }

    // --- darfZiehen (Zielbereich) --------------------------------------------

    @Test
    void darfZiehen_imHaus_nichtErlaubt() {
        StubSpielfeld board = new StubSpielfeld();
        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());
        Spielfigur spielfigur = figur(Farbe.ROT, true, false);

        assertFalse(Regelwerk.darfZiehen(board, spieler, spielfigur, 3));
    }

    @Test
    void darfSchlagen_imZielbereich_nicht() {
        Spielfigur ziehende = figur(Farbe.ROT, false, false);
        ZielFeld zielImZielbereich = mock(ZielFeld.class);

        assertFalse(Regelwerk.darfSchlagen(ziehende, zielImZielbereich));
    }

    @Test
    void darfSchlagen_standardfeld_gegenGegner_ja_eigene_nein_leeres_nein() {
        Spielfigur ziehende = figur(Farbe.ROT, false, false);

        Feld leer = leeresFeld();
        assertFalse(Regelwerk.darfSchlagen(ziehende, leer));

        Feld eigener = feldMitFigur(figur(Farbe.ROT, false, false));
        assertFalse(Regelwerk.darfSchlagen(ziehende, eigener));

        Feld gegner = feldMitFigur(figur(Farbe.BLAU, false, false));
        assertTrue(Regelwerk.darfSchlagen(ziehende, gegner));
    }

    // --- darfSchlagen ---------------------------------------------------------

    @Test
    void blockiertDurchEigeneFigur_und_feldFrei() {
        Spieler spieler = spieler(Farbe.ROT, Collections.emptyList());

        Feld leer = leeresFeld();
        assertTrue(Regelwerk.feldFrei(leer, spieler));
        assertFalse(Regelwerk.blockiertDurchEigeneFigur(spieler, leer));

        Feld eigen = feldMitFigur(figur(Farbe.ROT, false, false));
        assertFalse(Regelwerk.feldFrei(eigen, spieler));
        assertTrue(Regelwerk.blockiertDurchEigeneFigur(spieler, eigen));

        Feld gegner = feldMitFigur(figur(Farbe.BLAU, false, false));
        assertTrue(Regelwerk.feldFrei(gegner, spieler));
        assertFalse(Regelwerk.blockiertDurchEigeneFigur(spieler, gegner));
    }

    @Test
    void erreichtZiel_true_wennZielbereich_undNichtUeberschritten() {
        StubSpielfeld board = new StubSpielfeld()
                .withBerechnetePosition(leeresFeld())
                .withIstZielbereich(true)
                .withUeberschreitetZiel(false);
        Spielfigur spielfigur = figur(Farbe.ROT, false, false);

        assertTrue(Regelwerk.erreichtZiel(board, spielfigur, 3));
    }

    // --- blockiertDurchEigeneFigur & feldFrei --------------------------------

    @Test
    void erreichtZiel_false_wennKeinZielbereich_oderUeberschritten() {
        // kein Zielbereich
        StubSpielfeld board1 = new StubSpielfeld()
                .withBerechnetePosition(leeresFeld())
                .withIstZielbereich(false);
        Spielfigur p = figur(Farbe.ROT, false, false);
        assertFalse(Regelwerk.erreichtZiel(board1, p, 2));

        // überschreitet Ziel
        StubSpielfeld board2 = new StubSpielfeld()
                .withBerechnetePosition(leeresFeld())
                .withIstZielbereich(true)
                .withUeberschreitetZiel(true);
        assertFalse(Regelwerk.erreichtZiel(board2, p, 4));

        StubSpielfeld board3 = new StubSpielfeld()
                .withBerechnetePosition(leeresFeld())
                .withIstZielbereich(true)
                .withUeberschreitetZiel(false);
        assertTrue(Regelwerk.erreichtZiel(board3, p, 3));
    }


    // --- erreichtZiel ---------------------------------------------------------

    @Test
    void hatSpielerGewonnen_wennAlleImZiel() {
        Spielfigur f1 = figur(Farbe.ROT, false, true);
        Spielfigur f2 = figur(Farbe.ROT, false, true);
        Spielfigur f3 = figur(Farbe.ROT, false, true);
        Spielfigur f4 = figur(Farbe.ROT, false, true);

        Spieler spieler = spieler(Farbe.ROT, Arrays.asList(f1, f2, f3, f4));

        assertTrue(Regelwerk.hatSpielerGewonnen(spieler));
    }

    @Test
    void hatSpielerGewonnen_false_wennEineNichtImZiel() {
        Spielfigur f1 = figur(Farbe.ROT, false, true);
        Spielfigur f2 = figur(Farbe.ROT, false, true);
        Spielfigur f3 = figur(Farbe.ROT, false, true);
        Spielfigur f4 = figur(Farbe.ROT, false, false);

        Spieler spieler = spieler(Farbe.ROT, Arrays.asList(f1, f2, f3, f4));

        assertFalse(Regelwerk.hatSpielerGewonnen(spieler));
    }

    // --- hatSpielerGewonnen ---------------------------------------------------

    @Test
    void istZugMoeglich_true_wennEinsetzenOderZiehenMoeglich() {
        // Startfeld leer => Einsetzen möglich
        StubSpielfeld board = new StubSpielfeld()
                .withStartfeld(Farbe.ROT, leeresFeld())
                .withBerechnetePosition(leeresFeld())
                .withIstZielbereich(false);


        Spielfigur f1 = figur(Farbe.ROT, true, false); // im Haus (für Einsetzen mit 6)
        Spielfigur f2 = figur(Farbe.ROT, false, false); // draußen (Ziehen möglich)
        Spieler spieler = spieler(Farbe.ROT, Arrays.asList(f1, f2));

        assertTrue(Regelwerk.istZugMoeglich(board, spieler, 6));
    }

    @Test
    void istZugMoeglich_true_darfZiehen() {
        // Startfeld leer => Einsetzen möglich
        StubSpielfeld board = new StubSpielfeld()
                .withStartfeld(Farbe.ROT, leeresFeld())
                .withBerechnetePosition(leeresFeld())
                .withIstZielbereich(false);


        Spielfigur f1 = figur(Farbe.ROT, false, false); // draußen (Ziehen möglich)
        Spieler spieler = spieler(Farbe.ROT, Arrays.asList(f1));

        assertTrue(Regelwerk.istZugMoeglich(board, spieler, 6));
    }

    @Test
    void istZugMoeglich_false_wennNichtsGeht() {
        StubSpielfeld board = new StubSpielfeld()
                .withBerechnetePosition(null); // Ziehen nicht möglich

        Spielfigur f1 = figur(Farbe.ROT, true, false); // im Haus, aber Wurf ≠ 6
        Spielfigur f2 = figur(Farbe.ROT, false, false); // draußen, aber kein Ziel
        Spieler spieler = spieler(Farbe.ROT, Arrays.asList(f1, f2));

        assertFalse(Regelwerk.istZugMoeglich(board, spieler, 2));
    }

    // --- istZugMoeglich -------------------------------------------------------

    /**
     * Kleines, echtes Feld für die Tests.
     */
    static class TestFeld extends Feld {
        TestFeld() {
            super(new int[]{0, 0});
        }

        @Override
        public String toString() {
            return "TestFeld";
        }
    }

    /**
     * Stub für Spielfeld: überschreibt nur die vom Regelwerk genutzten Methoden.
     * Der Super-Konstruktor baut zwar das große Brett auf, aber wir ignorieren dessen Zustand,
     * indem wir hier eigene Rückgaben liefern.
     */
    static class StubSpielfeld extends Spielfeld {
        private final Map<Farbe, Feld> start = new HashMap<>();
        private List<Feld> laufweg = new ArrayList<>();
        private Feld nextBerechnetePosition;
        private boolean nextIstZielbereich;
        private boolean nextUeberschreitetZiel;

        StubSpielfeld withLaufweg(List<Feld> lw) {
            this.laufweg = lw;
            return this;
        }

        StubSpielfeld withBerechnetePosition(Feld ziel) {
            this.nextBerechnetePosition = ziel;
            return this;
        }

        StubSpielfeld withIstZielbereich(boolean b) {
            this.nextIstZielbereich = b;
            return this;
        }

        StubSpielfeld withUeberschreitetZiel(boolean b) {
            this.nextUeberschreitetZiel = b;
            return this;
        }

        StubSpielfeld withStartfeld(Farbe farbe, Feld feld) {
            start.put(farbe, feld);
            return this;
        }

        @Override
        public List<Feld> getLaufweg() {
            return laufweg;
        }

        @Override
        public Feld berechneNeuePosition(Spielfigur f, int wurf) {
            return nextBerechnetePosition;
        }

        @Override
        public boolean istZielbereich(Spielfigur f, Feld feld) {
            return nextIstZielbereich;
        }

        @Override
        public boolean ueberschreitetZiel(Spielfigur f, int wurf) {
            return nextUeberschreitetZiel;
        }

        @Override
        public Feld getStartfeld(Farbe farbe) {
            return start.get(farbe);
        }
    }
}
