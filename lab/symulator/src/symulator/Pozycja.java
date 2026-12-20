package symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public String getPozycja() {
        String pozycja = "pozycja x to %.2f, a y to %.2f";
        return String.format(pozycja, this.x, this.y);
    }

    public void przemiesc(double dt, double predkosc, Pozycja cel) {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        double jedenKrok = predkosc * dt;
        if (jedenKrok >= odleglosc) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            double deltaX = (dx / odleglosc) * jedenKrok;
            double deltaY = (dy / odleglosc) * jedenKrok;
            aktualizujPozycje(deltaX, deltaY);
        }
    }

    //klasa Pozycja reprezentuje położenie samochodu na płaszczyźnie 2D oraz jego przesuwanie;
//pola x,y i 2 konstruktory przechowują prywante dane o pozycji samochodu (domyślnie 0 0), albo konkretne dane podane przy tworzeniu;
//gettery zwracają na zewnątrz pozycję samochodu; aktualizujPozycje przesuwa punkt o podane wartości;
//przemiesc przesuwa samochod o 1 krok w strone celu: liczy odleglosc z pitagorasa, jesli jest w jego zasiegu to przesuwa na dokladny cel,
//jeśli nie: przesuwa w kierunku celu o dokładnie jeden krok;
    public boolean rowna(Pozycja inna) {
        if (inna == null) return false;
        double eps = 0.001;
        return Math.abs(this.x - inna.x) < eps && Math.abs(this.y - inna.y) < eps;
    }
// sprawdza, czy dwie pozycje są w tym samym miejscu z małą tolerancją eps (dla liczb double nie porównujemy przez == przez błędy zaokrągleń);
}