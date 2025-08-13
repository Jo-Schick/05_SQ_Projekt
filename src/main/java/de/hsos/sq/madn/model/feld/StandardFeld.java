/**
 * Repräsentiert ein Standardfeld (normales Laufwegfeld)
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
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
