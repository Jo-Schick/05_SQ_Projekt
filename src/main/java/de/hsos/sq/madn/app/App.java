package de.hsos.sq.madn.app;

import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.ui.GUI;

import java.util.ArrayList;

public class App {

    private static Spiel spiel;

    public static void main(String[] args) {
        GUI.getGui();

        ArrayList<Spieler> spieler = new ArrayList<>();
        Spielfeld spielfeld = new Spielfeld();

        spiel = new Spiel(spieler, spielfeld);
    }

    public static Spiel getSpiel() {
        return spiel;
    }
}
