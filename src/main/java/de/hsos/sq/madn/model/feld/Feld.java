/**
 * Abstrakte Basisklasse für alle Feldtypen auf dem Spielbrett.
 *
 * Ein Feld hat:
 * - eine feste Position (z. B. Koordinaten oder Laufweg-Index)
 * - optional eine Spielfigur, die darauf steht (oder null, wenn das Feld frei ist)
 *
 * Unterklassen spezifizieren die konkrete Art des Feldes (Startfeld, Zielfeld, Standardfeld etc.).
 *
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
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
