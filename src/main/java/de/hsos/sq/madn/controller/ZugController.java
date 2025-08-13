/**
 * ZugController
 * <p>
 * Autor: Hendrik Wenau
 * Mitwirkend: Jonas Schick
 */

package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.model.Spielfigur;
import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.model.feld.ZielFeld;

import java.util.List;

public class ZugController {
    private final Spiel spiel;

    public ZugController(Spiel spiel) {
        this.spiel = spiel;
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

    private void setzeFigurInsHaus(Spielfigur figur) {
        if (figur == null || figur.getFarbe() == null) return;

        Spieler besitzer = null;
        for (Spieler s : spiel.getSpieler()) {
            if (s.getFarbe().equals(figur.getFarbe())) {
                besitzer = s;
                break;
            }
        }


        if (besitzer == null) return;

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
                return;
            }
        }
    }

    public boolean hatSpielerGewonnen(Spieler spieler) {
        return Regelwerk.hatSpielerGewonnen(spieler);
    }
}
