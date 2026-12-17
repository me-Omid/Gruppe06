# Phishing-Jäger – Testprotokoll

**Stand 15.12.2026 · AP16 · Schritt 16.5 · Arbeitskopie auf Basis von `99ae2de` (AP15)**

## Aktueller Stand der Prüfungen

Die manuellen Wiederholungsprüfungen für GUI-17 und GUI-18 waren laut Rückmeldung des Testers erfolgreich. F-01 und F-02 sind im Einzelbetrieb behoben. Die ursprünglichen Befunde stehen in Abschnitt 3, die Ergebnisse der Wiederholungsprüfungen in Abschnitt 5.

**AP16 · Abschlussprüfung am 15.12.2026** – Alle 35 JUnit-Tests bestanden in 311 ms. Javadoc erzeugte die HTML-Dokumentation ohne Fehler oder Warnungen. Einzelheiten und Nachweise stehen in Abschnitt 7.

T1–T11 sind bestanden. T12 (Spielesammlung, AP13) und T13 (Auslieferung, AP17) stehen noch aus.

## Prüfstand vom 14.12.2026 (AP14)

## 1. Ergebnis und Testumgebung

Im Einzelbetrieb bestanden alle 35 JUnit-Tests und 17 von 19 manuellen GUI-Tests. Zwei Fehler waren zu diesem Zeitpunkt offen.

| Testart | Ausgeführt | Bestanden | Nicht bestanden |
|---|---:|---:|---:|
| JUnit | 35 | 35 | 0 |
| Manuelle GUI-Tests | 19 | 17 | 2 |
| Gesamt | 54 | 52 | 2 |

Die Quote von 96,3 % bezieht sich auf die ausgeführten Tests. Die Planfälle T1–T13 ordnen diese Ergebnisse den Prüfzielen zu und zählen nicht als zusätzliche Durchläufe.

- Teststand – Arbeitskopie auf Basis von Git-Commit `fe929de` mit ergänzten AP14-Tests und Testdaten.
- Testumgebung – Windows, Git Bash und VS Code. Kompiliert mit javac 22.0.2, `--release 17` und UTF-8. Die Tests liefen unter Java 22.0.2. Ein Lauf unter Java 17 ist nicht belegt.
- Prüfgrundlage – Projektplanung, Abschnitte 11 und 12, Use-Cases V0.3, S. 10–11, GUI-Prototyp V0.3, S. 3 und 7.
- Nachweise – JUnit-Konsolenausgabe und XML-Bericht, Bildschirmaufnahmen, Screenshots und Rückmeldungen des Testers vom 14.12.2026.

## 2. Automatisierte Tests vom 14.12.2026

Nach vollständiger Neukompilierung in getrennte, leere Ausgabeverzeichnisse wurden am 14.12.2026 alle 35 Tests mit JUnit Platform Console Standalone 1.13.4 erfolgreich ausgeführt (Exit-Code 0). Der XML-Bericht für JUnit Jupiter weist 35 Tests, 0 übersprungene Tests, 0 fehlgeschlagene Prüfungen und 0 Fehler aus. Die gemeldete Laufzeit der Testsuite betrug 0,27 s.

| Testklasse | Bestanden | Prüfschwerpunkt |
|---|---:|---|
| NachrichtenKatalogTest | 4/4 | Fehlende und leere Datei, erneutes Laden, Auswahl ohne Wiederholung |
| NachrichtenLeserTest | 1/1 | Ungültige Zeilen überspringen und gültige Nachrichten lesen |
| AntwortBewertungTest | 6/6 | Bewertung, Punkte und Lebensverlust |
| CountdownTest | 8/8 | Zeitgrenzen, Pause, Neustart und einmalige Antwortannahme |
| SpezialnachrichtTest | 3/3 | Doppelte Punkte, falsche Antwort und Zeitablauf |
| SpielrundeTest | 6/6 | Rundenverlauf, Schwierigkeitsgrade, Verlust des letzten Lebens und verspätete Ereignisse |
| SpielrundeZustandTest | 5/5 | Zustandswechsel, Pause und Rückmeldungen |
| SpielTest | 2/2 | Neustart, Rückkehr und abgelehnter Rundenstart mit neun Nachrichten |

