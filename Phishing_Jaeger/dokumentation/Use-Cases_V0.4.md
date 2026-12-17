# Phishing-Jäger – Use-Cases V0.4

Arbeitsentwurf vom 15.12.2026 · AP16 · mit KI-Unterstützung erstellt

Grundlage sind die Use-Cases V0.3 vom 09.10.2026, der lokale Implementierungsstand 99ae2de und das Testprotokoll vom 15.12.2026. Die bisherigen Kennungen bleiben erhalten. Abweichungen vom Entwurf V0.3 sind noch nicht vom Team freigegeben.

## Systemgrenze und Beteiligte

Der Spieler ist Hauptakteur aller acht Anwendungsfälle. Die Spielesammlung ist ein externes System für Start und Rückkehr. Diese Integration steht noch aus. UC-03 schließt UC-04 nach jeder Wertung zwingend ein («include»). Der Countdown gehört zum Spiel. UC-06 und UC-07 haben mittlere Priorität, alle übrigen hohe.

## UC-01 Spiel starten

**Ziel und Auslöser.** Der Spieler öffnet Phishing-Jäger, um eine Runde vorzubereiten.  
**Vorbedingung.** Das Einzelspiel ist startbereit.

1. Das Spiel begrüßt den Spieler auf A01 mit dem übergebenen Namen und zeigt den Tonstatus.
2. Der Spieler wählt „Spielen“.

**Varianten.** Bei fehlendem oder leerem Namen erscheint „Spieler“. „Zurück“ führt zu UC-08.  
**Ergebnis.** A02 erscheint. Es läuft noch kein Countdown. Der Aufruf aus der Sammlung ist in AP13 zu prüfen.

## UC-02 Schwierigkeitsgrad wählen

**Ziel und Auslöser.** Der Spieler möchte auf A02 eine passende Runde starten.  
**Vorbedingung.** Die Auswahl ist nach UC-01 oder UC-05 geöffnet.

1. Der Spieler wählt eine Stufe. Beim ersten Aufruf ist „Leicht“ vorausgewählt, später die zuletzt gewählte Stufe.
2. Mit „Runde starten“ lädt das Spiel die Nachrichten und wählt zehn passende Einträge zufällig ohne Zurücklegen aus.
3. Das Spiel bestimmt eine der zehn Positionen für die Spezialnachricht und öffnet A03 oder zunächst A05.

| Stufe | Zeit je Nachricht | Leben zu Beginn |
|---|---:|---:|
| Leicht | 20 s | 3 |
| Mittel | 15 s | 3 |
| Schwer | 10 s | 2 |

**Fehlerfall.** Ungültige Zeilen werden übersprungen. Fehlt die Datei oder bleiben weniger als zehn passende Einträge, erscheint eine Fehlermeldung. A02 bleibt geöffnet.  
**Ergebnis.** Die Runde beginnt mit null Punkten oder der Spieler kann die Auswahl erneut treffen.

## UC-03 Nachricht bewerten

**Ziel und Auslöser.** Der Spieler möchte eine neue Nachricht als „Echt“ oder „Betrug“ einstufen.  
**Vorbedingung.** Die Runde läuft und die Nachricht ist noch unbewertet.

1. A03 zeigt Absender, Betreff, Text, Fortschritt, Punkte, Leben und Restzeit. Der Countdown läuft.
2. Der Spieler wählt „Echt“ oder „Betrug“. Das Spiel stoppt die Zeit und wertet die Nachricht genau einmal.
3. Bei richtiger Antwort erhält der Spieler zehn Punkte plus einen Zeitbonus. Der Bonus entspricht fünf mal Restzeit geteilt durch die Zeitvorgabe, abgerundet auf ganze Punkte.
4. Das Spiel führt UC-04 aus.

**Varianten.**

