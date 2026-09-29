package butelka;

public class Butelka {
    private double pojemnosc;
    private double ilelitrow;

    public Butelka(double pojemnosc) {
        this.pojemnosc = pojemnosc;
        this.ilelitrow = 0;
    }

    public boolean wlej(double ile) {
        if (ile <= 0 || ilelitrow + ile > pojemnosc) {
            return false;
        }
        ilelitrow += ile;
        return true;
    }

    public boolean wylej(double ile) {
        if (ile <= 0 || ile > ilelitrow) {
            return false;
        }
        ilelitrow -= ile;
        return true;
    }

    public double przelej(Butelka y) {
        double wolneMiejsce = y.pojemnosc - y.ilelitrow;
        double ile = Math.min(ilelitrow, wolneMiejsce);
        if (ile > 0) {
            wylej(ile);
            y.wlej(ile);
        }
        return ile;
    }

    public double getIlePlynu() {
        return ilelitrow;
    }

    public double getPojemnosc() {
        return pojemnosc;
    }

    @Override
    public String toString() {
        return ilelitrow + "/" + pojemnosc + " l";
    }
}
