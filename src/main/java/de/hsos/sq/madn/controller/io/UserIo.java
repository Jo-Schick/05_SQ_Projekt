package de.hsos.sq.madn.controller.io;

import de.hsos.sq.madn.model.Spielfigur;

import java.util.List;

public interface UserIo {
    void show(String message);
    int chooseFigureIndex(List<Spielfigur> figuren); // 0..n-1
}
