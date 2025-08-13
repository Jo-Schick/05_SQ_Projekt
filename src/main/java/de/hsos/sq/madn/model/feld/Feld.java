/**
 * Abstrakte Basisklasse für alle Feldtypen auf dem Spielbrett.
 * <p>
 * Autor: Hendrik Wenau
 * Mitwirkend: Jonas Schick
 */

package de.hsos.sq.madn.model.feld;

import de.hsos.sq.madn.model.Spielfigur;

public abstract class Feld {
    protected int[] position;
    protected Spielfigur figur;

    public Feld(int[] position) {
        this.position = position;
    }

    public int[] getPosition() {
        return position;
    }

    public Spielfigur getFigur() {
        return figur;
    }

    public void setFigur(Spielfigur figur) {
        this.figur = figur;
    }

    public boolean istFrei() {
        return figur == null;
    }

    @Override
    public abstract String toString();
}
