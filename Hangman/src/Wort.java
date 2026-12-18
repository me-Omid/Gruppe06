import java.util.List;

/**
 * Ein einzelnes Ratewort mit Loesung, Schwierigkeitsgrad und Hinweisen.
 */
public class Wort {

    private final String loesung;
    private final Schwierigkeitsgrad schwierigkeitsgrad;
    private final List<String> hinweise;

    public Wort(String loesung, Schwierigkeitsgrad schwierigkeitsgrad, List<String> hinweise) {
        this.loesung = loesung.toUpperCase();
        this.schwierigkeitsgrad = schwierigkeitsgrad;
        this.hinweise = List.copyOf(hinweise);
    }

    public String gibLoesung() {
        return loesung;
    }

    public Schwierigkeitsgrad gibSchwierigkeitsgrad() {
        return schwierigkeitsgrad;
    }

    public int gibAnzahlHinweise() {
        return hinweise.size();
    }

    /** Liefert den Hinweis an der Position index oder null, wenn es keinen gibt. */
    public String gibHinweis(int index) {
        if (index < 0 || index >= hinweise.size()) {
            return null;
        }
        return hinweise.get(index);
    }

    @Override
    public String toString() {
        return loesung + " (" + schwierigkeitsgrad + ")";
    }
}
