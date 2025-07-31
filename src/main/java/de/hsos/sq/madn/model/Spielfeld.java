package de.hsos.sq.madn.model;

import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.model.feld.HausFeld;
import de.hsos.sq.madn.model.feld.StandardFeld;
import de.hsos.sq.madn.model.feld.ZielFeld;

import java.util.*;

public class Spielfeld {
    private Feld[][] felder;
    private List<Feld> laufweg;
    private Map<String, List<Feld>> hausFelder;
    private Map<String, List<Feld>> zielFelder;
    private Map<Integer, Feld> startfelder;

    public Spielfeld() {
        this.felder = new Feld[11][11];
        this.laufweg = new ArrayList<>();
        this.hausFelder = new HashMap<>();
        this.zielFelder = new HashMap<>();
        this.startfelder = new HashMap<>();
        initialisiereSpielfeld();
    }

    private void initialisiereSpielfeld() {
        // 🟢 Laufweg-Koordinaten im 11x11-Raster (ausgerichtet an klassischem Spielbrett)
        int[][] laufwegKoordinaten = {
                {0, 4}, {1, 4}, {2, 4}, {3, 4},
                {4, 4}, {4, 3}, {4, 2}, {4, 1}, {4, 0},
                {5, 0}, {6, 0},
                {6, 1}, {6, 2}, {6, 3}, {6, 4},
                {7, 4}, {8, 4}, {9, 4}, {10, 4},
                {10, 5}, {10,6},
                {9, 6}, {8, 6}, {7, 6}, {6, 6},
                {6, 7}, {6, 8}, {6, 9}, {6, 10},
                {5, 10}, {4, 10},
                {4, 9}, {4, 8}, {4, 7}, {4, 6},
                {3, 6}, {2, 6}, {1, 6}, {0, 6},
                {0, 5}
        };

        // 🟡 Laufweg-Felder setzen
        for (int i = 0; i < laufwegKoordinaten.length; i++) {
            int x = laufwegKoordinaten[i][0];
            int y = laufwegKoordinaten[i][1];
            Feld f = new StandardFeld(new int[]{x, y});
            laufweg.add(f);
            felder[x][y] = f;
        }

        // 🔵 Startfelder zuweisen (angepasst auf laufwegKoordinaten)
        startfelder.put(0, laufweg.get(0));  // oben
        startfelder.put(1, laufweg.get(10)); // rechts
        startfelder.put(2, laufweg.get(20)); // unten
        startfelder.put(3, laufweg.get(30)); // links

        // 🔴 Haus- und Zielfelder initialisieren
        hausFelder.put("rot", erzeugeHausFelder("rot", 0));
        hausFelder.put("blau", erzeugeHausFelder("blau", 1));
        hausFelder.put("gruen", erzeugeHausFelder("gruen", 2));
        hausFelder.put("gelb", erzeugeHausFelder("gelb", 3));

        zielFelder.put("rot", erzeugeZielFelder("rot", 0));
        zielFelder.put("blau", erzeugeZielFelder("blau", 1));
        zielFelder.put("gruen", erzeugeZielFelder("gruen", 2));
        zielFelder.put("gelb", erzeugeZielFelder("gelb", 3));
    }

    private List<Feld> erzeugeHausFelder(String farbe, int index) {
        List<Feld> felder = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            felder.add(new HausFeld(new int[]{index, i}, farbe));
        }
        return felder;
    }

    private List<Feld> erzeugeZielFelder(String farbe, int index) {
        List<Feld> felder = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            felder.add(new ZielFeld(new int[]{index, i + 4}, farbe));
        }
        return felder;
    }

    public Feld getStartfeldFuerSpieler(int spielerId) {
        return startfelder.get(spielerId);
    }

    public List<Feld> getHausFelder(String farbe) {
        return hausFelder.getOrDefault(farbe.toLowerCase(), new ArrayList<>());
    }

    public List<Feld> getZielFelder(String farbe) {
        return zielFelder.getOrDefault(farbe.toLowerCase(), new ArrayList<>());
    }

    public Feld getLaufFeld(int index) {
        if (index >= 0 && index < laufweg.size()) {
            return laufweg.get(index);
        }
        return null;
    }

    public List<Feld> getLaufweg() {
        return laufweg;
    }

    public Spielfigur getFigurAufFeld(int x, int y) {
        if (x >= 0 && x < felder.length && y >= 0 && y < felder[0].length) {
            Feld feld = felder[x][y];
            return feld != null ? feld.getFigur() : null;
        }
        return null;
    }

    public int berechneNeuePosition(Spielfigur figur, int wurf) {
        int aktuellePos = figur.getPositionIndex();
        int startIndex = figur.getBesitzer().getStartIndex();
        int laufwegIndex = (aktuellePos + wurf) % 40;

        if (figur.getPositionIndex() < 40 && ueberschreitetZiel(figur, wurf)) {
            return -1; // Ziel überschritten
        }

        if (istZielbereich(figur, laufwegIndex)) {
            return laufwegIndex;
        }

        return laufwegIndex;
    }

    public boolean istZielbereich(Spielfigur figur, int neuePosition) {
        int zielStart = figur.getBesitzer().getZielStartIndex();
        return neuePosition >= zielStart && neuePosition < zielStart + 4;
    }

    public boolean ueberschreitetZiel(Spielfigur figur, int wurf) {
        int pos = figur.getPositionIndex();
        int zielStart = figur.getBesitzer().getZielStartIndex();
        int maxWeg = 39 - figur.getBesitzer().getStartIndex();
        int zielPos = pos + wurf - maxWeg - 1;
        return zielPos > 3;
    }

    public Spielfigur getZielFeld(Spieler spieler, int zielIndex) {
        int absZielPos = spieler.getZielStartIndex() + zielIndex;
        return this.getFigurAufFeld(absZielPos);
    }

    public Spielfigur getFigurAufFeld(int position) {
        if(position >= 0 && position < laufweg.size()) {
            return laufweg.get(position).getFigur();
        }
        return null;
    }

    public void setzeFigurAufFeld(Spielfigur figur, int positionIndex) {
        if (positionIndex < 0) {
            // Figur ist im Haus, kein Feld zu setzen
            return;
        }
        // Altes Feld leeren, falls Figur schon auf dem Spielfeld war
        if (figur.getPositionIndex() >= 0) {
            Feld alt = laufweg.get(figur.getPositionIndex());
            alt.setFigur(null);
        }

        // Neues Feld besetzen
        Feld feld = laufweg.get(positionIndex);
        feld.setFigur(figur);
        figur.setAktuellesFeld(feld);

        // Position aktualisieren!
        figur.setPositionIndex(positionIndex);
    }


    public void zeigeSpielfeldAn() {
        for (int y = 0; y < 11; y++) {
            for (int x = 0; x < 11; x++) {
                Feld feld = felder[x][y];
                if (feld == null) {
                    System.out.print("    ");
                } else if(feld.getFigur() != null) {
                    Spielfigur figur = feld.getFigur();
                    String farbCode = getFarbCode(figur.getFarbe());
                    System.out.print(farbCode + "[" + figur.getNummer() + "] " + ANSI_RESET);
                } else {
                    System.out.print(feld.toString());
                }
            }
            System.out.println();
        }
    }

    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_BLUE = "\u001B[34m";

    private String getFarbCode(String farbe) {
        switch (farbe.toLowerCase()) {
            case "rot": return ANSI_RED;
            case "gruen": return ANSI_GREEN;
            case "gelb": return ANSI_YELLOW;
            case "blau": return ANSI_BLUE;
            default: return ANSI_RESET;
        }
    }
}
