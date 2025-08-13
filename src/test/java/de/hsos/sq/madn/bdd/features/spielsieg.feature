# RegelwerkTests
#
# Autor: Jonas Schick
# Mitwirkend: Hendrik Wenau

# language: de
Funktionalität: Spielsieg

  Szenario: 4 Figuren im Zielbereich und gewonnen
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | GELB  |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 19        |
      | Alice   | 1     | 18        |
      | Alice   | 2     | 17        |
      | Alice   | 3     | 16        |
    Wenn "Alice" mit Figur 0 um 4 Felder zieht
    Dann steht "Alice" mit Figur 0 im Ziel
    Wenn "Alice" mit Figur 1 um 4 Felder zieht
    Dann steht "Alice" mit Figur 1 im Ziel
    Wenn "Alice" mit Figur 2 um 4 Felder zieht
    Dann steht "Alice" mit Figur 2 im Ziel
    Wenn "Alice" mit Figur 3 um 4 Felder zieht
    Dann steht "Alice" mit Figur 3 im Ziel
    Und "Alice" hat gewonnen

  Szenario: 4 Figuren übersprungen im Zielbereich und gewonnen
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | GELB  |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 19        |
      | Alice   | 1     | 18        |
      | Alice   | 2     | 17        |
      | Alice   | 3     | 16        |
    Wenn "Alice" mit Figur 0 um 1 Felder zieht
    Dann steht "Alice" mit Figur 0 im Ziel
    Wenn "Alice" mit Figur 1 um 3 Felder zieht
    Dann steht "Alice" mit Figur 1 im Ziel
    Wenn "Alice" mit Figur 2 um 5 Felder zieht
    Dann steht "Alice" mit Figur 2 im Ziel
    Wenn "Alice" mit Figur 3 um 7 Felder zieht
    Dann steht "Alice" mit Figur 3 im Ziel
    Und "Alice" hat gewonnen
