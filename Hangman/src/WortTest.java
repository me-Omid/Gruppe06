import java.util.List;

public class WortTest {
    public static void main(String[] args){
      Wort wort = new Wort("TIGER", Schwierigkeitsgrad.EASY,
        List.of("It is an animal.", "It has stripes.", "It is a big cat."));
Spielrunde runde = new Spielrunde(wort);

System.out.println(runde.rateBuchstabe("z"));
System.out.println(runde.gibFehlversuche());
System.out.println(runde.rateBuchstabe("Z"));
System.out.println(runde.gibFehlversuche());
}
}
