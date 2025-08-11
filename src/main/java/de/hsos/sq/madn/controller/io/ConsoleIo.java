/**
 * Konsolen-I/O-Adapter
 * Stellt Ausgaben über stdout bereit und liest Benutzerentscheidungen (Figurenwahl) von stdin.
 *
 * Autor: Jonas Schick, Hendrik Wenau
 * Datum: 2025-08-11
 */

package de.hsos.sq.madn.controller.io;

import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;
import java.util.Scanner;

public class ConsoleIo implements UserIo {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void show(String message) {
        System.out.println(message);
    }

    @Override
    public int chooseFigureIndex(List<Spielfigur> figuren) {
        while (true) {
            System.out.print("Welche Figur soll gezogen werden? Nummer: ");
            if (scanner.hasNextInt()) {
                int i = scanner.nextInt();
                scanner.nextLine();
                if (i >= 0 && i < figuren.size()) return i;
            } else {
                scanner.nextLine();
            }
            System.out.println("Ungültige Eingabe.");
        }
    }
}