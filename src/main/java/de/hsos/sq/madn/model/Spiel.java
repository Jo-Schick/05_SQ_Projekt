/**
 * Repräsentiert eine laufende Partie
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
 */

package de.hsos.sq.madn.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Spiel {
    private final List<Spieler> spieler;
    private final Spielfeld spielfeld;
    private int aktuellerSpielerIndex;

    public Spiel(List<Spieler> spieler, Spielfeld spielfeld) {
        this.spielfeld = Objects.requireNonNull(spielfeld, "spielfeld darf nicht null sein");
        Objects.requireNonNull(spieler, "spielerListe darf nicht null sein");
        if (spieler.isEmpty()) {
            throw new IllegalArgumentException("spielerListe darf nicht leer sein");
        }
        // defensive Kopie
        this.spieler = new ArrayList<>(spieler);
        this.aktuellerSpielerIndex = 0;

        // Figuren der Spieler auf Hausfelder setzen
        initialisiereFigurenInsHaus();
    }

    private void initialisiereFigurenInsHaus() {
        for (Spieler s : spieler) {
            var haus = spielfeld.getHausFelder(s.getFarbe());
            if (haus.size() < 4) throw new IllegalStateException("Zu wenige Hausfelder für " + s.getFarbe());
            for (int i = 0; i < 4; i++) {
                Spielfigur f = s.getFiguren().get(i);
                var feld = haus.get(i);
                f.setAktuellesFeld(feld);
                feld.setFigur(f);
            }
        }
    }

    public void naechsterSpieler() {
        aktuellerSpielerIndex = (aktuellerSpielerIndex + 1) % spieler.size();
    }

    public Spieler getAktuellerSpieler() {
        return spieler.get(aktuellerSpielerIndex);
    }

    public List<Spieler> getSpieler() {
        return spieler;
    }

    public Spielfeld getSpielfeld() {
        return spielfeld;
    }
}
