/**
 * Repräsentiert ein Standardfeld (normales Laufwegfeld)
 * im "Mensch ärgere dich nicht"-Spielfeld.
 * <p>
 * Standardfelder bilden den Hauptlaufweg, auf dem sich Figuren
 * bewegen können, wenn sie im Spiel sind.
 * <p>
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

package de.hsos.sq.madn.model.feld;

public class StandardFeld extends Feld {

    public StandardFeld(int[] position) {
        super(position);
    }

    @Override
    public String toString() {
        return String.format("%-4s", figur == null ? "[ ]" : figur.toString());
    }
}
