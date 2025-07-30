package de.hsos.sq.madn.model;

public class FarbCodes {
    public static final String RESET = "\u001B[0m";
    public static final String ROT = "\u001B[31m";
    public static final String GRUEN = "\u001B[32m";
    public static final String GELB = "\u001B[33m";
    public static final String BLAU = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WEISS = "\u001B[37m";

    public static String getColorForFarbe(String farbe) {
        switch(farbe.toLowerCase()) {
            case "rot": return ROT;
            case "gruen": return GRUEN;
            case "gelb": return GELB;
            case "blau": return BLAU;
            default: return WEISS;
        }
    }
}

