package de.hsos.sq.madn.model;

import de.hsos.sq.madn.model.feld.Feld;

public class Spielfigur {
    private int nummer;
    private Spieler besitzer;
    private String farbe;
    private boolean imHaus;
    private boolean imZiel;
    private Feld aktuellesFeld;
    private int positionIndex = -1; // -1 = Haus

    public Spielfigur(int nummer, Spieler besitzer, String farbe) {
        this.nummer = nummer;
        this.besitzer = besitzer;
        this.farbe = farbe.toLowerCase();
        this.imHaus = true;
        this.imZiel = false;
    }

    public int getNummer() { return nummer; }
    public Spieler getBesitzer() { return besitzer; }
    public String getFarbe() { return farbe; }
    public boolean istImHaus() { return imHaus; }
    public boolean istImZiel() { return imZiel; }
    public Feld getAktuellesFeld() { return aktuellesFeld; }
    public int getPositionIndex() {
        return this.positionIndex;
    }
    public void setNummer(int nummer) { this.nummer = nummer; }
    public void setBesitzer(Spieler besitzer) { this.besitzer = besitzer; }
    public void setFarbe(String farbe) { this.farbe = farbe.toLowerCase(); }
    public void setImHaus(boolean imHaus) { this.imHaus = imHaus; }
    public void setImZiel(boolean imZiel) { this.imZiel = imZiel; }
    public void setAktuellesFeld(Feld aktuellesFeld) { this.aktuellesFeld = aktuellesFeld; }
    public void setPositionIndex(int index) {
        this.positionIndex = index;
        this.imHaus = (index == -1);
        this.imZiel = (index >= 100); // 100+ ist Zielbereich
    }

    @Override
    public String toString() {
        return farbe.charAt(0) + "" + nummer;
    }
}
