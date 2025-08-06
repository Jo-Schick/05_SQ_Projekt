package de.hsos.sq.madn.model;

import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.model.feld.HausFeld;
import de.hsos.sq.madn.model.feld.ZielFeld;

public class Spielfigur {
    private Feld aktuellesFeld;
    private String farbe;
    private int nummer;
    private int bewegteFelder;
    private Spieler besitzer;

    public Spielfigur(int nummer, Spieler besitzer, String farbe) {
        this.nummer = nummer;
        this.besitzer = besitzer;
        this.farbe = farbe.toLowerCase();
    }

    public Feld getAktuellesFeld() {
        return aktuellesFeld;
    }

    public void setAktuellesFeld(Feld feld) {
        this.aktuellesFeld = feld;
    }

    public String getFarbe() {
        return farbe;
    }

    public int getNummer() {
        return nummer;
    }

    public int getBewegteFelder() {
        return bewegteFelder;
    }

    public void setBewegteFelder(int f) {
        this.bewegteFelder = f;
    }

    public Spieler getBesitzer() {
        return besitzer;
    }

    public boolean istImHaus() {
        return aktuellesFeld instanceof HausFeld;
    }

    public boolean istImZiel() {
        return aktuellesFeld instanceof ZielFeld;
    }

    @Override
    public String toString() {
        return farbe.charAt(0) + "" + nummer;
    }
}
