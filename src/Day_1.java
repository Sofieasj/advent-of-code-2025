import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

// link: https://adventofcode.com/2025/day/1

public class Day_1 {
    public static void main(String[] args) {
        Day_1 d = new Day_1();

        ArrayList<Integer> liste = d.oversett(d.lesFil());
        System.out.println(liste);

        int antall = d.antallNull(liste);
        System.out.println("Kalkulerer...");
        System.out.println(antall);
    }

    // ta inn og les filen - legg hver linje inn i arraylist
    public ArrayList<String> lesFil () {
        File fil = new File("src/advendtOfCode_012025.txt");
        // legg innput over i en String arraylist
        ArrayList<String> rotasjoner = new ArrayList<>();


        // forsøk å lese filen - med scanner
        try (Scanner scanner = new Scanner(fil)) {
            while(scanner.hasNextLine()) { // så lenge det fremdeles er linjer:
                String data = scanner.nextLine();
                // legg til i arraylist
                rotasjoner.add(data);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Kunne ikke finne filen!");
            e.printStackTrace();
        }
        return rotasjoner;
    }

    // omdann fra kode til node som kan desifreres - L, R og steg
    public static ArrayList<Integer> oversett (ArrayList<String> rotasjoner) {
        if (rotasjoner.isEmpty()) { throw new IllegalArgumentException("Tom arraylist sendt inn - sjekk om filen har innhold"); }
        ArrayList<Integer> sifferRotasjon = new ArrayList<>();

        // gå gjennom hele listen
        for(String s : rotasjoner) {
            // første tegn - R eller L for det gitte elementet
            char retning = s.charAt(0);

            // omgjør resten av tegnene til tall - fra indeks 1 i elementet
            int nr = Integer.parseInt(s.substring(1));

            // omgjør til negativt tall
            if (retning == 'L') nr = -nr;

            // legg inn i ny arraylist
            sifferRotasjon.add(nr);
        }
        return sifferRotasjon;
    }

    // utfør "rotasjoner" og tell antall ganger resultat blir 0
    public int antallNull (ArrayList<Integer> sifferRotasjoner) {
        int resultat = 50; // 50 er startverdien
        int antall = 0;

        for (int i = 0; i < sifferRotasjoner.size(); i++) {
            resultat += sifferRotasjoner.get(i);

            // grense - tallene skal "rotere" fra 99 til 0
            resultat %= 100;
            System.out.println("resultat: " + resultat);

            if (resultat == 0) antall++;
        }
        return antall;
    }
}
