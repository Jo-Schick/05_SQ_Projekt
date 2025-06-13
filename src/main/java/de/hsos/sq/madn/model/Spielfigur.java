package de.hsos.sq.madn.model;

public class Spielfigur {
    private String farbe;
    private int position;
    private boolean imHaus;
    private boolean imZiel;

    public Spielfigur(String farbe) {
        this.farbe = farbe;
        this.imHaus = true;
        this.imZiel = false;
        this.position = -1;
    }

    public String getFarbe() {
        return farbe;
    }

    public boolean istImHaus() {
        return imHaus;
    }

    public boolean istImZiel() {
        return imZiel;
    }

    public void setImHaus(boolean imHaus) {
        this.imHaus = imHaus;
    }

    public void setImZiel(boolean imZiel) {
        this.imZiel = imZiel;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}
