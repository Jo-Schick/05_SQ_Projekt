# RegelwerkTests
#
# Autor: Jonas Schick
# Mitwirkend: Hendrik Wenau

# language: de
Funktionalität: Figur einsetzen

  Szenario: Eine Figur einsetzen mit 6
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Wenn "Alice" versucht, Figur 0 mit einer 5 einzusetzen
    Dann steht "Alice" mit Figur 0 im Haus
    Wenn "Alice" versucht, Figur 0 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 0 auf dem Startfeld

  Szenario: Eine Figur einsetzen mit 5
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Wenn "Alice" versucht, Figur 0 mit einer 1 einzusetzen
    Dann steht "Alice" mit Figur 0 im Haus
    Wenn "Alice" versucht, Figur 0 mit einer 2 einzusetzen
    Dann steht "Alice" mit Figur 0 im Haus
    Wenn "Alice" versucht, Figur 0 mit einer 3 einzusetzen
    Dann steht "Alice" mit Figur 0 im Haus
    Wenn "Alice" versucht, Figur 0 mit einer 4 einzusetzen
    Dann steht "Alice" mit Figur 0 im Haus
    Wenn "Alice" versucht, Figur 0 mit einer 5 einzusetzen
    Dann steht "Alice" mit Figur 0 im Haus

  Szenario: Einsetzen schlägt gegnerische Figur auf Startfeld
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
      | Bob   | BLAU  |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Bob     | 0     | 0         |
    Wenn "Alice" versucht, Figur 0 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 0 auf dem Startfeld
    Und "Bob" steht mit Figur 0 im Haus


  Szenario: Einsetzen blockiert durch eigene Figur auf Startfeld
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 0         |
    Wenn "Alice" versucht, Figur 1 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 1 im Haus
    Und "Alice" steht mit Figur 0 auf dem Startfeld
    Wenn "Alice" mit Figur 0 um 6 Felder zieht
    Und "Alice" versucht, Figur 1 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 1 auf dem Startfeld


  Szenario: Versuch Figur einzusetzen, die auf dem Feld steht
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 0         |
    Wenn "Alice" versucht, Figur 0 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 0 auf dem Startfeld


