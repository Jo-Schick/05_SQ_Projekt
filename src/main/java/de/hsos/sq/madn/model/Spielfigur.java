/**
 * Repräsentiert eine einzelne Spielfigur im Spiel „Mensch ärgere dich nicht“.
 *
 * Verantwortlichkeiten:
 * - Hält Farbe, eindeutige Nummer (0–3), Besitzer (Spieler),
 *   aktuelles Feld sowie die bislang gezählten Lauf-Schritte.
 * - Bietet Zustandsabfragen, ob die Figur aktuell im Haus- oder Zielbereich steht.
 *
 * Design-Hinweise:
 * - Die Klasse ist weitgehend immutable (Farbe/Nummer/Besitzer final),
 *   Positionswechsel und Schrittzähler sind mutierbar.
 * - Das Freiräumen/Setzen des Feldes geschieht bewusst im Controller,
 *   nicht innerhalb von setAktuellesFeld().
 *
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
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
