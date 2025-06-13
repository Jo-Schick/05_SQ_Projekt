package de.hsos.sq.madn.model;

import java.util.List;

public class Spiel {
    private List<Spieler> spielerListe;
    private Spielfeld spielfeld;
    private int aktuellerSpielerIndex;

    public Spiel(List<Spieler> spielerListe, Spielfeld spielfeld) {
        this.spielerListe = spielerListe;
        this.spielfeld = spielfeld;
        this.aktuellerSpielerIndex = 0;
    }

    public Spieler getAktuellerSpieler() {
        return spielerListe.get(aktuellerSpielerIndex);
    }

    public void naechsterSpieler() {
        aktuellerSpielerIndex = (aktuellerSpielerIndex + 1) % spielerListe.size();
    }

    public Spielfeld getSpielfeld() {
        return spielfeld;
    }

    public List<Spieler> getSpielerListe() {
        return spielerListe;
    }
}