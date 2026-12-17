# Phishing-Jäger · Persönliches KI-Nutzungsprotokoll

**Mohamed Abduljalil · darkIT · Gruppe 6 · Programmierprojekt WS 2026/27 · Stand 15.12.2026**

Dieses Protokoll folgt dem Leitfaden „Einsatz von KI im Rahmen des Programmierprojekts“ (Abschnitte 8–10, Tabelle 2). Eingesetzt wurden Claude (Anthropic, Claude Opus 5.5) und ChatGPT (OpenAI, Modellversion nicht festgehalten). Personenbezogene Daten oder Passwörter habe ich nicht eingegeben, mit der Ausnahme in K8.

## Übersicht

| Nr. | Datum | Werkzeug | Projektteil |
|---|---|---|---|
| K1 | 08.10. | Claude | Spielidee |
| K2 | 08.10. | Claude | Use-Cases V0.1 |
| K3 | 08.10. | Claude | GUI-Prototyp V0.1 |
| K4 | 09.10. | nicht festgehalten | Use-Cases und GUI V0.2 |
| K5 | 09.10. | Claude | Bewertung V0.2 |
| K6 | 09.10. | Claude | Use-Cases und GUI V0.3 |
| K7 | 10.10. | Claude | Sprachliche Überarbeitung |
| K8 | 12.10. | Claude | Vergleich mit Teamdokument |
| K9 | 17.10. | Claude | Abgabefassung Use-Cases und GUI |
| K10 | 25.10. | Claude | Leitfaden Analyse und Design |
| K11 | 25.10. | Claude | Klassen- und Sequenzdiagramme |
| K12 | 25.10. | Claude | Korrektur der Diagramme |
| K13 | 27.10.–01.11. | Claude | Projektplanung |
| K14 | 10.11. | ChatGPT | Arbeitspakete gliedern |
| K15 | Nov. | ChatGPT | Paket `daten` |
| K16 | ab 26.11. | ChatGPT | Paket `logik` |
| K17 | Dez. | ChatGPT | Paket `gui` |
| K18 | 14.12. | ChatGPT | Integration planen |
| K19 | Nov.–14.12. | ChatGPT | JUnit-Tests |
| K20 | 15.12. | ChatGPT | Fehler F-01 und F-02 |
| K21 | 15.12. | ChatGPT | Testprotokoll |
| K22 | 15.12. | ChatGPT | Bedienungsanleitung |
| K23 | 15.12. | ChatGPT | Javadoc |
| K24 | 15.12. | ChatGPT | Javadoc-Korrekturen und Regressionstest |
| K25 | 15.12. | ChatGPT | Build, JAR und Abgabeordner |
| K26 | 15.12. | Claude | Code-Review vor der Abgabe |
| K27 | 15.12. | ChatGPT, Claude | Dieses Protokoll |

## Herkunft des Programmcodes

Codezeilen in `src/main/java` ohne Leerzeilen und Kommentare. Javadoc-Kommentare zähle ich nicht, weil sie mit KI erstellt wurden (K23).

| Bereich | Codezeilen | Herkunft |
|---|---:|---|
| `logik`: Spiel, Spielrunde, Countdown, Schwierigkeitsgrad, Antwort, RundenBeobachter | 323 | selbst geschrieben, Erklärungen durch ChatGPT |
| `logik`: AntwortBewertung | 41 | von KI erzeugt und übernommen, wird nicht als eigener Code gezählt |
| `daten`: Nachricht, NachrichtenKatalog, NachrichtenLeser | 161 | selbst geschrieben, Erklärungen durch ChatGPT |
| `app`: Main | 11 | selbst geschrieben |
| `gui`: 9 Swing-Klassen | 983 | selbst geschrieben, Fehler von ChatGPT korrigieren lassen |
| **Eigener Code** | **1478** | |

Nicht als eigener Code gezählt: AntwortBewertung, Javadoc, JUnit-Tests (K19).

## 1 · Konzept, Entwurf und Planung

### K1 · Spielidee bewerten

| Angabe | Eintrag |
|---|---|
| Datum | 08.10.2026, ca. 14:48–14:53 Uhr |
| Werkzeug | Claude |
| Projektteil | Spielidee |
| Zweck und Prompt | Bewertung meiner Idee Tic-Tac-Toe und Sammlung von Alternativen. |
| KI-Ergebnis | Tic-Tac-Toe passt schlecht zum Thema und Umfang. Vier Alternativen, Empfehlung „Phishing-Jäger“. |
| Übernommen | Die Spielidee „Phishing-Jäger“. |
| Eigene Änderungen | Ich habe mich für diese Idee entschieden. |
| Prüfung | Abgleich mit den Pflichtanforderungen: Thema, drei Stufen, Ton, Überraschung, 1000 Zeilen. |
| Grenzen | Das verlinkte Video konnte die KI nicht ansehen. |

