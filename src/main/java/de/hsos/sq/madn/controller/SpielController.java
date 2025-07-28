package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;
import java.util.Optional;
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

            boolean alleImHaus = aktuellerSpieler.getFiguren().stream().allMatch(Spielfigur::istImHaus);
            if (alleImHaus) {
                versuche = 3;
                System.out.println("🎲 Alle Figuren im Haus. Du darfst bis zu 3-mal würfeln.");
            }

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
                    System.out.println(i + ": Figur [" + (f.istImHaus() ? "Im Haus" : "Position " + f.getPosition()) + "]");
                }

                System.out.print("Welche Figur soll gezogen werden? Gib die Nummer ein: ");
                int index = scanner.nextInt();
                scanner.nextLine();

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

            if (zugController.hatSpielerGewonnen(aktuellerSpieler)) {
                System.out.println("🏆 Spieler " + aktuellerSpieler.getFarbe() + " hat GEWONNEN! 🎉");
                spielLaeuft = false;
            } else {
                if (wurf != 6 || !zugGemacht) {
                    spiel.naechsterSpieler();
                } else {
                    System.out.println("🎉 Du darfst noch einmal würfeln!");
                }
            }
        }
        scanner.close();
    }

}
