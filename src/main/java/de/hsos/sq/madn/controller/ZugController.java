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
        if(regelwerk.darfFigurSetzen(spieler, figur, wurf)) {
            int startPosition = spieler.getStartfeld();

            Spielfigur gegner = spiel.getSpielfeld().getFigurAufFeld(startPosition);
            if(gegner != null && !gegner.getFarbe().equals(spieler.getFarbe())) {
                setzeFigurInsHaus(gegner);
            }

            figur.setPosition(startPosition);
            figur.setImHaus(false);
            return true;
        }
        return false;
    }

    public boolean zieheFigur(Spieler spieler, Spielfigur figur, int wurf) {
        if(regelwerk.darfZiehen(spieler, figur, wurf, spiel.getSpielfeld())) {
            int neuePosition = spiel.getSpielfeld().berechneNeuePosition(figur, wurf);

            if (regelwerk.darfSchlagen(figur, neuePosition, spiel.getSpielfeld())) {
                Spielfigur gegner = spiel.getSpielfeld().getFigurAufFeld(neuePosition);
                if (gegner != null) {
                    setzeFigurInsHaus(gegner);
                }
            }

            figur.setPosition(neuePosition);
            return true;
        }
        return false;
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

        figur.setPosition(zugehoerigerSpieler.getStartfeld());
        figur.setImHaus(true);
        return true;
    }

    public boolean hatSpielerGewonnen(Spieler spieler) {
        return regelwerk.hatSpielerGewonnen(spieler);
    }
}
