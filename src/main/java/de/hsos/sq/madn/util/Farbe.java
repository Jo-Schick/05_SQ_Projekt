package de.hsos.sq.madn.util;

public enum Farbe {
    ROT(0, 100, 'R', "\u001B[31m"),
    BLAU(10, 110, 'B', "\u001B[34m"),
    GRUEN(20, 120, 'G', "\u001B[32m"),
    GELB(30, 130, 'G', "\u001B[33m");

    private final int startIndex;
    private final int zielStartIndex;
    private final char farbBuchstabe;
    private final String farbCode;

    Farbe(int startIndex, int zielStartIndex, char farbBuchstabe, String farbCode) {
        this.startIndex = startIndex;
        this.zielStartIndex = zielStartIndex;
        this.farbBuchstabe = farbBuchstabe;
        this.farbCode = farbCode;
    }

    public String getFarbCode() {
        return farbCode;
    }

    public int getStartIndex() {
        return startIndex;
    }

    public int getZielStartIndex() {
        return zielStartIndex;
    }

    public char getFarbBuchstabe() {
        return farbBuchstabe;
    }
}