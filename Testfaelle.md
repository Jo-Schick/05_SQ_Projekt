# Testfälle
### Figuren einsetzen (Startfeld-Logik)

   - Gegeben: Figur im Haus; Wurf erlaubt das Einsetzen (z.B. 6).
   - Wenn: Startfeld ist leer.
   - Dann: Einsetzen ist erlaubt.


   - Gegeben: Figur im Haus; Wurf erlaubt das Einsetzen.
   - Wenn: Startfeld von gegnerischer Figur belegt.
   - Dann: Einsetzen ist erlaubt (Start gilt als „frei“ im Sinne „nicht eigene Figur“).


   - Gegeben: Figur im Haus; Wurf erlaubt das Einsetzen.
   - Wenn: Startfeld von eigener Figur belegt.
   - Dann: Einsetzen ist nicht erlaubt.


   - Gegeben: Figur nicht im Haus.
   - Wenn: Einsetzen versucht wird (unabhängig vom Wurf).
   - Dann: Einsetzen ist nicht erlaubt.


   - (Optional) Gegeben: Wurf ≠ Einsetzwert (z.B. keine 6).
   - Dann: Einsetzen ist nicht erlaubt.

## Bewegung auf dem Rundkurs (Standardfelder)
   - Gegeben: Figur steht auf dem Rundkurs; Zielposition liegt auf Standardfeld.
   - Wenn: Zielfeld ist leer.
   - Dann: Ziehen ist erlaubt.


   - Gegeben: wie oben.
   - Wenn: Zielfeld ist von gegnerischer Figur belegt.
   - Dann: Ziehen ist erlaubt; Schlagen ist nachträglich zulässig (separate Schlagregel).


   - Gegeben: wie oben.
   - Wenn: Zielfeld ist von eigener Figur belegt.
   - Dann: Ziehen ist nicht erlaubt (blockiert).


   - Gegeben: Figur steht im Haus.
   - Dann: Ziehen auf Rundkurs ist nicht erlaubt (nur Einsetzen erlaubt).


   - Gegeben: Berechnung ergibt keine gültige Zielposition (z.B. außerhalb Bretts/Logikfehler).
   - Dann: Ziehen ist nicht erlaubt.

## Eintritt in den Zielbereich
   - Gegeben: Zielposition liegt im Zielbereich der Figur.
   - Wenn: Wurf überschreitet nicht das Ziel; Zielfeld ist leer.
   - Dann: Ziehen ist erlaubt.


   - Gegeben: wie oben, aber Zielfeld im Zielbereich ist belegt (egal von wem).
   - Dann: Ziehen ist nicht erlaubt (kein Betreten belegter Zielfelder).


   - Gegeben: Wurf würde das Ziel überschreiten.
   - Dann: Ziehen in den Zielbereich ist nicht erlaubt.


   - Gegeben: Zielposition liegt nicht im Zielbereich (Standardfeld).
   - Dann: Regeln aus Abschnitt 2 anwenden.

## Schlagen (Interaktion auf Standardfeldern)
   - Gegeben: Ziel ist ein Standardfeld mit gegnerischer Figur.
   - Dann: Schlagen ist erlaubt.


   - Gegeben: Ziel ist ein Standardfeld mit eigener Figur.
   - Dann: Schlagen ist nicht erlaubt.


   - Gegeben: Ziel ist leer.
   - Dann: Schlagen ist nicht anwendbar.


   - Gegeben: Ziel liegt im Zielbereich (egal, wer dort steht).
   - Dann: Schlagen ist nicht erlaubt (Zielbereich ist schlagfrei).

## Feldbelegung / Blockaden (allgemein)
   - Gegeben: Feld ist leer.
   - Dann: Es gilt als „frei“.


   - Gegeben: Feld ist von gegnerischer Figur belegt.
   - Dann: Es gilt als „frei“ im Sinne von „nicht durch eigene Figur blockiert“.


   - Gegeben: Feld ist von eigener Figur belegt.
   - Dann: Es gilt als blockiert.

## Zielerreichung / Exaktheit
   - Gegeben: Eine Bewegung führt exakt in den Zielbereich, ohne zu überschreiten.
   - Dann: Ziel gilt als erreicht (bei zulässigem, freiem Zielfeld).


   - Gegeben: Bewegung würde den Zielbereich überschreiten.
   - Dann: Ziel gilt nicht als erreicht; Bewegung unzulässig.

## Zugverfügbarkeit (Zug überhaupt möglich?)
   - Gegeben: Mindestens eine Figur im Haus kann regelkonform eingesetzt werden.
   - Dann: Es existiert ein gültiger Zug.


   - Gegeben: Keine Figur kann eingesetzt werden, aber mindestens eine Figur auf dem Rundkurs kann regelkonform ziehen.
   - Dann: Es existiert ein gültiger Zug.


   - Gegeben: Weder Einsetzen noch Ziehen ist regelkonform möglich (z.B. Startfeld blockiert, Zielfelder blockiert/Überschreitung).
   - Dann: Kein gültiger Zug vorhanden.

## Spielsieg
   - Gegeben: Alle Figuren eines Spielers befinden sich im Ziel.
   - Dann: Spieler hat gewonnen.


   - Gegeben: Mindestens eine Figur ist nicht im Ziel.
   - Dann: Spieler hat noch nicht gewonnen.


   - (Randfall) Gegeben: Spieler ohne Figuren (leere Liste).
   - Dann: Erwartung definieren (typisch: gilt als gewonnen, da „alle im Ziel“ trivial wahr ist).
