/**
 * Anwendungseinstieg
 * <p>
 * Verantwortlich: Jonas Schick
 * Mitwirkend: Hendrik Wenau
 */

package de.hsos.sq.madn.app;

import de.hsos.sq.madn.controller.SpielController;
import de.hsos.sq.madn.controller.ZugController;
import de.hsos.sq.madn.controller.io.ConsoleIo;
import de.hsos.sq.madn.controller.io.UserIo;
import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.util.Farbe;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        Spielfeld spielfeld = new Spielfeld();

        ArrayList<Spieler> spieler = new ArrayList<>();
        spieler.add(new Spieler("Alice", Farbe.ROT));
        spieler.add(new Spieler("Bob", Farbe.BLAU));
        spieler.add(new Spieler("Carol", Farbe.GELB));
        spieler.add(new Spieler("Dave", Farbe.GRUEN));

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
