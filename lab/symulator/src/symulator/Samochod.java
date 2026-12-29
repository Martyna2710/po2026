package symulator;
//pakiet symulator
import java.util.ArrayList;
import java.util.List;
//importy list

public class Samochod extends Thread {
    //klasa Samochod jako wątek - jedzie po ekranie a my możemy zmieniać pola
    private String model = "Kotek";
    private String nrRejestracyjny = "Korona Kielce";
    private double waga = 1200;
    private boolean wlaczony = false;
    private Pozycja pozycja = new Pozycja(0, 0);
    private volatile Pozycja cel;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    //pola samochodu z domyślnymi wartościami
    // cel podróży samochodu; słowo volatile sprawia, że wątek auta od razu widzi nowy cel ustawiony przez wątek GUI po kliknięciu myszą;

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }
    // ustawia nowy cel jazdy (np. po kliknięciu na mapę);

    @Override
    //metoda run jest nadpisana - w klasie Thread jest już metoda run(), którą nadpisujemy
    public void run() {
        double dt = 0.1; //krok czasowy równy 0.1
        while (true) { //nieskończona pętla
            Pozycja docelowa = cel; //przypisujemy zmienną cel do zmiennej docelowa
            if (docelowa != null && !pozycja.rowna(docelowa)) { //jeżeli pozycja docelowa jest wyznaczona i auto nie znajduje sie jeszcze u celu
                pozycja.przemiesc(dt, getPredkosc(), docelowa); //przesuwam samochód o jeden mały krok w kierunku docelowa, biorąc pod uwage dt i aktualną prędkośc
                notifyListeners(); //informuje słuchacza, żeby mógł odświeżyć ikonę samochodu
            }
            try {
                Thread.sleep(100); //robimy krótką przerwę między krokami, żeby samochód się nie teleportował do celu
            } catch (InterruptedException e) {
                return; //jeżeli np. zamkniemy okno, samochód od razu przerywa działanie
            }
        }
    }


    public Samochod() {
        this.silnik = new Silnik(6000, 0);
        this.skrzynia = new SkrzyniaBiegow(0, 5);
        setDaemon(true);
        start();
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        setDaemon(true);
        start();
    }

    public Samochod(String model, String nrRejestracyjny, double waga) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = new Silnik(6000, 0);
        this.skrzynia = new SkrzyniaBiegow(0, 5);
        setDaemon(true);
        start();
    }

    public Samochod(String model, String nrRejestracyjny, double waga, Silnik silnik, SkrzyniaBiegow skrzynia) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        setDaemon(true);
        start();
    }
    //konstruktory
    // setDaemon(true) – mówimy Javie - gdy użytkownik zamknie okno, zabij ten wątek (samochodu) i zamknij program;
    // start() – po stworzeniu samochodu uruchamia się jego osobny wątek, który zaczyna w tle wykonywać metodę run

    public void wlacz() {
        this.wlaczony = true;
        this.silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        this.wlaczony = false;
        this.silnik.zatrzymaj();
        this.skrzynia.biegJalowy();
        notifyListeners();
    }

    public void zwiekszBieg() throws Exception {
        this.skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        this.skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void dodajGazu() {
        this.silnik.zwiekszObroty(500);
        notifyListeners();
    }

    public void ujmijGazu() {
        this.silnik.zmniejszObroty(500);
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        this.skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        this.skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }
    //metody obsługujące samochód
    //notifyListeners() - powaidamia obserwatorów że stan samochodu się zmienił - hej GUI, zaktualizuj się;

    public String getModel() {
        return model;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    public double getWaga() {
        return waga;
    }

    public boolean isWlaczony() {
        return wlaczony;
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Sprzeglo getSprzeglo() {
        return skrzynia.getSprzeglo();
    }
    //gettery - zwracają informacje na temat prywatnych pól klasy Samochod na zewnątrz (do wykorzyatania przez inne klasy np. z innego pakietu)

    public double getPredkosc() {
        if (skrzynia.getSprzeglo().getStanSprzegla()) return 0;
        // z wciśniętym sprzęgłem silnik jest odłączony od kół, więc prędkość = 0;
        double wspolczynnik = 0.015;
        return wspolczynnik * silnik.getObroty() * skrzynia.getPrzelozenie();
    }
    //getter, wyliczający prędkość auta na bieżąco, kiedy ktoś (np. GUI) o nią zapyta


    @Override
    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
    }
    //java ma już swoją defaultową metodę toString(), musimy ją nadpisać
    //zwraca wszystkie wybrane pola jako jeden tekst

    private final List<SamochodListener> listeners = new ArrayList<>();
    //tworzy pustą listę słuchaczy

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }
    //dodajemy słuchaczy do listy

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }
    //wywalamy słuchaczy z listy

    private void notifyListeners() {
        //tworzymy metodę, którą wywoływaliśmy na koniec funkcji obsługujących samochów (np. dodajGazu())
        for (SamochodListener l : listeners) {
            l.update();
            //dla każdego słuchacza l z listy listeners wywołaj metodę update() - metoda bierze aktualne dane z samochodu i odświeża ekran
        }
    }
}

