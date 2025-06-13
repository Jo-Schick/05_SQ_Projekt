package de.hsos.sq.madn.model;

public class Startfeld extends Feld {
    private Spielfigur figur;

    public Startfeld(int position) {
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