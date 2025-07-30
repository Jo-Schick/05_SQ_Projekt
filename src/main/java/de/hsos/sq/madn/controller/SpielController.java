package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;
import java.util.Scanner;

public class SpielController {
    private Spiel spiel;
    private ZugController zugController;

    public SpielController(Spiel spiel) {
        this.spiel = spiel;
        this.zugController = new ZugController(spiel);
    }

    public void spielStarten() {
        Scanner scanner = new Scanner(System.in);
        boolean spielLaeuft = true;

        while (spielLaeuft) {
            Spieler aktuellerSpieler = spiel.getAktuellerSpieler();
            System.out.println("\n---------------------------------------------------");
            System.out.println("🔴 Spieler: " + aktuellerSpieler.getFarbe() + " ist am Zug.");

            int versuche = 1;
            boolean zugGemacht = false;
            int wurf = 0;

            // Prüfen, ob alle Figuren im Haus sind -> bis zu 3 Würfe erlaubt
            boolean alleImHaus = aktuellerSpieler.getFiguren().stream().allMatch(Spielfigur::istImHaus);
            if (alleImHaus) {
                versuche = 3;
                System.out.println("🎲 Alle Figuren im Haus. Du darfst bis zu 3-mal würfeln.");
            }

            // Würfeln und prüfen, ob ein Zug möglich ist
            for (int i = 0; i < versuche; i++) {
                wurf = zugController.wuerfeln();
                System.out.println("🎲 Wurf " + (i + 1) + ": " + wurf);

                if (zugController.regelwerk.istZugMoeglich(aktuellerSpieler, wurf, spiel.getSpielfeld())) {
                    zugGemacht = true;
                    break;
                }
            }

            if (zugGemacht) {
                List<Spielfigur> figuren = aktuellerSpieler.getFiguren();

                System.out.println("Verfügbare Figuren:");
                for (int i = 0; i < figuren.size(); i++) {
                    Spielfigur f = figuren.get(i);
                    System.out.println(i + ": Figur [" + positionAlsString(f) + "]");
                }

                int index = wahlDerFigur(scanner, figuren.size());

                Spielfigur gewaehlteFigur = figuren.get(index);

                if (gewaehlteFigur.istImHaus()) {
                    zugGemacht = zugController.setzeFigurAusHaus(aktuellerSpieler, gewaehlteFigur, wurf);
                    System.out.println(zugGemacht ? "🚶 Figur aus dem Haus gesetzt." : "❌ Das war nicht erlaubt.");
                } else {
                    zugGemacht = zugController.zieheFigur(aktuellerSpieler, gewaehlteFigur, wurf);
                    System.out.println(zugGemacht ? "➡️ Figur bewegt." : "❌ Zug war nicht möglich.");
                }
            } else {
                System.out.println("⛔ Kein gültiger Zug möglich.");
            }

            // Prüfen ob Spieler gewonnen hat
            if (zugController.hatSpielerGewonnen(aktuellerSpieler)) {
                System.out.println("🏆 Spieler " + aktuellerSpieler.getFarbe() + " hat GEWONNEN! 🎉");
                spielLaeuft = false;
            } else {
                // Wenn Wurf nicht 6 oder kein Zug gemacht wurde, Spieler wechseln
                if (wurf != 6 || !zugGemacht) {
                    spiel.naechsterSpieler();
                } else {
                    System.out.println("🎉 Du darfst noch einmal würfeln!");
                }
            }
        }
        scanner.close();
    }

    private int wahlDerFigur(Scanner scanner, int maxIndex) {
        int index = -1;
        while (true) {
            System.out.print("Welche Figur soll gezogen werden? Gib die Nummer ein: ");
            if (scanner.hasNextInt()) {
                index = scanner.nextInt();
                scanner.nextLine();
                if (index >= 0 && index < maxIndex) {
                    break;
                } else {
                    System.out.println("Ungültige Nummer. Bitte versuche es nochmal.");
                }
            } else {
                System.out.println("Bitte eine gültige Zahl eingeben.");
                scanner.nextLine(); // Eingabe verwerfen
            }
        }
        return index;
    }

    private String positionAlsString(Spielfigur f) {
        if (f.istImHaus()) return "Im Haus";
        if (f.istImZiel()) return "Im Ziel";
        return "Position " + f.getPositionIndex();
    }
}
