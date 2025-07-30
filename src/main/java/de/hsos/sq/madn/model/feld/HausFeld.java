package de.hsos.sq.madn.model.feld;

public class HausFeld extends Feld {
    private final String farbe;

    public HausFeld(int[] position, String farbe) {
        super(position);
        this.farbe = farbe.toLowerCase();
    }

    public String getFarbe() {
        return farbe;
    }

    @Override
    public String toString() {
        return figur == null ? String.format("%-4s", farbe.charAt(0)) : String.format("%-4s", figur.getBesitzer().getName());
    }
}