### K2 · Use-Cases V0.1

| Angabe | Eintrag |
|---|---|
| Datum | 08.10.2026, ca. 14:54–15:00 Uhr |
| Werkzeug | Claude |
| Projektteil | Use-Cases |
| Zweck und Prompt | „Schreib eine Entwurfsfassung der Use-Cases.“ Der Gruppenprototyp der Spielesammlung lag vor. |
| KI-Ergebnis | Entwurf mit zehn Use-Cases, sechs davon ausführlich, Diagramm und offene Fragen. |
| Übernommen | Aufbau und Grundabläufe als Grundlage. |
| Eigene Änderungen | Überarbeitung in K4. |
| Prüfung | Abgleich mit dem Leitfaden „Use-Cases“. |
| Grenzen | „System“ und „Zeitgeber“ waren fälschlich Akteure; in V0.2 korrigiert. |

### K3 · GUI-Prototyp V0.1

| Angabe | Eintrag |
|---|---|
| Datum | 08.10.2026, ca. 15:00–15:10 Uhr |
| Werkzeug | Claude |
| Projektteil | GUI-Prototyp |
| Zweck und Prompt | Entwurf des GUI-Prototyps nach dem Leitfaden. |
| KI-Ergebnis | Ansichten A01–A07, Navigationsdiagramm, Fehlertabelle, Checkliste. |
| Übernommen | Ansichten, IDs und Fehlertabelle als Grundlage. |
| Eigene Änderungen | Neutrale Antwortflächen, damit die Farbe die Lösung nicht verrät (K4). |
| Prüfung | Checkliste des GUI-Leitfadens. |
| Grenzen | Kein Test mit einer Testperson. |

### K4 · Use-Cases und GUI V0.2

| Angabe | Eintrag |
|---|---|
| Datum | 09.10.2026 |
| Werkzeug | nicht festgehalten |
| Projektteil | Use-Cases und GUI-Prototyp |
| Zweck und Prompt | Abläufe, Akteure und Testfälle präzisieren. Prompt nicht festgehalten. |
| KI-Ergebnis | Acht statt zehn Use-Cases, keine Systemakteure, neutrale Schaltflächen, Testfälle T01–T10. |
| Übernommen | Stand V0.2. |
| Eigene Änderungen | Welche Änderung von mir und welche von der KI stammt, ist nicht mehr zuzuordnen. |
| Prüfung | Durchsicht am 27.10.2026. |
| Grenzen | Werkzeug und Prompt nicht festgehalten. |

### K5 · Bewertung von V0.2

| Angabe | Eintrag |
|---|---|
| Datum | 09.10.2026, ca. 10:24–10:28 Uhr |
| Werkzeug | Claude |
| Projektteil | Use-Cases und GUI V0.2 |
| Zweck und Prompt | „Bewerte diese Änderungen“ mit beiden PDF-Dateien. |
| KI-Ergebnis | Stärken und Mängelliste (Kursvorlage, Nutzertest, Diagrammkreuzungen, «include»). |
| Übernommen | Mehrere Hinweise für V0.3 (K6). |
| Eigene Änderungen | Hinweise nicht automatisch übernommen. |
| Prüfung | Umsetzung in V0.3. |
| Grenzen | Die Moodle-Vorlagen lagen der KI noch nicht vor. |

### K6 · Use-Cases und GUI V0.3

| Angabe | Eintrag |
|---|---|
| Datum | 09.10.2026, ca. 10:28–10:45 Uhr |
| Werkzeug | Claude |
| Projektteil | Use-Cases, GUI-Prototyp, erster Protokollentwurf |
| Zweck und Prompt | „Füge die Verbesserungen ein.“ |
| KI-Ergebnis | Überarbeitete Fassungen V0.3 und ein erster Entwurf dieses Protokolls. |
| Übernommen | V0.3 als Arbeitsgrundlage. |
| Eigene Änderungen | Weitere Bearbeitung in K7–K9. |
| Prüfung | Spätere Durchsicht aller Projektschritte. |
| Grenzen | Punkteformel und Schnittstelle zur Sammlung noch offen. |

### K7 · Sprachliche Überarbeitung

