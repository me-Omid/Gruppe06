# Phishing-Jäger

Einzelspiel von Mohamed Abduljalil · Gruppe 6 · Programmierprojekt WS 2026/27

## Starten

Java 17 oder neuer wird benötigt. Im Ordner `Phishing-Jaeger`:

    java -jar programm/Phishing-Jaeger.jar

## Inhalt

| Ordner | Inhalt |
|---|---|
| `programm/` | ausführbare JAR-Datei mit Nachrichten und Tönen |
| `quellcode/` | Java-Quellen (`src/main/java`: Pakete `app`, `gui`, `logik`, `daten`) und Ressourcen |
| `tests/` | JUnit-5-Tests, Testdateien und Testprotokoll |
| `dokumentation/` | Bedienungsanleitung, Klassen- und Sequenzdiagramm, Use-Cases, Javadoc (`javadoc/index.html`) |
| `ki-nutzung/` | KI-Nutzungsprotokoll |

## Tests ausführen

Benötigt `junit-platform-console-standalone` (nicht enthalten). Vom Ordner `Phishing-Jaeger` aus:

    javac -encoding UTF-8 -d out $(find quellcode/src -name "*.java")
    cp -r quellcode/resources/* out/
    javac -encoding UTF-8 -cp out:junit.jar -d out-test $(find tests/src -name "*.java")
    cp -r tests/resources/* out-test/
    java -jar junit.jar execute -cp out:out-test --scan-classpath