Ein früherer Lauf erfasste nur 34 Tests. In `out` lag eine ältere Version von `SpielTest.class`. Nach der Korrektur wurde auch `rundeStartetNichtMitNeunNachrichten()` erfasst. Maßgeblich ist der Bericht `TEST-junit-jupiter.xml` vom 14.12.2026 um 19:05:01 Uhr.

## 3. Manuelle GUI-Tests vom 14.12.2026

Alle Einträge beziehen sich auf den 14.12.2026. „Bestanden“ gilt jeweils für den beschriebenen Prüfumfang im Einzelbetrieb.

| ID | Prüfschritt und Soll | Beobachtetes Ergebnis | Status |
|---|---|---|---|
| GUI-01 | Spiel öffnen und Begrüßung sowie Startaktionen prüfen. | „Hallo Spieler!“, „Spielen“, „Zurück“ und „Ton: aus“ waren sichtbar. | Bestanden |
| GUI-02 | „Spielen“ wählen. Drei Stufen sollen erscheinen, „Leicht“ soll vorausgewählt sein. | Alle drei Stufen waren sichtbar. „Leicht“ war markiert. | Bestanden |
| GUI-03 | Stufe wechseln und über „Zurück“ und „Spielen“ erneut öffnen. Die Auswahl soll eindeutig bleiben. | Nur eine Stufe war markiert. „Schwer“ blieb nach der Rückkehr ausgewählt. | Bestanden |
| GUI-04 | Jede Stufe mit Nachricht 1/10 und null Punkten starten. Zeit und Leben mit FA2 vergleichen. | Leicht 20 s und 3 Leben, Mittel 15 s und 3 Leben, Schwer 10 s und 2 Leben. Alle starteten mit 0 Punkten bei 1/10. | Bestanden |
| GUI-05 | Richtig antworten. Punkte sollen steigen, Leben erhalten bleiben und die Zeit anhalten. | „Echt“ war richtig. Bei 12 s stieg der Stand von 0 auf 14 Punkte. Alle 3 Leben blieben erhalten. | Bestanden |
| GUI-06 | Falsch antworten. Genau ein Leben soll entfallen, die Lösung erscheinen. | Bei „Betrug“ statt „Echt“ sank die Zahl der Leben von 3 auf 2. Der Stand blieb bei 56 Punkten. Die Erklärung erschien. | Bestanden |
| GUI-07 | Auf „Schwer“ die Zeit verstreichen lassen und weiter warten. Nur ein Leben soll entfallen. | Bei 0 s erschien „Zeit abgelaufen!“. Ein Leben und 0 Punkte blieben. Kein weiterer Abzug während der Wartezeit. | Bestanden |
| GUI-08 | Pausieren und fortsetzen. Restzeit und Spielstand sollen erhalten bleiben. | Mittel blieb bei 15 s, 2 Leben und 56 Punkten. Schwer blieb bei 8 s, 2 Leben und 0 Punkten. Danach lief die Zeit weiter. | Bestanden |
| GUI-09 | „Spiel abbrechen“ wählen und beide Dialogoptionen prüfen. | „Nein“ erlaubte die Fortsetzung. „Ja“ schloss das Fenster ohne Ergebnisanzeige oder gemeldeten Terminalfehler. | Bestanden |
| GUI-10 | Spezialnachricht richtig beantworten. Die doppelte Punktzahl soll gutgeschrieben werden. | Mittel stieg von 14 auf 42, Schwer von 28 auf 56 Punkte. Beide Male gab es 28 statt 14 Punkte. | Bestanden |
| GUI-11 | Spezialnachricht falsch beantworten oder Zeit ablaufen lassen. Keine doppelte Strafe. | Der Tester bestätigte je ein verlorenes Leben, unveränderte Punkte und eine Erklärung. | Bestanden |
| GUI-12 | Letztes Leben verlieren. Nach der Rückmeldung soll A07 erscheinen. | Mittel endete mit 5 von 8 richtigen Antworten und 84 Punkten, Schwer mit 3 von 5 und 56 Punkten. | Bestanden |
| GUI-13 | Zehn Nachrichten mit verbleibenden Leben abschließen. Die Runde soll nach Nachricht 10 enden. | Auf „Leicht“ erschien A07 nach 10 von 10 richtigen Antworten mit 153 Punkten. | Bestanden |
| GUI-14 | Sterne, Treffer, Punkte und Tipp mit der Runde vergleichen. | 10 volle Sterne bei 10/10 und 153 Punkten. 4 volle und 3 leere Sterne bei 4/7 und 56 Punkten. Der Tipp war sichtbar. | Bestanden |
| GUI-15 | „Nochmal spielen“ wählen. Die neue Runde soll ohne alte Punkte beginnen. | Nach 153 Punkten startete „Mittel“ bei Nachricht 1/10 mit 0 Punkten und 3 Leben. | Bestanden |
| GUI-16 | Ton in der Pause aus- und einschalten. Anzeige und hörbare Effekte sollen übereinstimmen. | Der Tester bestätigte die Stummschaltung und erneute Wiedergabe von Erfolgs- und Fehlerton, Ticken und Endmelodie. | Bestanden |
| GUI-17 | Eine pausierte Runde über X schließen. Vor dem Verlassen soll eine Rückfrage erscheinen. | Das Fenster schloss sich sofort ohne Rückfrage. Siehe F-02. | Nicht bestanden |
| GUI-18 | Fenster maximieren und auf Mindestgröße verkleinern. Alle Bedienelemente sollen nutzbar bleiben. | Der Countdown lief weiter. Auf A07 war „Zur Sammlung“ bei Mindestgröße fast vollständig abgeschnitten. Siehe F-01. | Nicht bestanden |
| GUI-19 | Mehrere Runden ohne Neustart der Anwendung beginnen. Alte Spielstände dürfen nicht übernommen werden. | Leicht und Mittel wurden abgeschlossen, Schwer wurde danach gestartet. In dieser Folge traten kein sichtbarer Absturz und keine Übernahme alter Punkte auf. | Bestanden |

