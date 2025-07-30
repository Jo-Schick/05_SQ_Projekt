package de.hsos.sq.madn.model;

import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.model.feld.StandardFeld;
import de.hsos.sq.madn.model.feld.ZielFeld;
import de.hsos.sq.madn.model.feld.HausFeld;

import java.util.*;

public class Spielfeld {
    private Feld[][] felder;
    private List<Feld> laufweg;
    private Map<String, List<Feld>> hausFelder;
    private Map<String, List<Feld>> zielFelder;
    private Map<Integer, Feld> startfelder;

    public Spielfeld() {
        this.felder = new Feld[11][11]; // Beispielgröße
        this.laufweg = new ArrayList<>();
        this.hausFelder = new HashMap<>();
        this.zielFelder = new HashMap<>();
        this.startfelder = new HashMap<>();
        initialisiereSpielfeld();
    }

    private void initialisiereSpielfeld() {
        // Laufweg erstellen (vereinfachtes Beispiel, du kannst deinen echten Pfad hier einbauen)
        for (int i = 0; i < 40; i++) {
            Feld f = new StandardFeld(new int[]{i, 0});
            laufweg.add(f);
        }

        // Startfelder (Anfangsposition jedes Spielers im Laufweg)
        startfelder.put(0, laufweg.get(0));
        startfelder.put(1, laufweg.get(10));
        startfelder.put(2, laufweg.get(20));
        startfelder.put(3, laufweg.get(30));

        // Haus- und Zielfelder initialisieren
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

        // Prüfen ob Zielbereich erreicht
        if (figur.getPositionIndex() < 40 && ueberschreitetZiel(figur, wurf)) {
            return -1; // ungültige Bewegung (Ziel überschritten)
        }

        if (istZielbereich(figur, laufwegIndex)) {
            return laufwegIndex; // Zielbereich-Index (z. B. 0–3 für Spieler)
        }

        return laufwegIndex;
    }

    public boolean istZielbereich(Spielfigur figur, int neuePosition) {
        int zielStart = figur.getBesitzer().getZielStartIndex(); // z. B. 100, 110, 120, 130
        return neuePosition >= zielStart && neuePosition < zielStart + 4;
    }

    public boolean ueberschreitetZiel(Spielfigur figur, int wurf) {
        int pos = figur.getPositionIndex(); // z. B. 37 (Laufweg), 102 (Ziel)
        int zielStart = figur.getBesitzer().getZielStartIndex();

        int maxWeg = 39 - figur.getBesitzer().getStartIndex();
        int zielPos = pos + wurf - maxWeg - 1;

        return zielPos > 3; // Zielbereich hat nur 4 Felder (0–3)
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

    public void zeigeSpielfeldAn() {
        for (int y = 0; y < felder[0].length; y++) {
            StringBuilder zeile = new StringBuilder();
            for (int x = 0; x < felder.length; x++) {
                Feld feld = felder[x][y];  // Nutze das bereits initialisierte Feld!
                if (feld == null) {
                    zeile.append("[  ] "); // z.B. leeres Feld
                } else {
                    zeile.append(zeichneFeld(feld));
                }
                System.out.println(zeile.toString() + FarbCodes.RESET);
            }
        }
    }

    private String zeichneFeld(Feld feld) {
        String text;
        String farbCode = FarbCodes.WEISS;

        if (feld.getFigur() != null) {
            Spielfigur figur = feld.getFigur();
            String farbe = figur.getBesitzer().getFarbe();
            farbCode = FarbCodes.getColorForFarbe(farbe);
            int nummer = figur.getNummer(); // Oder wie du Figuren nummerierst
            text = String.format("F%d", nummer);
        } else if (feld instanceof HausFeld) {
            HausFeld hf = (HausFeld) feld;
            farbCode = FarbCodes.getColorForFarbe(hf.getFarbe());
            text = "H ";
        } else if (feld instanceof ZielFeld) {
            ZielFeld zf = (ZielFeld) feld;
            farbCode = FarbCodes.getColorForFarbe(zf.getFarbe());
            text = "Z ";
        } else {
            text = "[ ] ";
        }

        // Feste Breite 3 Zeichen
        return farbCode + String.format("%-3s", text) + FarbCodes.RESET;
    }


}
