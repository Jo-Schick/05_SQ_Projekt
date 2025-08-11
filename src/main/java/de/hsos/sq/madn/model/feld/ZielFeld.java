/**
 * Repräsentiert ein Zielfeld für eine bestimmte Spielfarbe
 * im "Mensch ärgere dich nicht"-Spiel.
 * <p>
 * Zielfelder liegen im Zielbereich einer Farbe und dürfen
 * nur von Figuren dieser Farbe betreten werden.
 * <p>
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

package de.hsos.sq.madn.model.feld;

import de.hsos.sq.madn.util.Farbe;

public class ZielFeld extends Feld {
    private final Farbe farbe;

    public ZielFeld(int[] position, Farbe farbe) {
        super(position);
        this.farbe = farbe;
    }

    public Farbe getFarbe() {
        return farbe;
    }

    @Override
    public String toString() {
        return "";
    }
}
