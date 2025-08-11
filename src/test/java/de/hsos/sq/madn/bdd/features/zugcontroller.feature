# language: de
Funktionalität: ZugController Verhalten

  Szenario: Eine Figur raus setzen
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
      | Bob   | BLAU  |
    Wenn "Alice" versucht, Figur 0 mit einer 5 einzusetzen
    Dann steht "Alice" mit Figur 0 im Haus
    Wenn "Alice" versucht, Figur 0 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 0 auf dem Startfeld

  Szenario: Zwei Figuren nach einander raus setzen
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Wenn "Alice" versucht, Figur 0 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 0 auf dem Startfeld
    Wenn "Alice" versucht, Figur 1 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 1 im Haus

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
    Dann steht "Bob" mit Figur 0 im Haus