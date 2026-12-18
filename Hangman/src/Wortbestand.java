import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Verwaltet alle Ratewoerter und waehlt passende Woerter aus.
 *
 * Thema: Naturwissenschaft, Physik, Informatik und IQ / Denksport.
 * Die Hinweise sind bewusst raetselhaft ("puzzley") formuliert und werden
 * mit jedem Hinweis konkreter.
 */
public class Wortbestand {

    private final List<Wort> woerter = new ArrayList<>();
    private final Random zufall = new Random();

    public Wortbestand() {
        ladeWoerter();
    }

    // =====================================================================
    //  ADD YOUR OWN WORDS HERE
    // ---------------------------------------------------------------------
    //  Rules (please follow):
    //   * EASY   -> short words   (4-5 letters)
    //   * MEDIUM -> medium words  (6-7 letters)
    //   * HARD   -> long words    (8+ letters)
    //   * Exactly 3 hints per word, written as little riddles.
    //   * Only A-Z (no accents), because letters are guessed one by one.
    //
    //  Add a new word:
    //      addWort("ATOM", Schwierigkeitsgrad.EASY,
    //              "Riddle 1", "Riddle 2", "Riddle 3");
    // =====================================================================
    public void ladeWoerter() {
        woerter.clear();

        // ---------------------------- EASY (4-5) -------------------------
        addWort("ATOM", Schwierigkeitsgrad.EASY,
                "I am the smallest piece of an element.",
                "A nucleus sits at my centre.",
                "Protons, neutrons and electrons build me.");
        addWort("WAVE", Schwierigkeitsgrad.EASY,
                "I carry energy, but never matter.",
                "Sound and light both travel as me.",
                "I rise to a crest and dip to a trough.");
        addWort("MASS", Schwierigkeitsgrad.EASY,
                "I am not the same as weight.",
                "I count how much matter you contain.",
                "Kilograms are my unit.");
        addWort("LENS", Schwierigkeitsgrad.EASY,
                "I bend light to my will.",
                "You find me in glasses and cameras.",
                "I make tiny things look big.");
        addWort("ACID", Schwierigkeitsgrad.EASY,
                "I turn blue litmus paper red.",
                "Lemon juice and vinegar hide me.",
                "My pH lies below seven.");
        addWort("FORCE", Schwierigkeitsgrad.EASY,
                "I am simply a push or a pull.",
                "Newton gave me a unit.",
                "Mass times acceleration equals me.");
        addWort("LIGHT", Schwierigkeitsgrad.EASY,
                "I am the fastest traveller in the universe.",
                "I race at 300,000 km per second.",
                "I am both a particle and a wave.");
        addWort("ORBIT", Schwierigkeitsgrad.EASY,
                "I am the path a moon takes around a planet.",
                "Gravity keeps travellers on me.",
                "Earth completes one of me each year.");
        addWort("PRIME", Schwierigkeitsgrad.EASY,
                "Only one and myself divide me evenly.",
                "I am 2, 3, 5, 7 and beyond.",
                "I cannot be split into smaller factors.");
        addWort("LOGIC", Schwierigkeitsgrad.EASY,
                "I am the study of correct reasoning.",
                "I deal in true and false.",
                "Computers and philosophers both rely on me.");
        addWort("COMET", Schwierigkeitsgrad.EASY,
                "I am a dirty snowball in space.",
                "Near the Sun I grow a glowing tail.",
                "Halley's is a famous one of me.");
        addWort("RATIO", Schwierigkeitsgrad.EASY,
                "I compare two amounts.",
                "You can write me with a colon.",
                "Pi compares a circle's circumference to its diameter.");

        // --------------------------- MEDIUM (6-7) ------------------------
        addWort("ENERGY", Schwierigkeitsgrad.MEDIUM,
                "I can neither be created nor destroyed, only changed.",
                "I come as kinetic or potential.",
                "Joules are how you measure me.");
        addWort("GALAXY", Schwierigkeitsgrad.MEDIUM,
                "I am a huge gathering of stars.",
                "The Milky Way is one of me.",
                "I often wear a spiral shape.");
        addWort("VECTOR", Schwierigkeitsgrad.MEDIUM,
                "I have both size and direction.",
                "An arrow is often my picture.",
                "Velocity and force are examples of me.");
        addWort("MATRIX", Schwierigkeitsgrad.MEDIUM,
                "I am a grid of numbers.",
                "I have rows and columns.",
                "A famous film shares my name.");
        addWort("NEBULA", Schwierigkeitsgrad.MEDIUM,
                "I am a cloud of gas and dust in space.",
                "Stars are born inside me.",
                "My Latin name simply means cloud.");
        addWort("PROTON", Schwierigkeitsgrad.MEDIUM,
                "I live in the heart of an atom.",
                "I carry a positive charge.",
                "My count decides which element you have.");
        addWort("THEOREM", Schwierigkeitsgrad.MEDIUM,
                "I am a statement proven by logic.",
                "I need a proof, never a guess.",
                "Pythagoras is famous for one of me.");
        addWort("GRAVITY", Schwierigkeitsgrad.MEDIUM,
                "I pull everything downward.",
                "I keep the planets in their orbits.",
                "An apple helped Newton understand me.");
        addWort("ISOTOPE", Schwierigkeitsgrad.MEDIUM,
                "I am the same element with a different neutron count.",
                "Carbon-14 is one of me.",
                "I can be radioactive.");
        addWort("PATTERN", Schwierigkeitsgrad.MEDIUM,
                "I am a rule that repeats.",
                "Numbers and shapes can both show me.",
                "IQ tests ask you to find me.");
        addWort("ECLIPSE", Schwierigkeitsgrad.MEDIUM,
                "I happen when one body hides another.",
                "I can be solar or lunar.",
                "The sky darkens when I arrive.");
        addWort("NEUTRON", Schwierigkeitsgrad.MEDIUM,
                "I carry no charge at all.",
                "I sit right beside the proton.",
                "Stars made only of me are incredibly dense.");
        addWort("FRACTAL", Schwierigkeitsgrad.MEDIUM,
                "I look the same no matter how far you zoom.",
                "I repeat myself at every scale.",
                "Snowflakes and coastlines show me.");
        addWort("PARADOX", Schwierigkeitsgrad.MEDIUM,
                "I am a statement that contradicts itself.",
                "The liar sentence is one of me.",
                "I twist your brain into a loop.");

        // ---------------------------- HARD (8+) --------------------------
        addWort("FRICTION", Schwierigkeitsgrad.HARD,
                "I always oppose motion.",
                "I turn motion into heat.",
                "Rough surfaces make me stronger.");
        addWort("MOMENTUM", Schwierigkeitsgrad.HARD,
                "Mass times velocity gives me.",
                "A rolling truck carries a lot of me.",
                "I am conserved when things collide.");
        addWort("VELOCITY", Schwierigkeitsgrad.HARD,
                "I am speed, but with a direction.",
                "I am a vector, not a scalar.",
                "Acceleration is how fast I change.");
        addWort("PRESSURE", Schwierigkeitsgrad.HARD,
                "I am force spread over an area.",
                "Pascals are my unit.",
                "The deep ocean is full of me.");
        addWort("ELECTRON", Schwierigkeitsgrad.HARD,
                "I circle the nucleus.",
                "I carry a negative charge.",
                "Electric current is my flowing stream.");
        addWort("COMPILER", Schwierigkeitsgrad.HARD,
                "I turn human-readable code into machine code.",
                "I check your syntax before anything runs.",
                "Java must pass through me before it runs.");
        addWort("ALGORITHM", Schwierigkeitsgrad.HARD,
                "I am a step-by-step recipe for a task.",
                "Sorting and searching are built on me.",
                "I must be finite and precise.");
        addWort("RECURSION", Schwierigkeitsgrad.HARD,
                "I am a function that calls itself.",
                "I need a base case to stop.",
                "The Tower of Hanoi is solved with me.");
        addWort("MAGNETISM", Schwierigkeitsgrad.HARD,
                "I pull iron toward me.",
                "Moving charges create me.",
                "I always have a north and a south.");
        addWort("MOLECULE", Schwierigkeitsgrad.HARD,
                "I am two or more atoms bonded together.",
                "Water is a simple one of me.",
                "I am the smallest unit of a compound.");
        addWort("CHEMISTRY", Schwierigkeitsgrad.HARD,
                "I am the science of matter and its changes.",
                "I study atoms, bonds and reactions.",
                "The periodic table belongs to me.");
        addWort("DATABASE", Schwierigkeitsgrad.HARD,
                "I am an organised store of data.",
                "You question me with SQL.",
                "I am built from tables and rows.");
        addWort("HARDWARE", Schwierigkeitsgrad.HARD,
                "I am the part of a computer you can touch.",
                "Screens, chips and keyboards are me.",
                "I am the opposite of software.");
        addWort("SOFTWARE", Schwierigkeitsgrad.HARD,
                "I am the part of a computer you cannot touch.",
                "Programs and apps are me.",
                "I am the opposite of hardware.");
        addWort("INTERNET", Schwierigkeitsgrad.HARD,
                "I am a network of networks.",
                "I link computers across the globe.",
                "The web runs on top of me.");
        addWort("INFINITY", Schwierigkeitsgrad.HARD,
                "I am not an ordinary number.",
                "My symbol looks like a sideways eight.",
                "You can always add one more to me.");
        addWort("EQUATION", Schwierigkeitsgrad.HARD,
                "I join two expressions with an equals sign.",
                "You solve me to find the unknown.",
                "E equals m c squared is a famous one of me.");
        addWort("ASTEROID", Schwierigkeitsgrad.HARD,
                "I am a rocky wanderer in space.",
                "Most of us lie between Mars and Jupiter.",
                "One of us may have ended the dinosaurs.");
        addWort("SYMMETRY", Schwierigkeitsgrad.HARD,
                "One half of me mirrors the other.",
                "A butterfly wears me on its wings.",
                "I can be reflective or rotational.");
        addWort("SUPERNOVA", Schwierigkeitsgrad.HARD,
                "I am the explosive death of a star.",
                "I can briefly outshine an entire galaxy.",
                "I scatter heavy elements across space.");
        addWort("ENCRYPTION", Schwierigkeitsgrad.HARD,
                "I scramble data so others cannot read it.",
                "I depend on a secret key.",
                "I keep your messages safe online.");
        addWort("TELESCOPE", Schwierigkeitsgrad.HARD,
                "I bring far things close.",
                "Galileo improved me long ago.",
                "Astronomers use me to watch the stars.");
        addWort("PROBABILITY", Schwierigkeitsgrad.HARD,
                "I am the chance that something happens.",
                "I always lie between zero and one.",
                "Coins and dice are used to teach me.");
        addWort("WAVELENGTH", Schwierigkeitsgrad.HARD,
                "I am the distance between two crests.",
                "Each colour of light has a different me.",
                "I equal speed divided by frequency.");
    }

    /**
     * Kleine Hilfe zum Anlegen eines Wortes.
     * Es werden genau 3 Hinweise erwartet.
     */
    private void addWort(String loesung, Schwierigkeitsgrad grad, String... hinweise) {
        woerter.add(new Wort(loesung, grad, List.of(hinweise)));
    }

    /**
     * Waehlt zufaellig ein Wort mit passendem Schwierigkeitsgrad.
     * Das ausgeschlossene Wort (z. B. das vorherige) wird nicht gewaehlt,
     * damit eine neue Runde immer ein anderes Wort zeigt.
     *
     * @return das gewaehlte Wort oder null, wenn keines verfuegbar ist.
     */
    public Wort waehleWort(Schwierigkeitsgrad grad, Wort ausgeschlossen) {
        List<Wort> kandidaten = new ArrayList<>();
        for (Wort w : woerter) {
            if (w.gibSchwierigkeitsgrad() == grad && w != ausgeschlossen) {
                kandidaten.add(w);
            }
        }
        if (kandidaten.isEmpty()) {
            return null;
        }
        return kandidaten.get(zufall.nextInt(kandidaten.size()));
    }

    public List<Wort> gibWoerter() {
        return woerter;
    }
}
