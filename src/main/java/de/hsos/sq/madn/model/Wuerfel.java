/**
 * Würfel mit 6 Seiten (1–6).
 * <p>
 * Autor: Hendrik Wenau
 * Mitwirkend: Jonas Schick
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
