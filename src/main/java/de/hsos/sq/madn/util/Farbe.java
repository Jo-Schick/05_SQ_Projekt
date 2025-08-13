/**
 * Enum für die Spielfarben
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
 */

package de.hsos.sq.madn.util;

public enum Farbe {
    ROT('R', "\u001B[31m", 0),
    BLAU('B', "\u001B[34m", 10),
    GRUEN('G', "\u001B[32m", 30),
    GELB('Y', "\u001B[33m", 20);
    private final char farbBuchstabe;
    private final String ansiCode;

    private final int laufwegOffset;

    Farbe(char farbBuchstabe, String farbCode, int laufwegOffset) {
        this.farbBuchstabe = farbBuchstabe;
        this.ansiCode = farbCode;
        this.laufwegOffset = laufwegOffset;
    }

    public String getAnsiCode() {
        return ansiCode;
    }

    public char getFarbBuchstabe() {
        return farbBuchstabe;
    }

    public int getLaufwegOffset() {
        return laufwegOffset;
    }
}
