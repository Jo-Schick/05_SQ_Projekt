package de.hsos.sq.madn.app;

import de.hsos.sq.madn.controller.SpielController;
import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.util.Farbe;

import java.util.ArrayList;

public class App {

    private static Spiel spiel;

    public static void main(String[] args) {

        ArrayList<Spieler> spieler = new ArrayList<>();
        Spielfeld spielfeld = new Spielfeld();

        spieler.add(new Spieler(0, "A", Farbe.GRUEN, spielfeld));
        spieler.add(new Spieler(1, "B", Farbe.GELB, spielfeld));
        spieler.add(new Spieler(2, "C", Farbe.ROT, spielfeld));
        spieler.add(new Spieler(3, "D", Farbe.BLAU, spielfeld));
        spiel = new Spiel(spieler, spielfeld);

        SpielController sc = new SpielController(spiel);
        sc.spielStarten();
    }
}
