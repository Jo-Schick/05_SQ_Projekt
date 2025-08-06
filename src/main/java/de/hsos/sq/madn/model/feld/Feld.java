package de.hsos.sq.madn.model.feld;

import de.hsos.sq.madn.model.Spielfigur;

public abstract class Feld {
    protected int[] position;         // z.B. {x, y} oder Laufindex
    protected Spielfigur figur;       // Figur, die aktuell auf dem Feld steht (null wenn leer)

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

    public abstract String toString();
}
