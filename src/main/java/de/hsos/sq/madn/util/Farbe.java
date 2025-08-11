/**
 * Enum für die Spielfarben im "Mensch ärgere dich nicht"-Spiel.
 * <p>
 * Jede Farbe ist durch:
 * - Einen Buchstaben (z. B. 'R' für Rot)
 * - Einen ANSI-Farbcode für Konsolenausgabe
 * repräsentiert.
 * <p>
 * Verantwortlichkeiten:
 * - Kapselt die Darstellung der Spielfarben und deren Konsolenfarbcodes.
 * - Bietet Zugriff auf den Farb-Buchstaben und den ANSI-Code.
 * <p>
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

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