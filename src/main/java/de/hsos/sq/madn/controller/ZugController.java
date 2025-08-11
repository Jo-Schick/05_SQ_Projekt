/**
 * ZugController
 *
 * Verantwortlich für die Ausführung einzelner Züge:
 * - Würfeln (über Wuerfel)
 * - Figuren aus dem Haus setzen
 * - Figuren entlang des Laufwegs/ins Ziel bewegen
 * - ggf. Schlagen von gegnerischen Figuren
 *
 * Die Zug-Erlaubnis wird ausschließlich über das Regelwerk geprüft.
 *
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.*;
import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.model.feld.ZielFeld;

import java.util.List;

public class ZugController {
    private final Spiel spiel;
    private final Wuerfel wuerfel;

    public ZugController(Spiel spiel) {
        this.spiel = spiel;
        this.wuerfel = new Wuerfel();
    }

    public int wuerfeln() {
        return wuerfel.wuerfeln();
    }

    public boolean setzeFigurAusHaus(Spieler spieler, Spielfigur figur, int wurf) {
        Spielfeld spielfeld = spiel.getSpielfeld();

        if (!Regelwerk.darfFigurSetzen(spielfeld, spieler, figur, wurf)) return false;
        Feld startFeld = spielfeld.getStartfeld(spieler.getFarbe());

        // Gegner schlagen
        Spielfigur gegner = startFeld.getFigur();
        if (gegner != null && !gegner.getFarbe().equals(spieler.getFarbe())) {
            setzeFigurInsHaus(gegner);
        }

        // Figur setzen
        if (figur.getAktuellesFeld() != null) {
            figur.getAktuellesFeld().setFigur(null);
        }

        startFeld.setFigur(figur);
        figur.setAktuellesFeld(startFeld);
        return true;
    }

    public boolean zieheFigur(Spieler spieler, Spielfigur figur, int wurf) {
        Spielfeld spielfeld = spiel.getSpielfeld();
        if (!Regelwerk.darfZiehen(spielfeld, spieler, figur, wurf)) return false;

        Feld zielFeld = spiel.getSpielfeld().berechneNeuePosition(figur, wurf);
        if (zielFeld == null) return false;

        // Gegner schlagen (außer im Zielbereich)
        if (!(zielFeld instanceof ZielFeld)) {
            Spielfigur gegner = zielFeld.getFigur();
            if (gegner != null && !gegner.getFarbe().equals(figur.getFarbe())) {
                setzeFigurInsHaus(gegner);
            }
        }

        // Alte Position leeren
        if (figur.getAktuellesFeld() != null) {
            figur.getAktuellesFeld().setFigur(null);
        }

        // Neue Position setzen
        zielFeld.setFigur(figur);
        figur.setAktuellesFeld(zielFeld);
        figur.setBewegteFelder(figur.getBewegteFelder() + wurf);

        return true;
    }

    private boolean setzeFigurInsHaus(Spielfigur figur) {
        if (figur == null || figur.getFarbe() == null) return false;

        Spieler besitzer = spiel.getSpieler().stream()
                .filter(s -> s.getFarbe().equals(figur.getFarbe()))
                .findFirst()
                .orElse(null);

        if (besitzer == null) return false;

        List<Feld> hausFelder = spiel.getSpielfeld().getHausFelder(besitzer.getFarbe());
        for (Feld feld : hausFelder) {
            if (feld.getFigur() == null) {
                // Altes Feld räumen
                if (figur.getAktuellesFeld() != null) {
                    figur.getAktuellesFeld().setFigur(null);
                }
                feld.setFigur(figur);
                figur.setAktuellesFeld(feld);
                figur.setBewegteFelder(0);
                return true;
            }
        }
        return false; // Kein freies Hausfeld
    }

    public boolean hatSpielerGewonnen(Spieler spieler) {
        return Regelwerk.hatSpielerGewonnen(spieler);
    }
}
