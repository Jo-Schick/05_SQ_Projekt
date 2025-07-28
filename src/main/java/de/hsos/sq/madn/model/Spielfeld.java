package de.hsos.sq.madn.model;

import java.util.HashMap;
import java.util.Map;

public class Spielfeld {
    private Map<Integer, Feld> felder;

    public Spielfeld() {
        this.felder = new HashMap<>();
    }

    public void fuegeFeldHinzu(Feld feld) {
        felder.put(feld.getPosition(), feld);
    }

    public Feld getFeld(int position) {
        return felder.get(position);
    }

    public Spielfigur getFigurAufFeld(int position) {
        Feld feld = felder.get(position);
        if (feld instanceof Lauffeld) {
            return ((Lauffeld) feld).getFigur();
        } else if (feld instanceof Startfeld) {
            return ((Startfeld) feld).getFigur();
        } else if (feld instanceof Zielfeld) {
            return ((Zielfeld) feld).getFigur();
        }
        return null;
    }

    public int berechneNeuePosition(Spielfigur figur, int wurf) {
        return figur.getPosition() + wurf;
    }

    public boolean ueberschreitetZiel(Spielfigur figur, int neuePosition) {
        return neuePosition >= 40; // je nach Spielfeldgröße anpassen
    }

}
