/**
 * SpielController
 * <p>
 * Verantwortlich: Hendrik Wenau
 * Mitwirkend: Jonas Schick
 */

package de.hsos.sq.madn.controller;

import de.hsos.sq.madn.controller.io.UserIo;
import de.hsos.sq.madn.model.*;

import java.util.List;

public class SpielController {
    private final Spiel spiel;
    private final Spielfeld spielfeld;
    private final ZugController zugController;
    private final UserIo io;
    private final Wuerfel wuerfel;

    public SpielController(Spiel spiel, ZugController zugController, UserIo io) {
        this.spiel = spiel;
        this.spielfeld = spiel.getSpielfeld();
        this.zugController = zugController;
        this.io = io;
        this.wuerfel = new Wuerfel();
    }

    /**
     * Führt genau eine Spieler-Runde aus.
     *
     * @return Gibt true zurück, wenn das Spiel endet.
     */
    public boolean playOneTurn() {
        Spieler aktuellerSpieler = spiel.getAktuellerSpieler();
        io.show("\n---------------------------------------------------");
        io.show("Spieler: " + aktuellerSpieler.getFarbe() + " ist am Zug.");

        int versuche = aktuellerSpieler.getFiguren().stream().allMatch(Spielfigur::istImHaus) ? 3 : 1;
        int wurf = 0;
        boolean zugMoeglich = false;

        for (int i = 0; i < versuche; i++) {
            wurf = wuerfel.wuerfeln();
            io.show("Wurf " + (i + 1) + ": " + wurf);
            if (Regelwerk.istZugMoeglich(spielfeld, aktuellerSpieler, wurf)) {
                zugMoeglich = true;
                break;
            }
        }

        if (!zugMoeglich) {
            io.show("Kein gültiger Zug möglich.");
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
            io.show("");
            int index = io.chooseFigureIndex(figuren);
            Spielfigur ausgewaehlteFigur = figuren.get(index);

            boolean ok;
            if (ausgewaehlteFigur.istImHaus() || ausgewaehlteFigur.istImZiel()) {
                ok = zugController.setzeFigurAusHaus(aktuellerSpieler, ausgewaehlteFigur, wurf);
                io.show(ok ? "Figur aus dem Haus gesetzt." : "Das war nicht erlaubt.");
            } else {
                ok = zugController.zieheFigur(aktuellerSpieler, ausgewaehlteFigur, wurf);
                io.show(ok ? "Figur bewegt: " + positionAlsString(ausgewaehlteFigur) : "Zug war nicht möglich.");
            }

            if (!ok) {
                // erneute Auswahl
                continue;
            }

            // Gewinn?
            if (zugController.hatSpielerGewonnen(aktuellerSpieler)) {
                io.show("Spieler " + aktuellerSpieler.getFarbe() + " hat GEWONNEN!");
                return true; // Spiel endet
            }

            // Bonuswurf?
            if (wurf == 6) {
                wurf = wuerfel.wuerfeln();
                io.show("Bonuswurf nach 6: " + wurf);
                if (!Regelwerk.istZugMoeglich(spielfeld, aktuellerSpieler, wurf)) {
                    io.show("Kein gültiger Zug mit Bonuswurf möglich.");
                    spiel.naechsterSpieler();
                    return false;
                }
            } else {
                spiel.naechsterSpieler();
                return false;
            }
        }
    }

    /**
     * Gibt die Position der Spielfigur als String zurück
     *
     * @param spielfigur Spielfigur
     * @return Position der Spielfigur
     */
    private String positionAlsString(Spielfigur spielfigur) {
        if (spielfigur.istImHaus()) return "Im Haus";
        if (spielfigur.istImZiel()) return "Im Ziel";
        return "Position " + spielfeld.getFigurPosition(spielfigur.getAktuellesFeld());
    }
}
