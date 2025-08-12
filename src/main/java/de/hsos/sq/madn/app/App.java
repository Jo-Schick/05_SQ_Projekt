/**
 * Anwendungseinstieg
 * Startet das Spielbrett, legt vier Standard-Spieler an und lässt
 * den Spielcontroller rundenweise laufen, bis ein Sieger feststeht.
 * <p>
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

package de.hsos.sq.madn.app;

import de.hsos.sq.madn.controller.SpielController;
import de.hsos.sq.madn.controller.ZugController;
import de.hsos.sq.madn.controller.io.ConsoleIo;
import de.hsos.sq.madn.controller.io.UserIo;
import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.model.Wuerfel;
import de.hsos.sq.madn.util.Farbe;

import java.util.List;

public class App {
    public static void main(String[] args) {

        Spielfeld spielfeld = new Spielfeld();
        List<Spieler> spieler = List.of(
                new Spieler("Alice", Farbe.ROT),
                new Spieler("Bob", Farbe.BLAU),
                new Spieler("Carol", Farbe.GELB),
                new Spieler("Dave", Farbe.GRUEN)
        );
        Spiel spiel = new Spiel(spieler, spielfeld);
        ZugController zugController = new ZugController(spiel);
        UserIo io = new ConsoleIo();
        SpielController controller = new SpielController(spiel, zugController, io);

        boolean ende = false;
        while (!ende) {
            ende = controller.playOneTurn();
        }
    }
}
