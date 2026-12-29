package symulator;

public class Pozycja {
    private double x;
    private double y;
    //pola klasy

    public Pozycja() {
        this.x = 0.0;
        this.y = 0.0;
    }
    //domyślny konstruktor klasy

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }
    //konstruktor klasy przyjmujący 2 argumenty

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }
    //gettery - zwracają wartość x i y

    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }
    //aktualizyje pozycję, dodając do obecnej przesunięcie (delta)

    public String getPozycja() {
        String pozycja = "pozycja x to %.2f, a y to %.2f";
        return String.format(pozycja, this.x, this.y);
    }
    //zwraca aktualną pozycję samochodu

    public void przemiesc(double dt, double predkosc, Pozycja cel) {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        //ile brakuje do celu
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        //odległość samochodu do celu
        double jedenKrok = predkosc * dt;
        //jaki dystans może pokonać auto w jednym kroku (boże jak ja nie lubie fizyki alleluja że już jej nie mamy)
        if (jedenKrok >= odleglosc) {
            this.x = cel.x;
            this.y = cel.y;
        } //jeśli odległość do celu jest mniejsza niż jeden krok to od razu przeskakujemy samochodem do celu
        else {
            double deltaX = (dx / odleglosc) * jedenKrok;
            double deltaY = (dy / odleglosc) * jedenKrok;
            //dx/odleglosc i dy/odleglosc wyznaczają kierunek jazdy (taki jakby wektor o długości 1), przemnożenie go przez jeden krok daje przsunięcie w poziomie i w pionie
            aktualizujPozycje(deltaX, deltaY);
            //wywołuje metodę, która aktualizujepozycję samochodu
        }
    }
    public boolean rowna(Pozycja inna) {
        if (inna == null) return false;
        //jeżeli nie podamy innej pozycji, metoda od razu się kończy
        double eps = 0.001;
        return Math.abs(this.x - inna.x) < eps && Math.abs(this.y - inna.y) < eps;
    } //sprawdza, czy 2 pozycje są takie same
    //nie sprawdzamy od razu porównując ze sobą, bo double ma malutkie błędy zaokrąglenia
}