package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.model.Spielfigur;
import de.hsos.sq.madn.model.feld.Feld;

import java.util.List;

public final class Regelwerk {
    private Regelwerk() {
    }

    public static boolean darfFigurSetzen(Spieler spieler, Spielfigur figur, int wurf) {
        if (!figur.istImHaus() || wurf != 6) return false;

        Feld startFeld = spieler.getSpielfeld().getLaufweg().get(spieler.getStartIndex());
        Spielfigur aufStart = startFeld.getFigur();

        // Darf gesetzt werden, wenn Feld leer oder Gegnerfigur da steht
        return aufStart == null || !aufStart.getFarbe().equals(spieler.getFarbe());
    }

    public static boolean darfZiehen(Spieler spieler, Spielfigur figur, int wurf, Spielfeld spielfeld) {
        if (figur.istImHaus()) return false;

        Feld neuePosition = spielfeld.berechneNeuePosition(figur, wurf);
        if (neuePosition == null) return false;

        // Zielbereich?
        if (spielfeld.istZielbereich(figur, neuePosition)) {
            // Ziel überschritten?
            if (spielfeld.ueberschreitetZiel(figur, wurf)) return false;

            // Nur ziehen, wenn Ziel-Feld frei
            return neuePosition.getFigur() == null;
        }

        // Standardfeld: prüfen, ob es blockiert ist
        return !blockiertDurchEigeneFigur(spieler, neuePosition);
    }

    public static boolean darfSchlagen(Spielfigur ziehendeFigur, Feld zielFeld) {
        // Zielbereich darf nicht geschlagen werden
        if (zielFeld instanceof de.hsos.sq.madn.model.feld.ZielFeld) return false;

        Spielfigur gegnerFigur = zielFeld.getFigur();
        if (gegnerFigur == null) return false;

        return !gegnerFigur.getFarbe().equals(ziehendeFigur.getFarbe());
    }

    public static boolean blockiertDurchEigeneFigur(Spieler spieler, Feld feld) {
        Spielfigur figurAufFeld = feld.getFigur();
        return figurAufFeld != null && figurAufFeld.getFarbe().equals(spieler.getFarbe());
    }

    public static boolean erreichtZiel(Spielfigur figur, int wurf, Spielfeld spielfeld) {
        Feld neuePosition = spielfeld.berechneNeuePosition(figur, wurf);
        return neuePosition != null &&
                spielfeld.istZielbereich(figur, neuePosition) &&
                !spielfeld.ueberschreitetZiel(figur, wurf);
    }

    public static boolean feldFrei(Feld feld, Spieler spieler) {
        Spielfigur figur = feld.getFigur();
        return figur == null || !figur.getFarbe().equals(spieler.getFarbe());
    }

    public static boolean hatSpielerGewonnen(Spieler spieler) {
        List<Spielfigur> figuren = spieler.getFiguren();
        return figuren.stream().allMatch(Spielfigur::istImZiel);
    }

    public static boolean istZugMoeglich(Spieler spieler, int wurf, Spielfeld spielfeld) {
        for (Spielfigur figur : spieler.getFiguren()) {
            if (figur.istImHaus() && darfFigurSetzen(spieler, figur, wurf)) {
                return true;
            }
            if (darfZiehen(spieler, figur, wurf, spielfeld)) {
                return true;
            }
        }
        return false;
    }
}
