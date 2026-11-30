package symulator;

public class Pozycja {
    double x;
    double y;

    public Pozycja() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public String getPozycja() {
        String pozycja = "pozycja x to %.2f, a y to %.2f";
        return String.format(pozycja, this.x, this.y);
    }

    public void przemiesc(double dt, double V, Pozycja cel) {
        double dX = cel.x - this.x;
        double dY = cel.y - this.y;
        double odleglosc = Math.sqrt(dX * dX + dY * dY);
        double jedenKrok = V * dt;
        if (jedenKrok >= odleglosc) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            double deltaX = (dX / odleglosc) * jedenKrok;
            double deltaY = (dY / odleglosc) * jedenKrok;
            aktualizujPozycje(deltaX, deltaY);
        }
    }
}