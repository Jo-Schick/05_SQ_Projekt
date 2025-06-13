package de.hsos.sq.madn.model;

public class Lauffeld extends Feld {
    private Spielfigur figur;

    public Lauffeld(int position) {
        super(position);
    }

    @Override
    public boolean istBelegt() {
        return figur != null;
    }

    public Spielfigur getFigur() {
        return figur;
    }

    public void setFigur(Spielfigur figur) {
        this.figur = figur;
    }
}