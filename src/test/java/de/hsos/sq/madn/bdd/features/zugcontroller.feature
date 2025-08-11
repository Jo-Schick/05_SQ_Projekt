# language: de
Funktionalität: ZugController Verhalten

  #
  # Basis: Einsetzen nur mit 6
  #
  Szenario: Eine Figur einsetzen
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Wenn "Alice" versucht, Figur 0 mit einer 5 einzusetzen
    Dann steht "Alice" mit Figur 0 im Haus
    Wenn "Alice" versucht, Figur 0 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 0 auf dem Startfeld

  #
  # Zweite Figur darf nicht eingesetzt werden, solange Startfeld durch eigene Figur belegt ist
  #
  Szenario: Zwei Figuren direkt nacheinander einsetzen (zweite blockiert)
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Wenn "Alice" versucht, Figur 0 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 0 auf dem Startfeld
    Wenn "Alice" versucht, Figur 1 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 1 im Haus

  #
  # Schlagen auf Standardfeld
  #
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

  #
  # Einsetzen blockiert durch eigene Figur auf Startfeld
  #
  Szenario: Einsetzen blockiert durch eigene Figur auf Startfeld
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 0         |
    Wenn "Alice" versucht, Figur 1 mit einer 6 einzusetzen
    Dann steht "Alice" mit Figur 1 im Haus

  #
  # Einsetzen schlägt Gegner, der auf deinem Startfeld steht
  #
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

  #
  # Ziehen blockiert durch eigene Figur (Ziel besetzt von eigener Farbe)
  #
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

  #
  # Figur im Haus darf nicht ziehen
  #
  Szenario: Figur im Haus darf nicht ziehen
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | ROT   |
    Wenn "Alice" mit Figur 0 um 3 Felder zieht
    Dann steht "Alice" mit Figur 0 im Haus