- Vor der Spezialnachricht erscheint A05 ohne Lösung. Erst „Los geht’s“ startet die Bearbeitungszeit. Eine richtige Antwort verdoppelt Grundpunkte und Bonus dieser Nachricht. Endet die Runde vorher, entfällt die Spezialnachricht.
- Eine falsche Antwort oder ein Zeitablauf kostet ein Leben. Der Punktestand bleibt gleich. Weitere Eingaben zur selben Nachricht haben keine Wirkung.
- Ein Klick auf den Übungslink öffnet einen Hinweis. Die Zeit steht währenddessen still. Es öffnet sich keine Website.
- Der Spieler kann über UC-06 pausieren.

**Ergebnis.** Genau eine Wertung liegt vor. Der Spieler sieht die Erklärung auch nach Verlust des letzten Lebens.

## UC-04 Erklärung ansehen

**Ziel und Auslöser.** Nach der Wertung möchte der Spieler die richtige Einordnung verstehen.  
**Vorbedingung.** UC-03 hat eine Antwort oder einen Zeitablauf gewertet.

1. A04 erscheint innerhalb der Spielansicht. Die Rückmeldung lautet „Richtig!“, „Falsch!“ oder „Zeit abgelaufen!“.
2. Der Spieler vergleicht die Nachricht mit der richtigen Lösung und den Hinweisen. Punkte und Leben zeigen den aktuellen Stand. Die Zeit steht still.
3. Der Spieler wählt „Weiter“.

**Variante.** Nach der zehnten Nachricht oder dem Verlust des letzten Lebens folgt UC-05.  
**Ergebnis.** Sonst beginnt UC-03 mit der nächsten Nachricht. Eine erneute Bewertung der vorherigen Nachricht ist ausgeschlossen.

## UC-05 Rundenergebnis ansehen

**Ziel und Auslöser.** Der Spieler wählt nach der letzten Erklärung „Weiter“, um sein Ergebnis zu sehen.  
**Vorbedingung.** Alle zehn Nachrichten sind gewertet oder alle Leben verbraucht.

1. A07 zeigt Name, Punkte, Sterne und einen Lernhinweis. Gefüllte Sterne stehen für richtige Antworten, leere für die übrigen gewerteten Nachrichten.
2. Der Spieler wählt „Nochmal spielen“ und gelangt zu A02.

**Variante.** „Zur Sammlung“ führt zu UC-08.  
**Ergebnis.** Die Runde ist beendet. Eine Übermittlung an die Bestenliste ist im geprüften Einzelspiel nicht umgesetzt.

## UC-06 Spiel pausieren

**Ziel und Auslöser.** Der Spieler wählt auf A03 die Pause, um die Runde ohne Zeitverlust zu unterbrechen.  
**Vorbedingung.** Der Countdown läuft.

1. A06 erscheint und die Restzeit bleibt stehen.
2. Der Spieler wählt „Weiter spielen“.

**Varianten.** Auf A06 kann der Spieler den Ton ändern (UC-07) oder „Spiel abbrechen“ wählen (UC-08).  
**Ergebnis.** Beim Fortsetzen bleiben Nachricht, Punkte, Leben und Restzeit erhalten.

## UC-07 Ton einstellen

**Ziel und Auslöser.** Der Spieler möchte die akustische Rückmeldung ändern und betätigt den Tonschalter.  
**Vorbedingung.** A06 ist geöffnet.

1. Das Spiel wechselt zwischen „Ein“ und „Aus“ und aktualisiert die Anzeige.
2. Der Spieler setzt die Runde fort. Bei eingeschaltetem Ton erhält er je nach Wertung einen Ton für richtig, falsch oder Zeitablauf.

**Fehlerfall.** Bei fehlender Audiodatei bleibt das Spiel bedienbar.  
**Ergebnis.** Die Einstellung bleibt im selben Spielfenster erhalten. Die Pause endet durch das Umschalten allein nicht.

## UC-08 Zur Spielesammlung zurückkehren

**Ziel und Auslöser.** Der Spieler möchte das Spiel verlassen und wählt „Zurück“ auf A01 oder „Zur Sammlung“ auf A07.  
**Vorbedingung.** Das Spielfenster ist geöffnet.

