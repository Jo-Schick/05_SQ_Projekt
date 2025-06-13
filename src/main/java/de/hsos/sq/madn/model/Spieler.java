package de.hsos.sq.madn.model;

import java.util.ArrayList;
import java.util.List;

public class Spieler {
    private String name;
    private String farbe;
    private List<Spielfigur> figuren;
    private int startfeld;
    private Spielfeld spielfeld; // <- Hinzugefügt

    public Spieler(String name, String farbe, int startfeld, Spielfeld spielfeld) {
        this.name = name;
        this.farbe = farbe;
        this.startfeld = startfeld;
        this.spielfeld = spielfeld;
        this.figuren = new ArrayList<>();
    }

    public void addFigur(Spielfigur figur) {
        figuren.add(figur);
    }

    public List<Spielfigur> getFiguren() {
        return figuren;
    }

    public String getFarbe() {
        return farbe;
    }

    public int getStartfeld() {
        return startfeld;
    }

    public Spielfeld getSpielfeld() {
        return spielfeld;
    }

    public String getName() {
        return name;
    }
}
