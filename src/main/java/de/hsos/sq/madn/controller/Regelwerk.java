package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;

public class Regelwerk {

    public boolean darfFigurSetzen(Spieler spieler, Spielfigur figur, int wurf) {
        return figur.istImHaus() && wurf == 6 && feldFrei(spieler.getStartfeld(), spieler);
    }

    public boolean darfZiehen(Spieler spieler, Spielfigur figur, int wurf, Spielfeld spielfeld) {
        if (figur.istImHaus()) return false;
        int neuePosition = spielfeld.berechneNeuePosition(figur, wurf);

        // Prüfe ob Zielbereich überschritten wird
        return !spielfeld.ueberschreitetZiel(figur, neuePosition) && !blockiertDurchEigeneFigur(spieler, neuePosition, spielfeld);
    }

    public boolean darfSchlagen(Spielfigur ziehendeFigur, int neuePosition, Spielfeld spielfeld) {
        Spielfigur gegnerFigur = spielfeld.getFigurAufFeld(neuePosition);
        if (gegnerFigur == null) return false;

        return !gegnerFigur.getFarbe().equals(ziehendeFigur.getFarbe()); // Nicht eigene schlagen
    }

    public boolean blockiertDurchEigeneFigur(Spieler spieler, int position, Spielfeld spielfeld) {
        Spielfigur figurAufFeld = spielfeld.getFigurAufFeld(position);
        return figurAufFeld != null && figurAufFeld.getFarbe().equals(spieler.getFarbe());
    }

    public boolean feldFrei(int position, Spieler spieler) {
        // Startfeld darf nicht mit eigener Figur belegt sein
        Spielfigur figur = spieler.getSpielfeld().getFigurAufFeld(position);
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
