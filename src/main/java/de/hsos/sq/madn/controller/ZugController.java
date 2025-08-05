package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.*;
import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.model.feld.ZielFeld;

import java.util.List;

public class ZugController {
    private Spiel spiel;
    public Regelwerk regelwerk;
    private Wuerfel wuerfel;

    public ZugController(Spiel spiel) {
        this.spiel = spiel;
        this.regelwerk = new Regelwerk();
        this.wuerfel = new Wuerfel();
    }

    public int wuerfeln() {
        return wuerfel.wuerfeln();
    }

    public boolean setzeFigurAusHaus(Spieler spieler, Spielfigur figur, int wurf) {
        if (!regelwerk.darfFigurSetzen(spieler, figur, wurf)) return false;

        Spielfeld spielfeld = spiel.getSpielfeld();
        Feld startFeld = spielfeld.getLaufweg().get(spieler.getStartIndex());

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
        if (!regelwerk.darfZiehen(spieler, figur, wurf, spiel.getSpielfeld())) return false;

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

        Spieler besitzer = spiel.getSpielerListe().stream()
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
        return regelwerk.hatSpielerGewonnen(spieler);
    }
}
