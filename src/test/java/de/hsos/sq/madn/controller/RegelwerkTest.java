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

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests für das feste Regelwerk (zustandslose Utility-Klasse).
 * Fokus: darfFigurSetzen, darfZiehen (inkl. Zielbereich), darfSchlagen,
 * blockiertDurchEigeneFigur, erreichtZiel, feldFrei, hatSpielerGewonnen, istZugMoeglich.
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class RegelwerkTest {

    // --- Hilfs-Factories -----------------------------------------------------

    private Spieler spieler(Farbe farbe, Spielfeld spielfeld, int startIndex, List<Spielfigur> figuren) {
        Spieler s = mock(Spieler.class);
        when(s.getFarbe()).thenReturn(farbe);
        when(s.getSpielfeld()).thenReturn(spielfeld);
        when(s.getStartIndex()).thenReturn(startIndex);
        when(s.getFiguren()).thenReturn(figuren);
        when(s.getId()).thenReturn(1);
        return s;
    }

    private Spielfigur figur(Farbe farbe, boolean imHaus, boolean imZiel) {
        Spielfigur f = mock(Spielfigur.class);
        when(f.getFarbe()).thenReturn(farbe);
        when(f.istImHaus()).thenReturn(imHaus);
        when(f.istImZiel()).thenReturn(imZiel);
        return f;
    }

    private Feld feldMitFigur(Spielfigur f) {
        Feld feld = new Feld(new int[]{0, 0}) {
            @Override
            public String toString() { return "TestFeld"; }
        };
        feld.setFigur(f);
        return feld;
    }


    private Feld leeresFeld() {
        return feldMitFigur(null);
    }

    // --- darfFigurSetzen -----------------------------------------------------

    @Test
    void darfFigurSetzen_mitSechs_undStartfeldLeer() {
        Farbe ROT = Farbe.ROT; // funktioniert mit String oder Enum – equals() im Regelwerk gleicht ab
        Spielfeld board = mock(Spielfeld.class);
        Feld start = leeresFeld();
        when(board.getLaufweg()).thenReturn(Arrays.asList(start)); // index 0
        Spieler s = spieler(ROT, board, 0, Collections.emptyList());
        Spielfigur p = figur(ROT, true, false);

        assertTrue(Regelwerk.darfFigurSetzen(s, p, 6));
    }

    @Test
    void darfFigurSetzen_mitSechs_undGegnerAufStart() {
        Farbe ROT = Farbe.ROT;
        Farbe BLAU = Farbe.BLAU;
        Spielfeld board = mock(Spielfeld.class);
        Spielfigur gegner = figur(BLAU, false, false);
        Feld start = feldMitFigur(gegner);
        when(board.getLaufweg()).thenReturn(Arrays.asList(start));
        Spieler s = spieler(ROT, board, 0, Collections.emptyList());
        Spielfigur p = figur(ROT, true, false);

        assertTrue(Regelwerk.darfFigurSetzen(s, p, 6));
    }

    @Test
    void darfFigurSetzen_mitSechs_aberEigeneAufStart_blockiert() {
        Farbe ROT = Farbe.ROT;
        Spielfeld board = mock(Spielfeld.class);
        Spielfigur eigene = figur(ROT, false, false);
        Feld start = feldMitFigur(eigene);
        when(board.getLaufweg()).thenReturn(Arrays.asList(start));
        Spieler s = spieler(ROT, board, 0, Collections.emptyList());
        Spielfigur p = figur(ROT, true, false);

        assertFalse(Regelwerk.darfFigurSetzen(s, p, 6));
    }

    @Test
    void darfFigurSetzen_ohneSechs_oderNichtImHaus() {
        Farbe ROT = Farbe.ROT;
        Spielfeld board = mock(Spielfeld.class);
        when(board.getLaufweg()).thenReturn(Arrays.asList(leeresFeld()));
        Spieler s = spieler(ROT, board, 0, Collections.emptyList());
        Spielfigur p = figur(ROT, false, false); // nicht im Haus

        assertFalse(Regelwerk.darfFigurSetzen(s, p, 6)); // nicht im Haus
        when(p.istImHaus()).thenReturn(true);
        assertFalse(Regelwerk.darfFigurSetzen(s, p, 5)); // kein Wurf=6
    }

    // --- darfZiehen (Standardfelder) -----------------------------------------

    @Test
    void darfZiehen_standardfeld_frei() {
        Farbe ROT = Farbe.ROT;
        Spielfeld board = mock(Spielfeld.class);
        Spieler s = spieler(ROT, board, 0, Collections.emptyList());
        Spielfigur p = figur(ROT, false, false);

        Feld ziel = leeresFeld();
        when(board.berechneNeuePosition(p, 3)).thenReturn(ziel);
        when(board.istZielbereich(p, ziel)).thenReturn(false);

        assertTrue(Regelwerk.darfZiehen(s, p, 3, board));
    }

    @Test
    void darfZiehen_standardfeld_blockiertDurchEigenen() {
        Farbe ROT = Farbe.ROT;
        Spielfeld board = mock(Spielfeld.class);
        Spieler s = spieler(ROT, board, 0, Collections.emptyList());
        Spielfigur p = figur(ROT, false, false);

        Spielfigur eigene = figur(ROT, false, false);
        Feld ziel = feldMitFigur(eigene);
        when(board.berechneNeuePosition(p, 2)).thenReturn(ziel);
        when(board.istZielbereich(p, ziel)).thenReturn(false);

        assertFalse(Regelwerk.darfZiehen(s, p, 2, board));
    }

    // --- darfZiehen (Zielbereich) --------------------------------------------

    @Test
    void darfZiehen_zielbereich_keinUeberschreiten_undFrei() {
        Farbe ROT = Farbe.ROT;
        Spielfeld board = mock(Spielfeld.class);
        Spieler s = spieler(ROT, board, 0, Collections.emptyList());
        Spielfigur p = figur(ROT, false, false);

        Feld ziel = leeresFeld();
        when(board.berechneNeuePosition(p, 4)).thenReturn(ziel);
        when(board.istZielbereich(p, ziel)).thenReturn(true);
        when(board.ueberschreitetZiel(p, 4)).thenReturn(false);

        assertTrue(Regelwerk.darfZiehen(s, p, 4, board));
    }

    @Test
    void darfZiehen_zielbereich_ueberschreitetZiel_oderBelegt() {
        Farbe ROT = Farbe.ROT;
        Spielfeld board = mock(Spielfeld.class);
        Spieler s = spieler(ROT, board, 0, Collections.emptyList());
        Spielfigur p = figur(ROT, false, false);

        Feld zielBelegt = feldMitFigur(figur(Farbe.BLAU, false, false)); // belegt
        when(board.berechneNeuePosition(p, 1)).thenReturn(zielBelegt);
        when(board.istZielbereich(p, zielBelegt)).thenReturn(true);
        when(board.ueberschreitetZiel(p, 1)).thenReturn(false);
        assertFalse(Regelwerk.darfZiehen(s, p, 1, board)); // belegt

        Feld ziel = leeresFeld();
        when(board.berechneNeuePosition(p, 5)).thenReturn(ziel);
        when(board.istZielbereich(p, ziel)).thenReturn(true);
        when(board.ueberschreitetZiel(p, 5)).thenReturn(true);
        assertFalse(Regelwerk.darfZiehen(s, p, 5, board)); // überschreitet
    }

    @Test
    void darfZiehen_imHaus_nichtErlaubt() {
        Spielfeld board = mock(Spielfeld.class);
        Spieler s = spieler(Farbe.ROT, board, 0, Collections.emptyList());
        Spielfigur p = figur(Farbe.ROT, true, false);

        assertFalse(Regelwerk.darfZiehen(s, p, 3, board));
    }

    // --- darfSchlagen ---------------------------------------------------------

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

    // --- blockiertDurchEigeneFigur & feldFrei --------------------------------

    @Test
    void blockiertDurchEigeneFigur_und_feldFrei() {
        Farbe ROT = Farbe.ROT;
        Spieler s = spieler(ROT, mock(Spielfeld.class), 0, Collections.emptyList());

        Feld leer = leeresFeld();
        assertTrue(Regelwerk.feldFrei(leer, s));
        assertFalse(Regelwerk.blockiertDurchEigeneFigur(s, leer));

        Feld eigen = feldMitFigur(figur(ROT, false, false));
        assertFalse(Regelwerk.feldFrei(eigen, s));
        assertTrue(Regelwerk.blockiertDurchEigeneFigur(s, eigen));

        Feld gegner = feldMitFigur(figur(Farbe.BLAU, false, false));
        assertTrue(Regelwerk.feldFrei(gegner, s));
        assertFalse(Regelwerk.blockiertDurchEigeneFigur(s, gegner));
    }

    // --- erreichtZiel ---------------------------------------------------------

    @Test
    void erreichtZiel_true_wennZielbereich_undNichtUeberschritten() {
        Spielfeld board = mock(Spielfeld.class);
        Spielfigur p = figur(Farbe.ROT, false, false);
        Feld ziel = leeresFeld();

        when(board.berechneNeuePosition(p, 3)).thenReturn(ziel);
        when(board.istZielbereich(p, ziel)).thenReturn(true);
        when(board.ueberschreitetZiel(p, 3)).thenReturn(false);

        assertTrue(Regelwerk.erreichtZiel(p, 3, board));
    }

    @Test
    void erreichtZiel_false_wennKeinZielbereich_oderUeberschritten() {
        Spielfeld board = mock(Spielfeld.class);
        Spielfigur p = figur(Farbe.ROT, false, false);
        Feld feld = leeresFeld();

        when(board.berechneNeuePosition(p, 2)).thenReturn(feld);
        when(board.istZielbereich(p, feld)).thenReturn(false);
        assertFalse(Regelwerk.erreichtZiel(p, 2, board));

        when(board.berechneNeuePosition(p, 4)).thenReturn(feld);
        when(board.istZielbereich(p, feld)).thenReturn(true);
        when(board.ueberschreitetZiel(p, 4)).thenReturn(true);
        assertFalse(Regelwerk.erreichtZiel(p, 4, board));
    }

    // --- hatSpielerGewonnen ---------------------------------------------------

    @Test
    void hatSpielerGewonnen_wennAlleImZiel() {
        Spielfeld board = mock(Spielfeld.class);
        Spielfigur f1 = figur(Farbe.ROT, false, true);
        Spielfigur f2 = figur(Farbe.ROT, false, true);
        Spielfigur f3 = figur(Farbe.ROT, false, true);
        Spielfigur f4 = figur(Farbe.ROT, false, true);

        Spieler s = spieler(Farbe.ROT, board, 0, Arrays.asList(f1, f2, f3, f4));

        assertTrue(Regelwerk.hatSpielerGewonnen(s));
    }

    @Test
    void hatSpielerGewonnen_false_wennEineNichtImZiel() {
        Spielfeld board = mock(Spielfeld.class);
        Spielfigur f1 = figur(Farbe.ROT, false, true);
        Spielfigur f2 = figur(Farbe.ROT, false, true);
        Spielfigur f3 = figur(Farbe.ROT, false, true);
        Spielfigur f4 = figur(Farbe.ROT, false, false);

        Spieler s = spieler(Farbe.ROT, board, 0, Arrays.asList(f1, f2, f3, f4));

        assertFalse(Regelwerk.hatSpielerGewonnen(s));
    }

    // --- istZugMoeglich -------------------------------------------------------

    @Test
    void istZugMoeglich_true_wennEinsetzenOderZiehenMoeglich() {
        Spielfeld board = mock(Spielfeld.class);

        Spielfigur f1 = figur(Farbe.ROT, true, false);  // im Haus
        Spielfigur f2 = figur(Farbe.ROT, false, false); // draußen

        Spieler s = spieler(Farbe.ROT, board, 0, Arrays.asList(f1, f2));

        // Einsetzen möglich: Startfeld leer
        Feld start = leeresFeld();
        when(board.getLaufweg()).thenReturn(Arrays.asList(start));

        // Ziehen von f2 möglich (Standardfeld)
        Feld ziel = leeresFeld();
        when(board.berechneNeuePosition(f2, 3)).thenReturn(ziel);
        when(board.istZielbereich(f2, ziel)).thenReturn(false);

        assertTrue(Regelwerk.istZugMoeglich(s, 6, board)); // wegen Einsetzen oder Ziehen
    }

    @Test
    void istZugMoeglich_false_wennNichtsGeht() {
        Spielfeld board = mock(Spielfeld.class);

        Spielfigur f1 = figur(Farbe.ROT, true, false);  // im Haus, aber keine 6
        Spielfigur f2 = figur(Farbe.ROT, false, false); // draußen, aber Ziel null

        Spieler s = spieler(Farbe.ROT, board, 0, Arrays.asList(f1, f2));

        when(board.berechneNeuePosition(f2, 2)).thenReturn(null);

        assertFalse(Regelwerk.istZugMoeglich(s, 2, board));
    }
}