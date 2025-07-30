package de.hsos.sq.madn.model.feld;

public class ZielFeld extends Feld {
    private final String farbe;

    public ZielFeld(int[] position, String farbe) {
        super(position);
        this.farbe = farbe.toLowerCase();
    }

    public String getFarbe() {
        return farbe;
    }

    @Override
    public String toString() {
        return String.format("%-4s",figur == null ? "[Z-" + farbe.charAt(0)+"]" : figur.getFarbe()+"]");
    }
}
