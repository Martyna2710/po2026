package symulator;

public class Samochod {
    private String model = "Kotek";
    private String nrRejestracyjny = "Korona Kielce";
    private double waga = 1200;
    private boolean wlaczony = false;
    private Pozycja pozycja = new Pozycja(0, 0);

    Silnik silnik;
    SkrzyniaBiegow skrzynia;

    public Samochod() {
        this.silnik = new Silnik(6000, 0);
        this.skrzynia = new SkrzyniaBiegow(0, 5);
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
    }
    public Samochod(String model, String nrRejestracyjny, double waga) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = new Silnik(6000, 0);
        this.skrzynia = new SkrzyniaBiegow(0, 5);}

    public void wlacz() {
        this.wlaczony = true;
        this.silnik.uruchom();
    }

    public void wylacz() {
        this.wlaczony = false;
        this.silnik.zatrzymaj();
        this.skrzynia.biegJalowy();
    }

    public void zwiekszBieg() throws Exception {
        this.skrzynia.zwiekszBieg();
    }

    public void zmniejszBieg() throws Exception {
        this.skrzynia.zmniejszBieg();
    }

    public void dodajGazu() {
        this.silnik.zwiekszObroty(500);
    }

    public void ujmijGazu() {
        this.silnik.zmniejszObroty(500);
    }

    public void wcisnijSprzeglo() {
        this.skrzynia.getSprzeglo().wcisnij();
    }

    public void zwolnijSprzeglo() {
        this.skrzynia.getSprzeglo().zwolnij();
    }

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
        double wspolczynnik = 0.015;
        return wspolczynnik * silnik.getObroty() * skrzynia.getPrzelozenie();
    }

    @Override
    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
    }
}
//klasa łącząca wszystkie części w jedną całość; pola przechowują podstawowe dane o aucie oraz jego składowe: pozycja, silnik i skrzynia;
//3 konstruktory to 3 sposoby tworzenia auta: bezargumentowy to domyślny, z gotowymi obiektami pozwala samemu włożyć własne elementy, z danymi auta ustawia podstawowe
//parametry silnika i skrzyni, pozwalając na własny wybór modelu numeru rejestracyjnego itp.;
//sterowanie samochodem: wlacz()/wylacz() uruchamia/zatrzymuje silnik, przy wyłączeniu wrzuca bieg na jałowy; zwiekszBieg()/zmniejszBieg() wywołuje zmiane
//biegu w skrzyni i przepuszcza dalej wyjątek, jeśli zmiana się nie uda; dodajGazu()/ujmijGazu() zmienia obroty silnika o 500; wcisnijSprzeglo()/zwolnijSprzeglo() sięga do
//sprzegła przez skrzynie i je wciska/zwalnia; getter udostępniają na zewnątrz stan auta; toString() zwraca czytelny tekst model(nr rejestracyjny), żeby był ładnie widoczny w interfejsie graficznym;



