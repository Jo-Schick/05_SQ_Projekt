/**
 * Spielfigur
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
 */

package de.hsos.sq.madn.model;

import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.model.feld.HausFeld;
import de.hsos.sq.madn.model.feld.ZielFeld;
import de.hsos.sq.madn.util.Farbe;

public class Spielfigur {
    private final Farbe farbe;
    private final int nummer;
    private final Spieler besitzer;
    private Feld aktuellesFeld;
    private int bewegteFelder;

    public Spielfigur(int nummer, Spieler besitzer, Farbe farbe) {
        this.nummer = nummer;
        this.besitzer = besitzer;
        this.farbe = farbe;
    }

    public Feld getAktuellesFeld() {
        return aktuellesFeld;
    }

    public void setAktuellesFeld(Feld feld) {
        this.aktuellesFeld = feld;
    }

    public Farbe getFarbe() {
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
        return farbe.getFarbBuchstabe() + "" + nummer;
    }
}
