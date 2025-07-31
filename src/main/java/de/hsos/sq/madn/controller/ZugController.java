package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.*;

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
        if (!regelwerk.darfFigurSetzen(spieler, figur, wurf)) {
            return false;
        }

        int startIndex = spieler.getStartIndex(); // z.B. 0 für rot
        Spielfeld spielfeld = spiel.getSpielfeld();

        Spielfigur gegner = spielfeld.getFigurAufFeld(startIndex);
        if (gegner != null && !gegner.getFarbe().equals(spieler.getFarbe())) {
            setzeFigurInsHaus(gegner);
        }

        figur.setPositionIndex(startIndex);
        figur.setImHaus(false);
        figur.setImZiel(false); // Falls nötig
        return true;
    }

    public boolean zieheFigur(Spieler spieler, Spielfigur figur, int wurf) {
        if (!regelwerk.darfZiehen(spieler, figur, wurf, spiel.getSpielfeld())) {
            return false;
        }

        int neuePosition = spiel.getSpielfeld().berechneNeuePosition(figur, wurf);

        if (regelwerk.darfSchlagen(figur, neuePosition, spiel.getSpielfeld())) {
            Spielfigur gegner = spiel.getSpielfeld().getFigurAufFeld(neuePosition);
            if (gegner != null) {
                setzeFigurInsHaus(gegner);
            }
        }

        spiel.getSpielfeld().setzeFigurAufFeld(figur, neuePosition);
        figur.setPositionIndex(neuePosition);

        // Prüfen ob Ziel erreicht
        if (regelwerk.erreichtZiel(figur, wurf, spiel.getSpielfeld())) {
            figur.setImZiel(true);
        }

        return true;
    }


    private boolean setzeFigurInsHaus(Spielfigur figur) {
        if (figur == null || figur.getFarbe() == null) {
            return false;
        }

        Spieler zugehoerigerSpieler = spiel.getSpielerListe().stream()
                .filter(s -> figur.getFarbe().equals(s.getFarbe()))
                .findFirst()
                .orElse(null);

        if (zugehoerigerSpieler == null) {
            return false;
        }

        figur.setPositionIndex(-1);
        figur.setImHaus(true);
        return true;
    }

    public boolean hatSpielerGewonnen(Spieler spieler) {
        return regelwerk.hatSpielerGewonnen(spieler);
    }
}
