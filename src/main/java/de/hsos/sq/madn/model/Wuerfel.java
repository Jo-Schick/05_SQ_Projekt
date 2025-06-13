package de.hsos.sq.madn.model;

import java.util.Random;

public class Wuerfel {
    private Random random;

    public Wuerfel() {
        this.random = new Random();
    }

    public int wuerfeln() {
        return random.nextInt(6) + 1;
    }
}