/**
 * Spieler
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
 */

package de.hsos.sq.madn.model;

import de.hsos.sq.madn.util.Farbe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Spieler {
    private final String name;
    private final Farbe farbe;
    private final List<Spielfigur> figuren;

    public Spieler(String name, Farbe farbe) {
        this.name = Objects.requireNonNull(name, "name darf nicht null sein");
        this.farbe = Objects.requireNonNull(farbe, "farbe darf nicht null sein");
        this.figuren = new ArrayList<>(4);
        for (int i = 0; i < 4; i++) {
            Spielfigur figur = new Spielfigur(i, this, farbe);
            figuren.add(figur);
        }
    }

    public String getName() {
        return name;
    }

    public Farbe getFarbe() {
        return farbe;
    }

    public List<Spielfigur> getFiguren() {
        return Collections.unmodifiableList(figuren);
    }
}
