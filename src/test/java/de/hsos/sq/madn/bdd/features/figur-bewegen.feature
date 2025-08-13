# RegelwerkTests
#
# Autor: Jonas Schick
# Mitwirkend: Hendrik Wenau

# language: de
Funktionalität: Figur bewegen

  Szenario: Figur bewegen
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 0         |
    Wenn "Alice" mit Figur 0 um 3 Felder zieht
    Dann steht "Alice" mit Figur 0 auf Feld 3

  Szenario: Figur schlägt gegnerische Figur
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
      | Bob   | BLAU  |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 0         |
      | Bob     | 0     | 3         |
    Wenn "Alice" mit Figur 0 um 3 Felder zieht
    Dann steht "Alice" mit Figur 0 auf Feld 3
    Und "Bob" steht mit Figur 0 im Haus

  Szenario: Ziehen blockiert durch eigene Figur
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 0         |
      | Alice   | 1     | 2         |
    Wenn "Alice" mit Figur 0 um 2 Felder zieht
    Dann steht "Alice" mit Figur 0 auf dem Startfeld

  Szenario: Figur im Haus darf nicht ziehen
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Wenn "Alice" mit Figur 0 um 3 Felder zieht
    Dann steht "Alice" mit Figur 0 im Haus

  Szenario: Ziehen in den Zielbereich
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | GELB  |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 19        |
    Wenn "Alice" mit Figur 0 um 1 Felder zieht
    Dann steht "Alice" mit Figur 0 im Ziel
