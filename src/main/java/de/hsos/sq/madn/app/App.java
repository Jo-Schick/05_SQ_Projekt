package de.hsos.sq.madn.app;

import de.hsos.sq.madn.controller.SpielController;
import de.hsos.sq.madn.controller.ZugController;
import de.hsos.sq.madn.controller.io.ConsoleIo;
import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.util.Farbe;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        Spielfeld spielfeld = new Spielfeld();
        List<Spieler> spieler = List.of(
                new Spieler("Alice", Farbe.ROT),
                new Spieler("Bob",   Farbe.BLAU),
                new Spieler("Carol", Farbe.GELB),
                new Spieler("Dave", Farbe.GRUEN)
        );
        var spiel = new Spiel(spieler, spielfeld);
        var zug = new ZugController(spiel);
        var io = new ConsoleIo();
        var controller = new SpielController(spiel, zug, io);

        boolean ende = false;
        while (!ende) {
            ende = controller.playOneTurn();
        }
    }
}
