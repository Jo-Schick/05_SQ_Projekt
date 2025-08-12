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

  Szenario: Ziehen in den Zielbereich
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | GELB   |
    Und folgende Situation
      | Spieler | Figur | LaufIndex |
      | Alice   | 0     | 19        |
    Wenn "Alice" mit Figur 0 um 1 Felder zieht
    Dann steht "Alice" mit Figur 0 im Ziel

  Szenario: 4 Figuren im Zielbereich und gewonnen
    Angenommen ein neues Spiel mit Spielern
      | Name  | Farbe |
      | Alice | GELB   |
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
      | Alice | GELB   |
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
