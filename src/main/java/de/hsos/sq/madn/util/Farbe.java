package de.hsos.sq.madn.util;

public enum Farbe {
    ROT('R', "\u001B[31m"),
    BLAU('B', "\u001B[34m"),
    GRUEN('G', "\u001B[32m"),
    GELB('Y', "\u001B[33m");

    private final char farbBuchstabe;
    private final String ansiCode;

    Farbe(char farbBuchstabe, String farbCode) {
        this.farbBuchstabe = farbBuchstabe;
        this.ansiCode = farbCode;
    }

    public String getAnsiCode() {
        return ansiCode;
    }

    public char getFarbBuchstabe() {
        return farbBuchstabe;
    }
}