## 4. Abgleich mit den Planfällen T1–T13

Am 14.12.2026 waren T1–T11 bestanden. T12 und T13 sind zurückgestellt. Die beiden GUI-Fehler wurden am 15.12.2026 erneut geprüft (Abschnitt 5).

| Fall | Geplanter Test und Soll | Nachweis oder verbleibende Prüfung | Stand |
|---|---|---|---|
| T1 | Gültigen Katalog laden, mindestens 10 Nachrichten je Stufe. | Die Quelldatei enthält je 10 Einträge. Alle drei Stufen ließen sich starten (GUI-04). | Bestanden |
| T2 | Ohne Nachrichtendatei starten. Verständliche Meldung ohne Absturz. | Beim Rundenstart ohne nachrichten.txt erschien „Die Nachrichten konnten nicht geladen werden.“ Die Stufenauswahl blieb sichtbar. Die Konsole meldete „Datei nicht gefunden: /nachrichten.txt“. Kein Absturz erkennbar. | Bestanden |
| T3 | Betrugsnachricht mit „Betrug“ beantworten. Mehr Punkte bei gleicher Lebenszahl. | GUI-10 auf Mittel, 14 auf 42 Punkte bei 3 Leben. | Bestanden |
| T4 | Betrugsnachricht mit „Echt“ beantworten. Ein Leben verlieren und Lösung sehen. | Aufnahme 18:08:07, ca. 00:50–00:52. Fünfte Nachricht, 1 auf 0 Leben, Lösung „Betrug“. | Bestanden |
| T5 | Bis 0 s warten. Genau ein Leben verlieren. | GUI-07, 2 auf 1 Leben. | Bestanden |
| T6 | Doppelklick und Klick beim Zeitablauf. Genau eine Wertung. | Der Tester bestätigte bei Doppelklicks auf richtige und falsche Antworten jeweils nur eine Wertung. Auch beim Klick unmittelbar am Zeitlimit gab es keine doppelte Wertung. | Bestanden |
| T7 | Letztes Leben verlieren. Erst Erklärung, dann Ergebnis. | GUI-12 auf Mittel und Schwer. | Bestanden |
| T8 | Übungslink anklicken. Warnhinweis, kein Browserstart und angehaltener Countdown. | Bei Nachricht 4 blieb die Restzeit während der Warnung bei 11 s. Laut Tester öffnete sich keine Webseite. Nach „OK“ lief die Zeit weiter. „Betrug“ wurde bei 4 s als richtig gewertet. | Bestanden |
| T9 | Bei 12 s pausieren und mit 12 s fortsetzen. | Der Tester pausierte bei 12 s für mindestens fünf Sekunden. Beim Fortsetzen standen weiterhin 12 s zur Verfügung. Nachricht, Punkte und Leben blieben gleich. Der Countdown lief normal weiter. | Bestanden |
| T10 | Ton ausschalten und falsch antworten. Kein Fehlerton. | GUI-16, Stummschaltung durch den Tester bestätigt. | Bestanden |
| T11 | Zehn Runden prüfen. Höchstens eine Spezialnachricht je Runde und doppelte Punkte bei richtiger Antwort. | Der Tester bestätigte für zehn Runden höchstens eine Spezialnachricht je Runde. Richtige Spezialantworten brachten doppelte Punkte. Nachfolgende normale Nachrichten wurden wieder regulär bewertet. Einzelpositionen wurden nicht protokolliert. | Bestanden |
| T12 | Dreimal aus der Sammlung starten und zurückkehren. Keine alte Runde und kein alter Countdown. | Gemeinsame Schnittstelle und Spielesammlung erforderlich. | Zurückgestellt bis AP13 |
| T13 | JAR auf einem zweiten Rechner starten. Nachrichten und Töne müssen verfügbar sein. | Auslieferungstest mit der vorgesehenen JAR steht aus. | Zurückgestellt bis AP17 |

