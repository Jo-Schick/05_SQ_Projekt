/**
 * SpielController
 * <p>
 * Verantwortlich für die Steuerung des Spielablaufs einer einzelnen Spieler-Runde
 * im Spiel "Mensch ärgere Dich nicht".
 * <p>
 * Aufgaben:
 * - Steuert den Ablauf eines Spielerzuges (Würfeln, Zugauswahl, Ausführen).
 * - Interagiert mit der Benutzeroberfläche (UserIo) und dem ZugController.
 * - Prüft über das Regelwerk, ob Züge möglich sind.
 * - Verwaltet Bonuswürfe und Spielende.
 * <p>
 * Design:
 * - Nutzt Komposition: hält Referenzen auf Spiel, ZugController und UserIo.
 * - Enthält Spiellogik für eine einzelne Runde (Methode `playOneTurn()`).
 * - Hauptlogik ist in einer Schleife, die Züge und Bonuswürfe verwaltet.
 * <p>
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.controller.io.UserIo;
import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;

public class SpielController {
    private final Spiel spiel;
    private final Spielfeld spielfeld;
    private final ZugController zugController;
    private final UserIo io;

    public SpielController(Spiel spiel, ZugController zugController, UserIo io) {
        this.spiel = spiel;
        this.spielfeld = spiel.getSpielfeld();
        this.zugController = zugController;
        this.io = io;
    }

    /**
     * Führt genau EINE Spieler-Runde aus. Gibt true zurück, wenn das Spiel endet.
     */
    public boolean playOneTurn() {
        Spieler aktuellerSpieler = spiel.getAktuellerSpieler();
        io.show("\n---------------------------------------------------");
        io.show("🔴 Spieler: " + aktuellerSpieler.getFarbe() + " ist am Zug.");

        int versuche = aktuellerSpieler.getFiguren().stream().allMatch(Spielfigur::istImHaus) ? 3 : 1;
        int wurf = 0;
        boolean zugMoeglich = false;

        for (int i = 0; i < versuche; i++) {
            wurf = zugController.wuerfeln();
            io.show("🎲 Wurf " + (i + 1) + ": " + wurf);
            if (Regelwerk.istZugMoeglich(spielfeld, aktuellerSpieler, wurf)) {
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
            List<Spielfigur> figuren = aktuellerSpieler.getFiguren();
            spielfeld.zeigeSpielfeldAn();

            for (int i = 0; i < figuren.size(); i++) {
                Spielfigur f = figuren.get(i);
                io.show(i + ": Figur [" + positionAlsString(f) + "]");
            }

            int index = io.chooseFigureIndex(figuren);
            Spielfigur ausgewaehlteFigur = figuren.get(index);

            boolean ok;
            if (ausgewaehlteFigur.istImHaus() || ausgewaehlteFigur.istImZiel()) {
                ok = zugController.setzeFigurAusHaus(aktuellerSpieler, ausgewaehlteFigur, wurf);
                io.show(ok ? "🚶 Figur aus dem Haus gesetzt." : "❌ Das war nicht erlaubt.");
            } else {
                ok = zugController.zieheFigur(aktuellerSpieler, ausgewaehlteFigur, wurf);
                io.show(ok ? "➡️ Figur bewegt: " + positionAlsString(ausgewaehlteFigur) : "❌ Zug war nicht möglich.");
            }

            if (!ok) {
                // erneute Auswahl
                continue;
            }

            // Gewinn?
            if (zugController.hatSpielerGewonnen(aktuellerSpieler)) {
                io.show("🏆 Spieler " + aktuellerSpieler.getFarbe() + " hat GEWONNEN! 🎉");
                return true; // Spiel endet
            }

            // Bonuswurf?
            if (wurf == 6) {
                wurf = zugController.wuerfeln();
                io.show("🎲 Bonuswurf nach 6: " + wurf);
                if (!Regelwerk.istZugMoeglich(spielfeld, aktuellerSpieler, wurf)) {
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
        return "Position " + spielfeld.getFigurPosition(f.getAktuellesFeld());
    }
}