| Angabe | Eintrag |
|---|---|
| Datum | 10.10.2026, ca. 14:05–14:15 Uhr |
| Werkzeug | Claude |
| Projektteil | Fließtexte in Use-Cases und GUI-Prototyp |
| Zweck und Prompt | „Humanisiere die beiden Dateien.“ |
| KI-Ergebnis | Umformulierte Einleitungen, Regeln und Bildunterschriften; Tabellen und Abläufe unverändert. |
| Übernommen | Die umformulierten Texte. |
| Eigene Änderungen | Keine einzeln festgehaltenen. |
| Prüfung | Inhaltliche Durchsicht. |
| Grenzen | Die Texte bleiben KI-formuliert. |

### K8 · Vergleich mit Teamdokument

| Angabe | Eintrag |
|---|---|
| Datum | 12.10.2026, ca. 06:24–06:29 Uhr |
| Werkzeug | Claude |
| Projektteil | Use-Cases, Abgleich im Team |
| Zweck und Prompt | „Vergleiche das Modell meines Teamkollegen mit unserem.“ |
| KI-Ergebnis | Fehlende Bestandteile (Kurzbeschreibung, Fehler-Nachbedingung, NFA) und Abstimmungspunkte. |
| Übernommen | Strukturhinweise für K9. |
| Eigene Änderungen | Auswahl der Ergänzungen. |
| Prüfung | Abgleich mit der Moodle-Vorlage. |
| Grenzen | Die hochgeladene PDF enthielt Name und Matrikelnummer des Teammitglieds. Ich habe vorher nicht um Zustimmung gefragt, weil mir das nicht bewusst war. Die Daten wurden nicht weiterverwendet; künftig entferne ich solche Angaben vor dem Hochladen. |

### K9 · Abgabefassung Use-Cases und GUI

| Angabe | Eintrag |
|---|---|
| Datum | 17.10.2026, ca. 15:05–15:20 Uhr |
| Werkzeug | Claude |
| Projektteil | Abgabe 18.10. |
| Zweck und Prompt | Gemeinsame Bestandteile aus den Teamdateien ergänzen und die finale Version erstellen. |
| KI-Ergebnis | LaTeX- und PDF-Dateien V1.0 mit ergänzten Abschnitten, markiert mit [NEU]. |
| Übernommen | Die Abgabefassung V1.0. |
| Eigene Änderungen | Name, Matrikelnummer und Gruppe eingetragen. |
| Prüfung | Durchsicht der [NEU]-Abschnitte. |
| Grenzen | Personenbezogene Daten aus den Teambeispielen wurden nicht übernommen. |

### K10 · Leitfaden Analyse und Design

| Angabe | Eintrag |
|---|---|
| Datum | 25.10.2026, ca. 10:50–11:00 Uhr |
| Werkzeug | Claude |
| Projektteil | Analyse und Design |
| Zweck und Prompt | Zusammenfassung von analysedesign_intro.pdf. |
| KI-Ergebnis | Zusammenfassung, Arbeitsschritte und Beispiel einer Substantiv-Verb-Analyse. |
| Übernommen | Als Orientierung. |
| Eigene Änderungen | Keine. |
| Prüfung | Termin mit der Projekteinführung abgeglichen. |
| Grenzen | Keine. |

### K11 · Klassen- und Sequenzdiagramme

| Angabe | Eintrag |
|---|---|
| Datum | 25.10.2026, ca. 11:01–11:45 Uhr |
| Werkzeug | Claude |
| Projektteil | Klassendiagramm, Sequenzdiagramme |
| Zweck und Prompt | „Erstelle die finale Datei“, danach eine Lernvorlage zum Nachzeichnen. |
| KI-Ergebnis | Vollständiger Entwurf (drei Pakete, Klassen- und Sequenzdiagramme, PlantUML) und eine kompakte Lernvorlage. |
| Übernommen | Klassenschnitt und Architektur als Grundlage. |
| Eigene Änderungen | Eigene überarbeitete Zwischenversion (lernvorlage_korrigiert.pdf). |
| Prüfung | Abgleich mit UC-03. |
| Grenzen | Die Architektur stammt aus dem KI-Vorschlag. |

### K12 · Korrektur der Diagramme

