package de.hsos.sq.madn.model;

import java.util.ArrayList;
import java.util.List;

public class Spieler {
    private int id;
    private String name;
    private String farbe;
    private List<Spielfigur> figuren;
    private Spielfeld spielfeld;

    public Spieler(int id, String name, String farbe, Spielfeld spielfeld) {
        this.id = id;
        this.name = name;
        this.farbe = farbe.toLowerCase();
        this.spielfeld = spielfeld;
        this.figuren = new ArrayList<>();

        List<de.hsos.sq.madn.model.feld.Feld> hausFelder = spielfeld.getHausFelder(this.farbe);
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

    public String getFarbe() {
        return farbe;
    }

    public void setFarbe(String farbe) {
        this.farbe = farbe.toLowerCase();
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

    public de.hsos.sq.madn.model.feld.Feld getStartfeld() {
        return spielfeld.getStartfeldFuerSpieler(this.id);
    }

    public List<de.hsos.sq.madn.model.feld.Feld> getHausFelder() {
        return spielfeld.getHausFelder(this.farbe);
    }

    public List<de.hsos.sq.madn.model.feld.Feld> getZielFelder() {
        return spielfeld.getZielFelder(this.farbe);
    }

    public int getStartIndex() {
        switch (farbe.toLowerCase()) {
            case "rot":
                return 0;
            case "gruen":
                return 10;
            case "gelb":
                return 20;
            case "blau":
                return 30;
            default:
                throw new IllegalArgumentException("Unbekannte Farbe: " + farbe);
        }
    }

    public int getZielStartIndex() {
        switch (farbe.toLowerCase()) {
            case "rot":
                return 100;
            case "gruen":
                return 110;
            case "gelb":
                return 120;
            case "blau":
                return 130;
            default:
                throw new IllegalArgumentException("Unbekannte Farbe: " + farbe);
        }
    }

}
