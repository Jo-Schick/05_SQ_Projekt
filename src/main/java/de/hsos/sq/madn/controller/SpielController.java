package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.controller.io.UserIo;
import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;

public class SpielController {
    private final Spiel spiel;
    private final ZugController zugController;
    private final UserIo io;

    public SpielController(Spiel spiel, ZugController zugController, UserIo io) {
        this.spiel = spiel;
        this.zugController = zugController;
        this.io = io;
    }

    /** Führt genau EINE Spieler-Runde aus. Gibt true zurück, wenn das Spiel endet. */
    public boolean playOneTurn() {
        Spieler s = spiel.getAktuellerSpieler();
        io.show("\n---------------------------------------------------");
        io.show("🔴 Spieler: " + s.getFarbe() + " ist am Zug.");

        int versuche = s.getFiguren().stream().allMatch(Spielfigur::istImHaus) ? 3 : 1;
        int wurf = 0;
        boolean zugMoeglich = false;

        for (int i = 0; i < versuche; i++) {
            wurf = zugController.wuerfeln();
            io.show("🎲 Wurf " + (i + 1) + ": " + wurf);
            if (Regelwerk.istZugMoeglich(spiel.getSpielfeld(), s, wurf)) {
                zugMoeglich = true;
                break;
            }
        }

        if (!zugMoeglich) {
            io.show("⛔ Kein gültiger Zug möglich.");
            spiel.naechsterSpieler();
            return false;
        }

        // Auswahl & Ausführung eines Zugs
        while (true) {
            List<Spielfigur> figuren = s.getFiguren();
            spiel.getSpielfeld().zeigeSpielfeldAn();

            for (int i = 0; i < figuren.size(); i++) {
                Spielfigur f = figuren.get(i);
                io.show(i + ": Figur [" + positionAlsString(f) + "]");
            }

            int index = io.chooseFigureIndex(figuren);
            Spielfigur gew = figuren.get(index);

            boolean ok;
            if (gew.istImHaus() || gew.istImZiel()) {
                ok = zugController.setzeFigurAusHaus(s, gew, wurf);
                io.show(ok ? "🚶 Figur aus dem Haus gesetzt." : "❌ Das war nicht erlaubt.");
            } else {
                ok = zugController.zieheFigur(s, gew, wurf);
                io.show(ok ? "➡️ Figur bewegt: " + positionAlsString(gew) : "❌ Zug war nicht möglich.");
            }

            if (!ok) {
                // erneute Auswahl
                continue;
            }

            // Gewinn?
            if (zugController.hatSpielerGewonnen(s)) {
                io.show("🏆 Spieler " + s.getFarbe() + " hat GEWONNEN! 🎉");
                return true; // Spiel endet
            }

            // Bonuswurf?
            if (wurf == 6) {
                wurf = zugController.wuerfeln();
                io.show("🎲 Bonuswurf nach 6: " + wurf);
                if (!Regelwerk.istZugMoeglich(spiel.getSpielfeld(), s, wurf)) {
                    io.show("⛔ Kein gültiger Zug mit Bonuswurf möglich.");
                    spiel.naechsterSpieler();
                    return false;
                }
                // mit Bonuswurf erneut Figur wählen
                continue;
            } else {
                spiel.naechsterSpieler();
                return false;
            }
        }
    }

    private String positionAlsString(Spielfigur f) {
        if (f.istImHaus()) return "Im Haus";
        if (f.istImZiel()) return "Im Ziel";
        return "Position " + spiel.getSpielfeld().getFigurPosition(f.getAktuellesFeld());
    }
}