**Nachweise zu den ergänzenden Prüfungen**

- T2 – Getrennter Testklassenpfad mit Programmklassen und Tönen, ohne Nachrichtendatei. Screenshots der Fehlermeldung und der Git-Bash-Ausgabe. Die Originaldatei blieb im Projekt erhalten.
- T8 – Screenshots um 18:48:58 und 18:49:15 sowie Bestätigung des Testers zum Zeitverlauf und zum Ausbleiben eines Browseraufrufs.
- T6, T9 und T11 – Manuelle Prüfungen mit schriftlicher Bestätigung des Testers. Die Aufnahmen zu GUI-10 zeigen ergänzend die doppelte Wertung bei richtigen Spezialantworten.

## 5. Fehler und Wiederholungsprüfungen

Die ursprünglichen Beobachtungen und Aufnahmen stammen vom 14.12.2026. Der Tester bestätigte am 15.12.2026 den Erfolg der durchgeführten manuellen Prüfungen zusammenfassend. Die einzelnen Prüfschritte sind im Folgenden als Sollverhalten beschrieben. Der zugehörige AP15-Commit ist `99ae2de`.

### F-01 · GUI-18 · A07 · NFA1

1. Fenster auf die Mindestgröße von 800 × 600 Pixeln verkleinern.
2. Eine Runde beenden und die untere Schaltfläche auf A07 prüfen.

**Ist** – Von „Zur Sammlung“ war fast nur der obere Rand sichtbar. Die Beschriftung fehlte.

**Soll** – Beide Schaltflächen sind vollständig sichtbar und bedienbar.

**Nachweis** – Aufnahme 18:31:54, ca. 00:39–00:41.

**Wiederholungsprüfung am 15.12.2026 · GUI-18** – Auf A07 bei 800 × 600 Pixeln und bei maximiertem Fenster prüfen, ob beide Schaltflächen vollständig sichtbar und bedienbar sind und „Zur Sammlung“ lesbar ist.

**Ergebnis** – Bestanden. Der Tester meldete keine abgeschnittene Schaltfläche mehr. F-01 behoben.

### F-02 · GUI-17 · UC-08

1. Eine Runde starten und pausieren.
2. Das Fenster über X schließen.

**Ist** – Das Fenster schloss sich ohne Bestätigung. Der Spieler konnte die Runde nicht fortsetzen.

**Soll** – Die Rückfrage erscheint vor dem Schließen. „Nein“ erhält den Spielstand. „Ja“ beendet die Runde.

**Nachweis** – Aufnahme 18:25:55, ca. 02:05–02:06.

