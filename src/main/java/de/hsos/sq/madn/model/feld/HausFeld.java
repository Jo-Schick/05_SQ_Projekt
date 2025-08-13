/**
 * Repräsentiert ein Hausfeld (Startbereich) einer bestimmten Spielfarbe
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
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
