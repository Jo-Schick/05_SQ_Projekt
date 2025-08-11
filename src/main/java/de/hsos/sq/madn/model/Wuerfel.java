/**
 * Repräsentiert einen Standard-Würfel mit 6 Seiten (1–6).
 * <p>
 * Verantwortlichkeiten:
 * - Generiert zufällige Würfelergebnisse.
 * <p>
 * Design-Hinweise:
 * - Nutzt java.util.Random für die Zufallszahlenerzeugung.
 * - Der Bereich ist fest auf 6 Würfelseiten eingestellt.
 * <p>
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

package de.hsos.sq.madn.model;

import java.util.Random;

public class Wuerfel {
    private final Random random;

    public Wuerfel() {
        this.random = new Random();
    }

    public int wuerfeln() {
        return random.nextInt(6) + 1;
    }
}