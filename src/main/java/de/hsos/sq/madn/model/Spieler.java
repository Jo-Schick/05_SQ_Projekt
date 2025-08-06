package de.hsos.sq.madn.model;

import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.util.Farbe;

import java.util.ArrayList;
import java.util.List;

public class Spieler {
    private int id;
    private String name;
    private Farbe farbe;
    private List<Spielfigur> figuren;
    private Spielfeld spielfeld;

    public Spieler(int id, String name, Farbe farbe, Spielfeld spielfeld) {
        this.id = id;
        this.name = name;
        this.farbe = farbe;
        this.spielfeld = spielfeld;
        this.figuren = new ArrayList<>();

        List<Feld> hausFelder = spielfeld.getHausFelder(this.farbe);
        for (int i = 0; i < 4; i++) {
            Spielfigur figur = new Spielfigur(i, this, farbe);
            figur.setAktuellesFeld(hausFelder.get(i));
            hausFelder.get(i).setFigur(figur);
            figuren.add(figur);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Farbe getFarbe() {
        return farbe;
    }

    public void setFarbe(Farbe farbe) {
        this.farbe = farbe;
    }

    public List<Spielfigur> getFiguren() {
        return figuren;
    }

    public void setFiguren(List<Spielfigur> figuren) {
        this.figuren = figuren;
    }

    public Spielfeld getSpielfeld() {
        return spielfeld;
    }

    public void setSpielfeld(Spielfeld spielfeld) {
        this.spielfeld = spielfeld;
    }

    public Feld getStartfeld() {
        return spielfeld.getStartfeldFuerSpieler(this.id);
    }

    public List<Feld> getHausFelder() {
        return spielfeld.getHausFelder(this.farbe);
    }

    public List<Feld> getZielFelder() {
        return spielfeld.getZielFelder(this.farbe);
    }

    public int getStartIndex() {
        return this.farbe.getStartIndex();
    }

    public int getZielStartIndex() {
        return this.farbe.getZielStartIndex();
    }

}
