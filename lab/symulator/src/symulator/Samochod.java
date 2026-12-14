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
    public Samochod(String model, String nrRejestracyjny, double waga) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = new Silnik(6000, 0);
        this.skrzynia = new SkrzyniaBiegow(0, 5);
    }

    @Override
    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
    }
}



