package daten;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import logik.Schwierigkeitsgrad;

/**
 * Verwaltet die geladenen Nachrichten des Spiels.
 * Die Klasse ermöglicht das Laden von Nachrichten,
 * die Auswahl nach Schwierigkeitsgrad und die zufällige
 * Zusammenstellung von Nachrichten für eine Spielrunde.
 *
 * @see Nachricht
 * @see NachrichtenLeser
 * @see Schwierigkeitsgrad
 */
public class NachrichtenKatalog {

    /**
     * Liste aller erfolgreich geladenen Nachrichten.
     */
    private final List<Nachricht> nachrichten = new ArrayList<>();

    /**
     * Erstellt einen leeren Nachrichtenkatalog.
     * Die Nachrichten können anschließend mit der Methode
     * {@link #laden(String)} geladen werden.
     */
    public NachrichtenKatalog() {
    }

    /**
     * Lädt die Nachrichten aus der angegebenen Datei.
     * Bereits vorhandene Nachrichten werden vor dem Laden entfernt,
     * damit beim erneuten Laden keine doppelten Einträge entstehen.
     * Wenn keine gültigen Nachrichten geladen werden können,
     * bleibt der Katalog leer.
     *
     * @param dateipfad der Pfad zur Nachrichtendatei im Classpath
     * @return {@code true}, wenn mindestens eine gültige Nachricht
     *         geladen wurde, andernfalls {@code false}
     * @throws NullPointerException wenn der Dateipfad {@code null} ist
     */
    public boolean laden(String dateipfad) {

        NachrichtenLeser leser = new NachrichtenLeser();

        nachrichten.clear();

        nachrichten.addAll(leser.ladeNachrichten(dateipfad));

        return !nachrichten.isEmpty();
    }

    /**
     * Gibt alle Nachrichten des angegebenen Schwierigkeitsgrades
     * in einer neuen Liste zurück.
     * Die ursprüngliche Liste im Katalog bleibt unverändert.
     *
     * @param schwierigkeitsgrad der gewünschte Schwierigkeitsgrad
     * @return eine Liste der passenden Nachrichten oder eine
     *         leere Liste, wenn keine passenden Nachrichten vorliegen
     */
    public List<Nachricht> getNachrichten(
            Schwierigkeitsgrad schwierigkeitsgrad) {

        List<Nachricht> ergebnis = new ArrayList<>();

        for (Nachricht nachricht : nachrichten) {

            if (nachricht.getSchwierigkeitsgrad() == schwierigkeitsgrad) {

                ergebnis.add(nachricht);
            }
        }

        return ergebnis;
    }

    /**
     * Prüft, ob genügend Nachrichten für den angegebenen
     * Schwierigkeitsgrad vorhanden sind.
     * Die gewünschte Anzahl muss größer als null sein.
     *
     * @param schwierigkeitsgrad der gewünschte Schwierigkeitsgrad
     * @param anzahl die benötigte Anzahl an Nachrichten
     * @return {@code true}, wenn die Anzahl positiv ist und
     *         genügend Nachrichten vorhanden sind,
     *         andernfalls {@code false}
     */
    public boolean hatGenugNachrichten(
            Schwierigkeitsgrad schwierigkeitsgrad, int anzahl) {

        return anzahl > 0
                && getNachrichten(schwierigkeitsgrad).size() >= anzahl;
    }

    /**
     * Wählt zufällig die gewünschte Anzahl an Nachrichten
     * des angegebenen Schwierigkeitsgrades aus.
     * Jeder Listeneintrag wird höchstens einmal ausgewählt.
     * Die ursprüngliche Reihenfolge im Katalog bleibt erhalten.
     *
     * @param stufe der gewünschte Schwierigkeitsgrad
     * @param anzahl die Anzahl der auszuwählenden Nachrichten
     * @return eine unveränderbare Liste der ausgewählten Nachrichten
     * @throws IllegalArgumentException wenn die Anzahl nicht positiv
     *         ist oder nicht genügend Nachrichten vorhanden sind
     */
    public List<Nachricht> waehleNachrichten(
            Schwierigkeitsgrad stufe, int anzahl) {

        if (anzahl <= 0) {

            throw new IllegalArgumentException(
                    "Die Anzahl muss positiv sein.");
        }

        List<Nachricht> auswahl =
                new ArrayList<>(getNachrichten(stufe));

        if (auswahl.size() < anzahl) {

            throw new IllegalArgumentException(
                    "Nicht genug Nachrichten vorhanden.");
        }

        Collections.shuffle(auswahl);

        return List.copyOf(auswahl.subList(0, anzahl));
    }
}
