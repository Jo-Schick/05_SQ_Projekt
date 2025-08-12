/**
 * Spielfeld des „Mensch ärgere dich nicht“-Spiels.
 * <p>
 * Verantwortlichkeiten:
 * - Hält die 11×11-Feldmatrix, den zyklischen Laufweg (40 Felder),
 * sowie je Farbe die Haus- und Zielspur.
 * - Liefert Startfelder je Farbe und berechnet Zielfelder/Bewegungen.
 * - Bietet eine einfache Konsolenvisualisierung.
 * <p>
 * Design-Notizen:
 * - Das Brett ist statisch kodiert: Koordinaten für Laufweg, Haus- und Zielspuren
 * sind fix hinterlegt (Board bleibt für alle Spiele identisch).
 * - Startfelder je Farbe verweisen auf Elemente des Laufwegs (Index: ROT=0, BLAU=10,
 * GELB=20, GRUEN=30).
 * <p>
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

package de.hsos.sq.madn.model;

import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.model.feld.HausFeld;
import de.hsos.sq.madn.model.feld.StandardFeld;
import de.hsos.sq.madn.model.feld.ZielFeld;
import de.hsos.sq.madn.util.Farbe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Spielfeld {
    private static final String ANSI_RESET = "\u001B[0m";
    private final Feld[][] felder;
    private final List<Feld> laufweg;
    private final Map<Farbe, List<Feld>> hausFelder;
    private final Map<Farbe, List<Feld>> zielFelder;
    private final Map<Farbe, Feld> startfelder;

    public Spielfeld() {
        this.felder = new Feld[11][11];
        this.laufweg = new ArrayList<>();
        this.hausFelder = new HashMap<>();
        this.zielFelder = new HashMap<>();
        this.startfelder = new HashMap<>();
        initialisiereSpielfeld();
    }

    private void initialisiereSpielfeld() {
        int[][] laufwegKoordinaten = {
                {0, 4},
                {1, 4},
                {2, 4},
                {3, 4},
                {4, 4}, {4, 3}, {4, 2}, {4, 1}, {4, 0},
                {5, 0},
                {6, 0}, {6, 1}, {6, 2}, {6, 3}, {6, 4},
                {7, 4},
                {8, 4},
                {9, 4},
                {10, 4}, {10, 5}, {10, 6},
                {9, 6},
                {8, 6},
                {7, 6},
                {6, 6}, {6, 7}, {6, 8}, {6, 9}, {6, 10},
                {5, 10},
                {4, 10}, {4, 9}, {4, 8}, {4, 7}, {4, 6},
                {3, 6},
                {2, 6},
                {1, 6},
                {0, 6}, {0, 5}
        };

        for (int i = 0; i < laufwegKoordinaten.length; i++) {
            int x = laufwegKoordinaten[i][0];
            int y = laufwegKoordinaten[i][1];
            Feld f = new StandardFeld(new int[]{x, y});
            laufweg.add(f);
            felder[x][y] = f;
        }

        // nach dem Aufbau des Laufwegs:
        startfelder.put(Farbe.ROT, laufweg.get(0)); // Links
        startfelder.put(Farbe.BLAU, laufweg.get(10)); // Oben
        startfelder.put(Farbe.GELB, laufweg.get(20)); // Rechts
        startfelder.put(Farbe.GRUEN, laufweg.get(30)); // Unten

        felder[0][4] = startfelder.get(Farbe.ROT); // Links
        felder[6][0] = startfelder.get(Farbe.BLAU); // Oben
        felder[10][6] = startfelder.get(Farbe.GELB); // Rechts
        felder[4][10] = startfelder.get(Farbe.GRUEN); // Unten

        // Haus- und Zielfelder initialisieren
        hausFelder.put(Farbe.ROT, erzeugeHausFelder(Farbe.ROT));
        hausFelder.put(Farbe.BLAU, erzeugeHausFelder(Farbe.BLAU));
        hausFelder.put(Farbe.GRUEN, erzeugeHausFelder(Farbe.GRUEN));
        hausFelder.put(Farbe.GELB, erzeugeHausFelder(Farbe.GELB));

        zielFelder.put(Farbe.ROT, erzeugeZielFelder(Farbe.ROT));
        zielFelder.put(Farbe.BLAU, erzeugeZielFelder(Farbe.BLAU));
        zielFelder.put(Farbe.GRUEN, erzeugeZielFelder(Farbe.GRUEN));
        zielFelder.put(Farbe.GELB, erzeugeZielFelder(Farbe.GELB));
    }

    private List<Feld> erzeugeHausFelder(Farbe farbe) {
        List<Feld> felderListe = new ArrayList<>();
        int[][] koordinaten;

        switch (farbe) {
            case Farbe.ROT: // Oben Links
                koordinaten = new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 1}};
                break;
            case Farbe.GRUEN: // Unten Links
                koordinaten = new int[][]{{0, 9}, {0, 10}, {1, 9}, {1, 10}};
                break;
            case Farbe.BLAU: // Oben Rechts
                koordinaten = new int[][]{{9, 0}, {9, 1}, {10, 0}, {10, 1}};
                break;
            case Farbe.GELB: // Unten Rechts
                koordinaten = new int[][]{{9, 9}, {9, 10}, {10, 9}, {10, 10}};
                break;
            default:
                koordinaten = new int[0][0];
                break;
        }

        for (int i = 0; i < koordinaten.length; i++) {
            int[] pos = koordinaten[i];
            HausFeld feld = new HausFeld(pos, farbe);
            felder[pos[0]][pos[1]] = feld;
            felderListe.add(feld);
        }

        return felderListe;
    }

    private List<Feld> erzeugeZielFelder(Farbe farbe) {
        List<Feld> felderListe = new ArrayList<>();
        int[][] zielKoordinaten;

        switch (farbe) {
            case Farbe.ROT: // Links
                zielKoordinaten = new int[][]{{1, 5}, {2, 5}, {3, 5}, {4, 5}};
                break;
            case Farbe.BLAU: // Oben
                zielKoordinaten = new int[][]{{5, 1}, {5, 2}, {5, 3}, {5, 4}};
                break;
            case Farbe.GELB: // Rechts
                zielKoordinaten = new int[][]{{9, 5}, {8, 5}, {7, 5}, {6, 5}};
                break;
            case Farbe.GRUEN: // Unten
                zielKoordinaten = new int[][]{{5, 9}, {5, 8}, {5, 7}, {5, 6}};
                break;
            default:
                zielKoordinaten = new int[0][0];
                break;
        }

        for (int[] pos : zielKoordinaten) {
            ZielFeld feld = new ZielFeld(pos, farbe);
            felder[pos[0]][pos[1]] = feld;
            felderListe.add(feld);
        }

        return felderListe;
    }

    public Feld getStartfeld(Farbe farbe) {
        return startfelder.get(farbe);
    }

    public List<Feld> getHausFelder(Farbe farbe) {
        return hausFelder.getOrDefault(farbe, new ArrayList<>());
    }

    public List<Feld> getZielFelder(Farbe farbe) {
        return zielFelder.getOrDefault(farbe, new ArrayList<>());
    }

    public List<Feld> getLaufweg() {
        return laufweg;
    }

    public int getFigurPosition(Feld feld) {
        return laufweg.indexOf(feld);
    }

    public Feld berechneNeuePosition(Spielfigur figur, int wurf) {
        Feld aktuellesFeld = figur.getAktuellesFeld();
        int bewegteFelder = figur.getBewegteFelder();
        int neueBewegteFelder = bewegteFelder + wurf;
        Farbe farbe = figur.getFarbe();
        List<Feld> zielFelderSpieler = zielFelder.get(farbe);

        // Fall 1: Figur ist im Ziel → kann weiter in den Zielbereich laufen
        if (istZielbereich(figur, aktuellesFeld)) {
            int aktuellerZielIndex = zielFelderSpieler.indexOf(aktuellesFeld);
            int neuerZielIndex = aktuellerZielIndex + wurf;

            if (neuerZielIndex >= zielFelderSpieler.size()) {
                return null; // außerhalb des Zielbereichs
            }

            Feld zielFeld = zielFelderSpieler.get(neuerZielIndex);
            return (zielFeld.getFigur() == null) ? zielFeld : null;
        }

        // Fall 2: Bewegung endet im Zielbereich (ab 40)
        if (bewegteFelder < 40 && neueBewegteFelder >= 40) {
            int zielIndex = neueBewegteFelder - 40;

            if (zielIndex >= zielFelderSpieler.size()) {
                return null; // zu weit für Ziel
            }

            Feld zielFeld = zielFelderSpieler.get(zielIndex);
            return (zielFeld.getFigur() == null) ? zielFeld : null;
        }

        // Fall 3: Bewegung auf dem Laufweg
        int neueIndex = (getFigurPosition(aktuellesFeld) + wurf) % laufweg.size();
        Feld neuesFeld = laufweg.get(neueIndex);
        return neuesFeld;
    }

    public boolean istZielbereich(Spielfigur figur, Feld feld) {
        return zielFelder.get(figur.getFarbe()).contains(feld);
    }

    public boolean ueberschreitetZiel(Spielfigur figur, int wurf) {
        int bewegt = figur.getBewegteFelder();
        return bewegt < 40 && (bewegt + wurf) > 43; // weil Ziel hat max. 4 Felder (0-3)
    }

    public void zeigeSpielfeldAn() {
        System.out.println();
        for (int y = 0; y < 11; y++) {
            for (int x = 0; x < 11; x++) {
                Feld feld = felder[x][y];
                if (feld == null) {
                    System.out.print("    ");
                } else if (feld.getFigur() != null) {
                    Spielfigur figur = feld.getFigur();
                    String farbCode = figur.getFarbe().getAnsiCode();
                    System.out.print(farbCode + "[" + figur.getNummer() + "] " + ANSI_RESET);
                } else {
                    if (feld instanceof ZielFeld) {
                        String farbcode = ((ZielFeld) feld).getFarbe().getAnsiCode();
                        System.out.printf("%-4s", farbcode + " ZF " + ANSI_RESET);
                    } else if (feld instanceof HausFeld) {
                        String farbcode = ((HausFeld) feld).getFarbe().getAnsiCode();
                        System.out.printf("%-4s", farbcode + " HF " + ANSI_RESET);
                    }
                    System.out.print(feld);
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}