1. Das Spiel beendet laufende Zeitmessung und Tonwiedergabe und schließt das Fenster.
2. Falls eine Rückkehrfunktion hinterlegt ist, ruft das Spiel sie nach dem Schließen auf.

**Abbruch während einer Runde.** Bei „Spiel abbrechen“ auf A06 oder beim Schließen des Fensters während der Runde erscheint „Spiel wirklich verlassen?“. Die Zeit steht still. „Ja“ bestätigt das Verlassen. „Nein“ oder das Schließen des Dialogs erhält die bisherige Ansicht. Nur ein zuvor laufender Countdown läuft weiter.  
**Ergebnis.** Im Einzelbetrieb schließt das Spiel. Die erneute Bedienbarkeit der Sammlung ist ein offenes Integrationsziel.

## Prüffälle aus V0.3

Die Kennungen dieser Tabelle gelten nur für das Use-Case-Dokument. Sie sind keine Ergebnisliste der Planfälle aus dem Testprotokoll.

| Fall | Bezug | Prüfkriterium |
|---|---|---|
| T01 | UC-01 | A01 begrüßt den Spieler mit dem übergebenen Namen. |
| T02 | UC-02 | Leicht startet mit 20 Sekunden, drei Leben und zehn unterschiedlichen Einträgen bei eindeutigen Testdaten. |
| T03 | UC-03/04 | Eine falsche Antwort kostet ein Leben. Die Lösung erscheint ohne zweiten Versuch. |
| T04 | UC-03/04 | Zeitablauf führt zu genau einer Wertung und zur Erklärung. |
| T05 | UC-03 | Doppelklick kurz vor Zeitablauf löst nur eine Wertung aus. |
| T06 | UC-03 | Der Übungslink öffnet keine Website. Die Zeit steht während des Hinweises still. |
| T07 | UC-03 | A05 verrät die Lösung nicht. Nur eine richtige Antwort bringt doppelte Punkte. |
| T08 | UC-06/07 | Beim Umschalten bleibt die Zeit stehen. Die nächste Wertung berücksichtigt die Einstellung. |
| T09 | UC-05 | Nach Verlust des letzten Lebens erscheint die Erklärung vor dem Ergebnis. |
| T10 | UC-08 | Dreimal aus der Sammlung starten und zurückkehren, ohne alte Zustände oder doppelte Ereignisse. Offen bis AP13, entspricht Planfall T12. |
| T11 | UC-02 | Bei fehlender Datei erscheint beim Rundenstart ein Hinweis. A02 bleibt geöffnet. Geänderte Erwartung gegenüber V0.3, noch abzustimmen. |

## Offene Abweichungen und Nachweise

- **T11.** V0.3 erwartet eine Rückkehr zur Sammlung bei fehlender Nachrichtendatei. Das Team muss entscheiden, ob diese Vorgabe bestehen bleibt. Der Fehler tritt beim Rundenstart auf, daher die Zuordnung zu UC-02.
- **Ton.** V0.3 und GUI-16 im Testprotokoll nennen Ticken und Endmelodie. In Tonsteuerung.java sind nur richtig.wav, falsch.wav und zeitAbgelaufen.wav zugeordnet. Vor Übernahme des Prüfergebnisses die getestete Version und die tatsächlich hörbaren Effekte abgleichen.
- **Sammlung.** Übergabe von Name, Stufe und Punkten an die Bestenliste sowie eine zentrale Toneinstellung mit dem Team klären. Die lokale Behebung von F-01 und F-02 belegt keine Integration.
- **Stand der Prüfung.** Das Testprotokoll vom 15.12.2026 dokumentiert 35 erfolgreiche JUnit-Tests. Der Auslieferungstest auf einem zweiten Rechner (Planfall T13) bleibt offen.

V0.4 ergänzt die Abläufe aus V0.3 anhand des Einzelspiels. Diagramm und frühere Änderungshistorie befinden sich in V0.3. Diese Fassung enthält nur die überarbeiteten textlichen Anwendungsfälle und Prüfkriterien.