| Angabe | Eintrag |
|---|---|
| Datum | 25.10.2026, ca. 12:34–12:55 Uhr |
| Werkzeug | Claude |
| Projektteil | Abgabe 25.10. |
| Zweck und Prompt | „Bewerte diese Korrektur“, danach „Führe die Änderungen aus.“ |
| KI-Ergebnis | Rückmeldung zu Beziehungen und Multiplizitäten, korrigierte Diagramme, dreiseitige PDF. |
| Übernommen | Die korrigierte Fassung als Abgabe. |
| Eigene Änderungen | Meine Zwischenversion ergänzte Getter, istBeendet(), getRichtige() und den Regelhinweis. |
| Prüfung | Durchsicht der Diagramme. |
| Grenzen | Nicht von Hand gezeichnet. |

### K13 · Projektplanung

| Angabe | Eintrag |
|---|---|
| Datum | 27.10.2026, Anpassung 01.11.2026 |
| Werkzeug | Claude |
| Projektteil | Persönliche Projektplanung, Abgabe 30.10. |
| Zweck und Prompt | Projektplan auf Grundlage von persProjektplanung_main.pdf und meinem Stundenplan erstellen. |
| KI-Ergebnis | Plan mit 17 Arbeitspaketen (ca. 101 h), Dreipunktschätzung, Wochenplan, Meilensteinen, Risiken. |
| Übernommen | Der Plan als Abgabe. |
| Eigene Änderungen | Stundenplan bereitgestellt, Zeitblöcke am 01.11. angepasst. |
| Prüfung | Abgleich mit meinem Stundenplan. |
| Grenzen | Schätzungen ohne Erfahrungswerte. |

## 2 · Programmierung und Tests

### K14 · Arbeitspakete gliedern

| Angabe | Eintrag |
|---|---|
| Datum | 10.11.2026 |
| Werkzeug | ChatGPT |
| Projektteil | Projektplanung |
| Zweck und Prompt | Die Programmierung anhand der Projektplanung erklären und als Checkliste ausgeben. |
| KI-Ergebnis | Checkliste nach Arbeitspaketen. |
| Übernommen | Reihenfolge der Arbeitspakete. |
| Eigene Änderungen | Auswahl der nächsten Schritte. |
| Prüfung | Abgleich mit der Projektplanung. |
| Grenzen | Keine. |

### K15 · Paket `daten`

| Angabe | Eintrag |
|---|---|
| Datum | November 2026, fertig am 26.11. |
| Werkzeug | ChatGPT |
| Projektteil | Nachricht, NachrichtenKatalog, NachrichtenLeser, nachrichten.txt |
| Zweck und Prompt | Fragen zum Einlesen einer Textdatei, zu Enum-Werten und zur Zufallsauswahl. |
| KI-Ergebnis | Erklärungen und Hinweise. |
| Übernommen | Hinweise zur Umsetzung. |
| Eigene Änderungen | Die Klassen habe ich selbst geschrieben. |
| Prüfung | NachrichtenKatalogTest, NachrichtenLeserTest (fehlende, leere und ungültige Dateien). |
| Grenzen | Keine. |

### K16 · Paket `logik`

| Angabe | Eintrag |
|---|---|
| Datum | ab 26.11.2026 |
| Werkzeug | ChatGPT |
| Projektteil | Spiel, Spielrunde, Countdown, AntwortBewertung |
| Zweck und Prompt | Antworten bewerten, Zeitbonus berechnen, Countdown bei Antwort anhalten. |
| KI-Ergebnis | Die Klasse AntwortBewertung vollständig; für die übrigen Klassen Erklärungen. |
| Übernommen | AntwortBewertung (41 Codezeilen). |
| Eigene Änderungen | Spiel, Spielrunde, Countdown, Schwierigkeitsgrad, Antwort und RundenBeobachter selbst geschrieben. |
| Prüfung | AntwortBewertungTest, CountdownTest, SpielrundeTest, SpielrundeZustandTest, SpezialnachrichtTest, SpielTest. |
| Grenzen | AntwortBewertung zähle ich nicht als eigenen Code. Sie ersetzt die im Klassendiagramm geplante Klasse Bewertung. |

### K17 · Paket `gui`

| Angabe | Eintrag |
|---|---|
| Datum | Dezember 2026 |
| Werkzeug | ChatGPT |
| Projektteil | Neun Swing-Klassen, Timer, Ton, Spezialnachricht |
| Zweck und Prompt | Ich habe meinen Swing-Code eingegeben und um Fehlersuche und Korrektur gebeten. |
| KI-Ergebnis | Korrigierte Codestellen mit Erklärungen. |
| Übernommen | Die Korrekturen. |
| Eigene Änderungen | Die Klassen habe ich selbst geschrieben, die Korrekturen eingebaut und das Spiel getestet. |
| Prüfung | Manuelle Prüfungen GUI-01 bis GUI-19 im Testprotokoll. |
| Grenzen | Der Anteil der Korrekturen ist nicht für jede Zeile festgehalten. |

