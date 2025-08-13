/**
 * RegelwerkTests
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
 */

package de.hsos.sq.madn.bdd.steps;

import de.hsos.sq.madn.controller.ZugController;
import de.hsos.sq.madn.model.Spiel;
import de.hsos.sq.madn.model.Spieler;
import de.hsos.sq.madn.model.Spielfeld;
import de.hsos.sq.madn.model.Spielfigur;
import de.hsos.sq.madn.model.feld.Feld;
import de.hsos.sq.madn.util.Farbe;
import io.cucumber.java.de.Angenommen;
import io.cucumber.java.de.Dann;
import io.cucumber.java.de.Und;
import io.cucumber.java.de.Wenn;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ZugControllerSteps {

    private Spielfeld spielfeld;
    private Spiel spiel;
    private List<Spieler> spielerListe = new ArrayList<>();
    private ZugController zugController;

    private Spieler findeSpieler(String name) {
        return spielerListe.stream()
                .filter(s -> s.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Kein Spieler mit Name " + name));
    }

    @Angenommen("ein neues Spiel mit Spielern")
    public void neuesSpielMitSpielern(io.cucumber.datatable.DataTable dataTable) {
        spielfeld = new Spielfeld();
        List<Spieler> spielerListe = new ArrayList<>();

        for (Map<String, String> row : dataTable.asMaps()) {
            String name = row.get("Name");
            String farbe = row.get("Farbe");
            Spieler s = new Spieler(name, Farbe.valueOf(farbe));
            spielerListe.add(s);
        }

        this.spielerListe = spielerListe;
        this.spiel = new Spiel(spielerListe, spielfeld);
        this.zugController = new ZugController(spiel);
    }

    @Angenommen("folgende Situation")
    public void folgendeSituation(io.cucumber.datatable.DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            String spielerName = row.get("Spieler");
            int figurIndex = Integer.parseInt(row.get("Figur"));
            int laufIndex = Integer.parseInt(row.get("LaufIndex"));

            Spieler spieler = findeSpieler(spielerName);
            Spielfigur figur = spieler.getFiguren().get(figurIndex);

            // Figur von altem Feld entfernen
            if (figur.getAktuellesFeld() != null) {
                figur.getAktuellesFeld().setFigur(null);
            }

            // Auf definiertes Feld setzen
            Feld zielFeld = spielfeld.getLaufweg().get(laufIndex);
            zielFeld.setFigur(figur);
            figur.setAktuellesFeld(zielFeld);

            // Bewegte Felder setzen
            int pos = spielfeld.getFigurPosition(figur.getAktuellesFeld());
            int offset = figur.getFarbe().getLaufwegOffset();
            figur.setBewegteFelder(pos + offset);
        }
    }

    @Wenn("{string} versucht, Figur {int} mit einer {int} einzusetzen")
    public void figurEinsetzen(String name, int figurIndex, int wurf) {
        Spieler spieler = findeSpieler(name);
        Spielfigur figur = spieler.getFiguren().get(figurIndex);
        zugController.setzeFigurAusHaus(spieler, figur, wurf);
    }

    @Dann("steht {string} mit Figur {int} im Haus")
    @Und("{string} steht mit Figur {int} im Haus")
    public void figurStehtImHaus(String name, int figurIndex) {
        Spieler spieler = findeSpieler(name);
        Spielfigur figur = spieler.getFiguren().get(figurIndex);
        assertTrue(figur.istImHaus());
    }

    @Dann("steht {string} mit Figur {int} auf dem Startfeld")
    @Und("{string} steht mit Figur {int} auf dem Startfeld")
    public void figurStehtAufStartfeld(String name, int figurIndex) {
        Spieler spieler = findeSpieler(name);
        Spielfigur figur = spieler.getFiguren().get(figurIndex);
        Feld erwartetes = spielfeld.getStartfeld(spieler.getFarbe());
        assertSame(erwartetes, figur.getAktuellesFeld());
    }

    @Wenn("{string} mit Figur {int} um {int} Felder zieht")
    public void ziehtFigurUm(String spielerName, int figurIndex, int wurf) {
        Spieler spieler = findeSpieler(spielerName);
        Spielfigur figur = spieler.getFiguren().get(figurIndex);

        System.out.println("Vor dem Zug:");
        spielfeld.zeigeSpielfeldAn();

        zugController.zieheFigur(spieler, figur, wurf);

        System.out.println("Nach dem Zug:");
        spielfeld.zeigeSpielfeldAn();
    }

    @Dann("steht {string} mit Figur {int} im Ziel")
    @Und("{string} steht mit Figur {int} im Ziel")
    public void figurStehtAufZielfeld(String name, int figurIndex) {
        Spieler spieler = findeSpieler(name);
        Spielfigur figur = spieler.getFiguren().get(figurIndex);
        assertTrue(figur.istImZiel());
    }

    @Dann("hat {string} gewonnen")
    @Und("{string} hat gewonnen")
    public void spielerHatGewonnen(String name) {
        Spieler spieler = findeSpieler(name);
        assertTrue(zugController.hatSpielerGewonnen(spieler));
    }

    @Dann("steht {string} mit Figur {int} auf Feld {int}")
    @Und("{string} steht mit Figur {int} auf Feld {int}")
    public void stehtMitFigurAufFeld(String name, int figurIndex, int laufIndex) {
        Spieler spieler = findeSpieler(name);
        Spielfigur figur = spieler.getFiguren().get(figurIndex);
        int aktuelles = spielfeld.getFigurPosition(figur.getAktuellesFeld());
        // int next = (aktuelles + laufIndex) % 40;
        assertSame(laufIndex, aktuelles);
    }
}
