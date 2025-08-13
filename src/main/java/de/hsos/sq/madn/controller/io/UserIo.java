/**
 * Schnittstelle für Benutzereingabe- und Ausgabefunktionen
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
 */

package de.hsos.sq.madn.controller.io;

import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;

public interface UserIo {
    void darstellen(String message);

    int waehleFigurIndex(List<Spielfigur> figuren);
}
