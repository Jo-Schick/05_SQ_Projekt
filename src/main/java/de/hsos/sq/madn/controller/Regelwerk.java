package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;

public class Regelwerk {

    public boolean darfFigurSetzen(Spieler spieler, Spielfigur figur, int wurf) {
        if (!figur.istImHaus() || wurf != 6) return false;

        int startIndex = spieler.getStartIndex(); // z. B. 0 für rot, 10 für blau usw.
        Spielfigur aufStart = spieler.getSpielfeld().getFigurAufFeld(startIndex);

        // Darf gesetzt werden, wenn Feld leer oder Gegnerfigur da steht
        return aufStart == null || !aufStart.getFarbe().equals(spieler.getFarbe());
    }



    public boolean darfZiehen(Spieler spieler, Spielfigur figur, int wurf, Spielfeld spielfeld) {
        if (figur.istImHaus() || figur.istImZiel()) return false;

        int aktuellePosition = figur.getPositionIndex(); // Index auf dem Laufweg (0–39 oder Zielbereich)
        int neuePosition = spielfeld.berechneNeuePosition(figur, wurf);

        // Falls neuePosition im Zielbereich
        if (spielfeld.istZielbereich(figur, neuePosition)) {
            // Check: Ist Ziel überschritten?
            if (spielfeld.ueberschreitetZiel(figur, wurf)) return false;

            // Ziel-Feld darf nur betreten werden, wenn es frei ist
            return spielfeld.getZielFeld(figur.getBesitzer(), neuePosition) == null;
        }

        // Standardfall: Normales Feld
        return !blockiertDurchEigeneFigur(spieler, neuePosition, spielfeld);
    }


    public boolean darfSchlagen(Spielfigur ziehendeFigur, int neuePosition, Spielfeld spielfeld) {
        if (spielfeld.istZielbereich(ziehendeFigur, neuePosition)) return false;

        Spielfigur gegnerFigur = spielfeld.getFigurAufFeld(neuePosition);
        if (gegnerFigur == null) return false;

        return !gegnerFigur.getFarbe().equals(ziehendeFigur.getFarbe());
    }


    public boolean blockiertDurchEigeneFigur(Spieler spieler, int position, Spielfeld spielfeld) {
        Spielfigur figurAufFeld = spielfeld.getFigurAufFeld(position);
        return figurAufFeld != null && figurAufFeld.getFarbe().equals(spieler.getFarbe());
    }

    public boolean erreichtZiel(Spielfigur figur, int wurf, Spielfeld spielfeld) {
        return spielfeld.istZielbereich(figur, spielfeld.berechneNeuePosition(figur, wurf))
                && !spielfeld.ueberschreitetZiel(figur, wurf);
    }



    public boolean feldFrei(int[] position, Spieler spieler) {
        Spielfigur figur = spieler.getSpielfeld().getFigurAufFeld(position[0], position[1]);
        return figur == null || !figur.getFarbe().equals(spieler.getFarbe());
    }


    public boolean hatSpielerGewonnen(Spieler spieler) {
        List<Spielfigur> figuren = spieler.getFiguren();
        return figuren.stream().allMatch(Spielfigur::istImZiel);
    }

    public boolean istZugMoeglich(Spieler spieler, int wurf, Spielfeld spielfeld) {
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