### K18 · Integration planen

| Angabe | Eintrag |
|---|---|
| Datum | 14.12.2026 |
| Werkzeug | ChatGPT |
| Projektteil | Schnittstelle zur Spielesammlung |
| Zweck und Prompt | Integration bis nach dem Teamtreffen verschieben. |
| KI-Ergebnis | Vorschlag, zuerst Tests und Dokumentation zu erledigen. |
| Übernommen | Reihenfolge. |
| Eigene Änderungen | Verschiebung selbst vorgeschlagen. |
| Prüfung | Rückkehr zur Sammlung isoliert in SpielTest geprüft. |
| Grenzen | Test T12 mit der Sammlung steht aus. |

### K19 · JUnit-Tests

| Angabe | Eintrag |
|---|---|
| Datum | November bis 14.12.2026 |
| Werkzeug | ChatGPT |
| Projektteil | src/test/java (8 Klassen, 35 Methoden) |
| Zweck und Prompt | Testfälle für meine Klassen erstellen und die Ausführung mit JUnit 5 erklären. |
| KI-Ergebnis | Testklassen und Befehle. |
| Übernommen | Die Testklassen. |
| Eigene Änderungen | Tests lokal ausgeführt und Fehler gemeldet; manuelle GUI-Prüfungen selbst durchgeführt. |
| Prüfung | 35 von 35 Tests bestanden, 17 von 19 GUI-Prüfungen am 14.12. |
| Grenzen | Testcode zähle ich nicht als eigenen Code. |

### K20 · Fehler F-01 und F-02

| Angabe | Eintrag |
|---|---|
| Datum | 15.12.2026 |
| Werkzeug | ChatGPT |
| Projektteil | ErgebnisPanel, HauptFenster, PausePanel, SpielPanel |
| Zweck und Prompt | Abgeschnittene Schaltfläche auf A07 und fehlende Rückfrage beim Schließen beheben. |
| KI-Ergebnis | Fehleranalyse und Korrekturen. |
| Übernommen | Kleinere Abstände auf A07, Rückfrage vor dem Schließen. |
| Eigene Änderungen | Eingebaut, getestet, mit Git gespeichert (99ae2de). |
| Prüfung | GUI-17 und GUI-18 bestanden. |
| Grenzen | Keine. |

## 3 · Dokumentation und Abgabe

### K21 · Testprotokoll

| Angabe | Eintrag |
|---|---|
| Datum | 15.12.2026 |
| Werkzeug | ChatGPT |
| Projektteil | docs/Testprotokoll.md |
| Zweck und Prompt | Meine Testergebnisse, Fehler und Wiederholungsprüfungen auf Deutsch festhalten. |
| KI-Ergebnis | Formuliertes Testprotokoll. |
| Übernommen | Der Text. |
| Eigene Änderungen | Testergebnisse geliefert. |
| Prüfung | Abgleich mit meinen Testergebnissen. |
| Grenzen | T12 und T13 offen. |

### K22 · Bedienungsanleitung

| Angabe | Eintrag |
|---|---|
| Datum | 15.12.2026 |
| Werkzeug | ChatGPT |
| Projektteil | docs/Bedienungsanleitung.pdf |
| Zweck und Prompt | Einseitige Anleitung für Kinder und Eltern. |
| KI-Ergebnis | Text, Beispiel, Stufentabelle und PDF. |
| Übernommen | Die PDF. |
| Eigene Änderungen | Keine. |
| Prüfung | Regeln mit dem Spiel abgeglichen. |
| Grenzen | Nicht mit Kindern getestet. |

### K23 · Javadoc

| Angabe | Eintrag |
|---|---|
| Datum | 15.12.2026 |
| Werkzeug | ChatGPT |
| Projektteil | 19 Java-Dateien |
| Zweck und Prompt | Deutsche Javadoc-Kommentare zu meinen Dateien ergänzen. |
| KI-Ergebnis | Kommentierte Dateifassungen. |
| Übernommen | Die Kommentare. |
| Eigene Änderungen | Keine an den Kommentaren. |
| Prüfung | Kompiliert, 35 von 35 Tests bestanden. |
| Grenzen | Kommentare zähle ich nicht als eigenen Code. |

### K24 · Javadoc-Korrekturen und Regressionstest