**Wiederholungsprüfung am 15.12.2026 · GUI-17** – Während einer laufenden und einer pausierten Runde über X schließen. Prüfen, ob die Rückfrage erscheint, „Nein“ den Spielstand erhält und „Ja“ die Runde beendet.

**Ergebnis** – Bestanden. Das Fenster schloss sich nicht mehr ohne Rückfrage. F-02 im Einzelbetrieb behoben. Die Rückkehr zur Spielesammlung wird gesondert in T12 geprüft.

## 6. Grenzen der Aussagekraft

Der Start mit einem von der Sammlung übergebenen Namen (FA1) und die Startzeit von höchstens zwei Sekunden (NFA2) sind im Einzelbetrieb nicht nachgewiesen. Die Aufnahmen zeigen beschriftete Schaltflächen und textliche Rückmeldungen (NFA3). Der vollständige Abgleich mit dem Teamdesign (NFA4) bleibt offen. Die Dateitests decken Teile von NFA5 ab. Die Prüfung der Pakettrennung (NFA6) gehört zur Quellcodeprüfung. Ein Nutzertest mit der Zielgruppe ist in diesem Protokoll nicht dokumentiert.

## 7. Regressionstest und Javadoc-Prüfung · 15.12.2026

### 7.1 Automatisierte Tests

Vor der Korrektur der Javadoc-Warnungen bestanden 35 von 35 Tests in 348 ms. Nach der Korrektur wurden die Programm- und Testklassen mit `javac -encoding UTF-8 --release 17` in getrennte, neue Ausgabeverzeichnisse kompiliert. Der JUnit Platform Console Launcher 1.13.4 verwendete diese Klassen und das Verzeichnis `resources`.

| Abschlusslauf | Ergebnis |
|---|---:|
| Gefundene Tests | 35 |
| Gestartete Tests | 35 |
| Erfolgreiche Tests | 35 |
| Übersprungen / abgebrochen / fehlgeschlagen | 0 / 0 / 0 |
| Erfolgreiche Testcontainer | 11 von 11 |
| Laufzeit der Tests | 311 ms |
| Exit-Code | 0 |

Die Meldungen zur fehlenden Datei und zu ungültigen Nachrichten stammen aus den Negativtests. Die zugehörigen Prüfungen bestanden.

**Einordnung der früheren Testzahlen** – Für AP15 liegen eine Konsolenausgabe mit 35 erfolgreichen Tests und eine Rückmeldung über 33 erfolgreiche Tests vor. Die Ursache der Abweichung ist ungeklärt. Für AP16 ist der oben dokumentierte Abschlusslauf maßgeblich. Die Testzahlen der einzelnen Läufe werden getrennt ausgewiesen.

### 7.2 Javadoc

Der erste Prüflauf meldete neun Warnungen. In `Countdown` fehlten Kommentare für drei Felder und drei Enum-Konstanten. Diese Kommentare wurden ergänzt. Die Klassen `NachrichtenKatalog`, `NachrichtenLeser` und `Tonsteuerung` erhielten jeweils einen expliziten, dokumentierten parameterlosen Konstruktor.

Die erneute Generierung für die 19 Quelldateien in `daten`, `logik` und `gui` mit `--release 17 -private -Xdoclint:all -Werror` war erfolgreich. Es gab **0 Fehler und 0 Warnungen** (Exit-Code 0).

Die Sichtprüfung umfasste die Startseite, die Paketübersichten von `gui` und `logik` sowie die Konstruktor- und Methodenübersicht von `Spielrunde`. Die deutschen Klassentexte und Umlaute waren lesbar. Auf der Startseite fehlten die Paketbeschreibungen. Die Detailansicht der Methoden wurde nicht separat geprüft.

### 7.3 Nachweise und Umfang

Die Konsolenausgaben vom 15.12.2026 belegen beide JUnit-Läufe, die neun anfänglichen Warnungen und den erfolgreichen Javadoc-Prüflauf. Für die Sichtprüfung liegen Bildschirmaufnahmen der genannten HTML-Seiten vor. Die manuellen Ergebnisse aus Abschnitt 5 beziehen sich auf AP15. T12 und T13 bleiben ausstehend.
