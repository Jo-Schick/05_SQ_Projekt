/**
 * Repräsentiert einen Spieler im „Mensch ärgere dich nicht“-Spiel.
 * <p>
 * Verantwortlichkeiten:
 * - Hält Name und feste Farbe des Spielers
 * - Enthält genau vier Spielfiguren, die dem Spieler gehören
 * - Stellt eine unveränderliche Sicht auf die Figurenliste bereit
 * <p>
 * Design-Notizen:
 * - Figuren werden im Konstruktor erzeugt und eindeutig mit Spieler und Farbe verknüpft.
 * - Die Figurenliste ist intern veränderbar, nach außen jedoch unveränderlich.
 * <p>
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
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
    
    public Spieler(Farbe farbe, ArrayList<Spielfigur> figuren) {
    	this.name = "Dummy";
        this.farbe = Objects.requireNonNull(farbe, "farbe darf nicht null sein");
        this.figuren = figuren;
    }

    public String getName() {
        return name;
    }

    public Farbe getFarbe() {
        return farbe;
    }

    public void addFigur(Spielfigur spielfigur) {
    	this.figuren.add(spielfigur);
    }
    
    public List<Spielfigur> getFiguren() {
        return Collections.unmodifiableList(figuren);
    }
}
