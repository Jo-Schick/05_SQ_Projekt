package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;
import java.util.Scanner;

public class SpielController {
    private final Spiel spiel;
    private final ZugController zugController;

    public SpielController(Spiel spiel) {
        this.spiel = spiel;
        this.zugController = new ZugController(spiel);
    }

    public SpielController(Spiel spiel, ZugController zugController) {
        this.spiel = spiel;
        this.zugController = zugController;
    }

    public void spielStarten() {
        Scanner scanner = new Scanner(System.in);
        boolean spielLaeuft = true;

        while (spielLaeuft) {
            Spieler aktuellerSpieler = spiel.getAktuellerSpieler();
            System.out.println("\n---------------------------------------------------");
            System.out.println("🔴 Spieler: " + aktuellerSpieler.getFarbe() + " ist am Zug.");

            // Wenn alle Figuren im Haus sind, darf 3 mal gewürfelt werden, sonst nur 1 mal
            int versuche = aktuellerSpieler.getFiguren().stream().allMatch(Spielfigur::istImHaus) ? 3 : 1;
            int wurf = 0;
            boolean zugGemacht = false;

            for (int i = 0; i < versuche; i++) {
                wurf = zugController.wuerfeln();
                System.out.println("🎲 Wurf " + (i + 1) + ": " + wurf);
                if (Regelwerk.istZugMoeglich(aktuellerSpieler, wurf, spiel.getSpielfeld())) {
                    zugGemacht = true;
                    break;
                }
            }

            if (!zugGemacht) {
                System.out.println("⛔ Kein gültiger Zug möglich.");
                spiel.naechsterSpieler();
                continue;
            }

            boolean weitereAktionMoeglich = true;
            while (weitereAktionMoeglich) {
                List<Spielfigur> figuren = aktuellerSpieler.getFiguren();
                spiel.getSpielfeld().zeigeSpielfeldAn();

                System.out.println("Verfügbare Figuren:");
                for (int i = 0; i < figuren.size(); i++) {
                    Spielfigur f = figuren.get(i);
                    System.out.println(i + ": Figur [" + positionAlsString(f) + "]");
                }

                int index = wahlDerFigur(scanner, figuren.size());
                Spielfigur gewaehlteFigur = figuren.get(index);

                boolean zugErfolgreich;
                if (gewaehlteFigur.istImHaus() || gewaehlteFigur.istImZiel()) {
                    zugErfolgreich = zugController.setzeFigurAusHaus(aktuellerSpieler, gewaehlteFigur, wurf);
                    System.out.println(zugErfolgreich ? "🚶 Figur aus dem Haus gesetzt." : "❌ Das war nicht erlaubt.");
                } else {
                    zugErfolgreich = zugController.zieheFigur(aktuellerSpieler, gewaehlteFigur, wurf);
                    System.out.println(zugErfolgreich ? "➡️ Figur bewegt auf: " + positionAlsString(gewaehlteFigur) : "❌ Zug war nicht möglich.");
                }

                if (zugErfolgreich) {
                    // Spieler hat gewonnen?
                    if (zugController.hatSpielerGewonnen(aktuellerSpieler)) {
                        System.out.println("🏆 Spieler " + aktuellerSpieler.getFarbe() + " hat GEWONNEN! 🎉");
                        spielLaeuft = false;
                        break;
                    }

                    // Bonuswurf bei 6
                    if (wurf == 6) {
                        wurf = zugController.wuerfeln();
                        System.out.println("🎲 Bonuswurf nach 6: " + wurf);

                        if (!Regelwerk.istZugMoeglich(aktuellerSpieler, wurf, spiel.getSpielfeld())) {
                            System.out.println("⛔ Kein gültiger Zug mit Bonuswurf möglich.");
                            spiel.naechsterSpieler();
                            break;
                        }
                        // Neue Auswahl mit Bonuswurf möglich
                        continue;
                    } else {
                        // Kein Bonus, nächster Spieler
                        spiel.naechsterSpieler();
                        break;
                    }

                } else {
                    // Ungültiger Zug, nochmal Figur wählen
                    continue;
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
        return "Position " + spiel.getSpielfeld().getFigurPosition(f.getAktuellesFeld());
    }
}
