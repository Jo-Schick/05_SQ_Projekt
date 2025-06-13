package de.hsos.sq.madn.model;

public abstract class Feld {
    protected int position;

    public Feld(int position) {
        this.position = position;
    }

    public int getPosition() {
        return position;
    }

    public abstract boolean istBelegt();
}