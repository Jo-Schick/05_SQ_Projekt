package de.hsos.sq.madn.model.feld;

public class StandardFeld extends Feld {

    public StandardFeld(int[] position) {
        super(position);
    }

    @Override
    public String toString() {
        return figur == null ? "⬜" : figur.toString();
    }
}
