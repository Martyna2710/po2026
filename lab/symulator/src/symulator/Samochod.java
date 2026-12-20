package symulator;
import java.util.ArrayList;
import java.util.List;
public class Samochod extends Thread {
    private String model = "Kotek";
    private String nrRejestracyjny = "Korona Kielce";
    private double waga = 1200;
    private boolean wlaczony = false;
    private Pozycja pozycja = new Pozycja(0, 0);
    private volatile Pozycja cel;
    // cel podróży samochodu; słowo volatile sprawia, że wątek auta od razu widzi nowy cel ustawiony przez wątek GUI po kliknięciu myszą;

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }
    // ustawia nowy cel jazdy (np. po kliknięciu na mapę);

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                pozycja.przemiesc(dt, getPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
    // metoda uruchamiana w osobnym wątku w tle: w nieskończonej pętli co 100 ms (dt = 0.1 s) sprawdza, czy jest cel i czy auto jeszcze do niego nie dotarło;
    // jeśli nie – robi jeden krok (przemiesc) i powiadamia GUI (notifyListeners); po przerwaniu wątku (InterruptedException) bezpiecznie kończy działanie;

    Silnik silnik;
    SkrzyniaBiegow skrzynia;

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
    // setDaemon(true) – wątek tła, zamyka się automatycznie po zamknięciu okna (nie blokuje wyłączenia programu);
    // start() – odpala nowy, osobny wątek (który w tle wykonuje run()); nigdy nie wołamy run() bezpośrednio, bo wtedy poszłoby w głównym wątku i zamroziło okno;
    public Samochod(String model, String nrRejestracyjny, double waga, Silnik silnik, SkrzyniaBiegow skrzynia) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        setDaemon(true);
        start();
    }
    // konstruktor dla okna dodawania nowego auta – przyjmuje dane z formularza oraz wybrany silnik i skrzynię biegów, a na końcu uruchamia wątek auta;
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
    //notifyListeners() - powaidamia obserwatorów że stan samochodu się zmienił;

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

    public double getPredkosc() {
        if (skrzynia.getSprzeglo().getStanSprzegla()) return 0;
        // z wciśniętym sprzęgłem silnik jest odłączony od kół, więc prędkość = 0;
        double wspolczynnik = 0.015;
        return wspolczynnik * silnik.getObroty() * skrzynia.getPrzelozenie();
    }

    @Override
    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
    }

//klasa łącząca wszystkie części w jedną całość; pola przechowują podstawowe dane o aucie oraz jego składowe: pozycja, silnik i skrzynia;
//3 konstruktory to 3 sposoby tworzenia auta: bezargumentowy to domyślny, z gotowymi obiektami pozwala samemu włożyć własne elementy, z danymi auta ustawia podstawowe
//parametry silnika i skrzyni, pozwalając na własny wybór modelu numeru rejestracyjnego itp.;
//sterowanie samochodem: wlacz()/wylacz() uruchamia/zatrzymuje silnik, przy wyłączeniu wrzuca bieg na jałowy; zwiekszBieg()/zmniejszBieg() wywołuje zmiane
//biegu w skrzyni i przepuszcza dalej wyjątek, jeśli zmiana się nie uda; dodajGazu()/ujmijGazu() zmienia obroty silnika o 500; wcisnijSprzeglo()/zwolnijSprzeglo() sięga do
//sprzegła przez skrzynie i je wciska/zwalnia; getter udostępniają na zewnątrz stan auta; toString() zwraca czytelny tekst model(nr rejestracyjny), żeby był ładnie widoczny w interfejsie graficznym;

    private final List<SamochodListener> listeners = new ArrayList<>();

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }
}
//lista słuchaczy (obserwatorów) zapisanych na zmiany stanu tego samochodu;
//addListener/removeListener pozwalają zapisać lub wypisać obserwatora (np. przy zmianie auta w ComboBox);
//notifyListeners() przechodzi po liście i woła update() u każdego słuchacza, żeby GUI samo się odświeżyło
//(dzięki temu model nie musi nic wiedzieć o JavaFX);

