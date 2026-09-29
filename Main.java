import butelka.Butelka;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Butelka> butelki = new ArrayList<>();
        double[] pojemnosci = {10, 6, 4, 2};

        for (double p : pojemnosci) {
            Butelka b = new Butelka(p);
            b.wlej(p / 2);
            butelki.add(b);
        }

        System.out.println("Start: " + butelki);

        double ile = butelki.get(0).przelej(butelki.get(1));
        System.out.println("Przelano " + ile + " l z 0 do 1: " + butelki);

        ile = butelki.get(3).przelej(butelki.get(2));
        System.out.println("Przelano " + ile + " l z 3 do 2: " + butelki);

        butelki.get(0).wylej(1);
        System.out.println("Wylano 1 l z 0: " + butelki);

        System.out.println("Ile plynu w butelce 1: " + butelki.get(1).getIlePlynu());
    }
}
