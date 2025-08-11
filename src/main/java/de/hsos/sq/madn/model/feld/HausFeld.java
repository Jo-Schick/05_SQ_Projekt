/**
 * Repräsentiert ein Hausfeld (Startbereich) einer bestimmten Spielfarbe
 * im "Mensch ärgere dich nicht"-Spielfeld.
 * <p>
 * Ein Hausfeld ist der Bereich, in dem Figuren zu Beginn stehen und
 * wohin geschlagene Figuren zurückkehren.
 * <p>
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

package de.hsos.sq.madn.model.feld;

import de.hsos.sq.madn.util.Farbe;

public class HausFeld extends Feld {
    private final Farbe farbe;

    public HausFeld(int[] position, Farbe farbe) {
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
