package daten;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import logik.Antwort;
import logik.Schwierigkeitsgrad;

/**
 * Liest Nachrichten aus einer Textdatei im Classpath.
 * Jede Zeile enthält sechs durch Semikolon getrennte Eigenschaften.
 * Ungültige Nachrichten werden übersprungen.
 * Die Datei wird mit der Zeichenkodierung UTF-8 gelesen.
 *
 * @see Nachricht
 * @see NachrichtenKatalog
 * @see Antwort
 * @see Schwierigkeitsgrad
 */
public class NachrichtenLeser {

    /**
     * Erstellt einen Nachrichtenleser zum Einlesen
     * von Nachrichten aus einer Textdatei.
     * Das Laden der Nachrichten erfolgt über die Methode
     * {@link #ladeNachrichten(String)}.
     */
    public NachrichtenLeser() {
    }

    /**
     * Öffnet eine Datei aus dem Classpath.
     * Wenn die Datei nicht gefunden wird, erscheint eine
     * Fehlermeldung auf der Standardfehlerausgabe.
     *
     * @param dateipfad der Pfad zur Datei im Classpath
     * @return der Eingabestrom der Datei oder {@code null},
     *         wenn die Datei nicht gefunden wurde
     * @throws NullPointerException wenn der Dateipfad {@code null} ist
     */
    private InputStream oeffneDatei(String dateipfad) {

        InputStream stream =
                NachrichtenLeser.class.getResourceAsStream(dateipfad);

        if (stream == null) {

            System.err.println("Datei nicht gefunden: " + dateipfad);
        }

        return stream;
    }

    /**
     * Lädt alle gültigen Nachrichten aus der angegebenen Datei.
     * Jede Zeile muss die folgenden sechs Eigenschaften enthalten:
     * Absender, Betreff, Inhalt, Lösung, Erklärung und Schwierigkeitsgrad.
     * Die Eigenschaften werden durch Semikolon getrennt.
     *
     * Zeilen mit einer falschen Anzahl von Eigenschaften,
     * leeren Textfeldern oder ungültigen Enum-Werten werden
     * übersprungen.
     *
     * Bei einer fehlenden Datei oder einem Lesefehler
     * wird eine leere Liste zurückgegeben.
     *
     * @param dateipfad der Pfad zur Nachrichtendatei im Classpath
     * @return eine Liste der erfolgreich geladenen Nachrichten
     *         oder eine leere Liste, wenn keine gültigen Nachrichten
     *         geladen werden konnten
     * @throws NullPointerException wenn der Dateipfad {@code null} ist
     */
    public List<Nachricht> ladeNachrichten(String dateipfad) {

        List<Nachricht> nachrichten = new ArrayList<>();

        try (InputStream stream = oeffneDatei(dateipfad)) {

            if (stream == null) {
                return nachrichten;
            }

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8))) {

                String zeile;

                while ((zeile = reader.readLine()) != null) {

                    String[] teile = zeile.split(";", -1);

                    // Anzahl der Eigenschaften überprüfen
                    if (teile.length != 6) {

                        System.err.println(
                                "Ung\u00FCltige Nachricht: " + zeile);

                        continue;
                    }

                    // Leere Eigenschaften überprüfen
                    if (teile[0].isBlank()
                            || teile[1].isBlank()
                            || teile[2].isBlank()
                            || teile[4].isBlank()) {

                        System.err.println(
                                "Leere Eigenschaft: " + zeile);

                        continue;
                    }

                    try {

                        // Strings in Enum-Werte umwandeln
                        Antwort antwort = Antwort.valueOf(teile[3]);

                        Schwierigkeitsgrad schwierigkeitsgrad =
                                Schwierigkeitsgrad.valueOf(teile[5]);

                        // Nachricht erstellen
                        Nachricht nachricht = new Nachricht(
                                teile[0],
                                teile[1],
                                teile[2],
                                antwort,
                                teile[4],
                                schwierigkeitsgrad
                        );

                        // Nachricht zur Liste hinzufügen
                        nachrichten.add(nachricht);

                    } catch (IllegalArgumentException e) {

                        System.err.println(
                                "Ung\u00FCltiger Enum-Wert: " + zeile);

                        continue;
                    }
                }
            }

        } catch (IOException e) {

            System.err.println(
                    "Fehler beim Lesen: " + dateipfad);

            nachrichten.clear();
        }

        return nachrichten;
    }
}




