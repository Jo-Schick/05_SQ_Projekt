/**
 * Konsolen-I/O-Adapter
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
 */

package de.hsos.sq.madn.controller.io;

import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;
import java.util.Scanner;

public class ConsoleIo implements UserIo {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void darstellen(String message) {
        System.out.println(message);
    }

    @Override
    public int waehleFigurIndex(List<Spielfigur> figuren) {
        while (true) {
            System.out.print("Welche Figur soll gezogen werden? Nummer: ");
            if (scanner.hasNextInt()) {
                int i = scanner.nextInt();
                scanner.nextLine();
                if (i >= 0 && i < figuren.size()) {
                    return i;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Ungültige Eingabe.");
        }
    }
}