| Angabe | Eintrag |
|---|---|
| Datum | 15.12.2026 |
| Werkzeug | ChatGPT |
| Projektteil | Countdown, NachrichtenKatalog, NachrichtenLeser, Tonsteuerung |
| Zweck und Prompt | Neun Javadoc-Warnungen beheben und Tests neu ausführen. |
| KI-Ergebnis | Sechs Kommentare, drei dokumentierte leere Konstruktoren, Befehle für Javadoc und JUnit. |
| Übernommen | Alles. |
| Eigene Änderungen | Befehle lokal ausgeführt. |
| Prüfung | Javadoc ohne Warnungen; 35 von 35 Tests bestanden. |
| Grenzen | Keine. |

### K25 · Build, JAR und Abgabeordner

| Angabe | Eintrag |
|---|---|
| Datum | 15.12.2026 |
| Werkzeug | ChatGPT |
| Projektteil | Build-Skript, JAR, Abgabeordner, README |
| Zweck und Prompt | Build, Javadoc und ZIP für die Abgabe in einem Ablauf. |
| KI-Ergebnis | Git-Bash-Befehle, Skript AP17.sh, README. |
| Übernommen | Skript und README. |
| Eigene Änderungen | Lokal ausgeführt. |
| Prüfung | JAR unter Windows mit Java 22 gestartet. |
| Grenzen | Test auf einem zweiten Rechner (T13) offen. |

### K26 · Code-Review vor der Abgabe

| Angabe | Eintrag |
|---|---|
| Datum | 15.12.2026 |
| Werkzeug | Claude |
| Projektteil | Gesamtes Projekt |
| Zweck und Prompt | „Prüfe, ob das Projekt richtig ist.“ |
| KI-Ergebnis | Review-Bericht: kompiliert, 35/35 Tests, JAR startet; Hinweise zu Ton-Voreinstellung, Testprotokoll GUI-16, doppelten Stufenwerten und Integration. Kein Code geschrieben. |
| Übernommen | Die Hinweise wurden als Prüfpunkte für die Integration festgehalten. Aus diesem Review wurde bisher kein Code übernommen. |
| Eigene Änderungen | Keine Änderungen aufgrund dieses Reviews vorgenommen. |
| Prüfung | Keine zusätzlichen Prüfungen aufgrund dieses Reviews durchgeführt. Die im Review genannten Ergebnisse zu Kompilierung, Tests und JAR-Start sind Angaben des KI-Berichts. |
| Grenzen | Das Review erfolgte laut Bericht ohne Bildschirm- und Tonprüfung. Die Hinweise zu Ton-Voreinstellung, GUI-16, doppelten Stufenwerten und Integration werden beim Zusammenführen der Spiele bewertet. Bis dahin bleiben sie ungeprüft. |

### K27 · Dieses Protokoll

| Angabe | Eintrag |
|---|---|
| Datum | 15.12.2026 |
| Werkzeug | ChatGPT, Claude |
| Projektteil | KI-Nutzungsprotokoll |
| Zweck und Prompt | Meine Angaben zur KI-Nutzung als Protokoll nach Tabelle 2 des Leitfadens formulieren. |
| KI-Ergebnis | Dieses Protokoll. |
| Übernommen | Der Text. |
| Eigene Änderungen | Angaben zur Herkunft des Codes geliefert. |
| Prüfung | Jeden Eintrag gelesen und mit meinem Git-Verlauf abgeglichen. |
| Grenzen | Einzelne Angaben aus Oktober beruhen auf Erinnerung. |

## Anhang · JUnit-Testbestand

| Klasse | Methoden | Schwerpunkt |
|---|---:|---|
| NachrichtenKatalogTest | 4 | fehlende und leere Datei, erneutes Laden, Auswahl ohne Wiederholung |
| NachrichtenLeserTest | 1 | ungültige Zeilen überspringen |
| AntwortBewertungTest | 6 | Bewertung, Punkte, Lebensverlust |
| CountdownTest | 8 | Zeitgrenzen, Pause, Neustart, einmalige Antwort |
| SpezialnachrichtTest | 3 | doppelte Punkte, falsche Antwort, Zeitablauf |
| SpielrundeTest | 6 | Rundenverlauf, Stufen, letztes Leben, verspätete Ereignisse |
| SpielrundeZustandTest | 5 | Zustandswechsel, Pause |
| SpielTest | 2 | Neustart, Rückkehr, zu wenige Nachrichten |
| **Gesamt** | **35** | |
