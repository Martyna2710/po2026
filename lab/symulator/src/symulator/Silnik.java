package symulator;

public class Silnik extends Komponent {
    int maxObroty;
    int obroty;

    public Silnik() {
        super();
        this.maxObroty = 6000;
        this.obroty = 0;
    }

    public Silnik(int maxObroty, int obroty) {
        super();
        this.maxObroty = Math.max(0, maxObroty);
        this.obroty = Math.max(0, Math.min(obroty, this.maxObroty));
    }

    public Silnik(String producent, String model, String nazwa, int waga, int cena, int maxObroty, int obroty) {
        super(producent, model, nazwa, waga, cena);
        this.maxObroty = Math.max(0, maxObroty);
        this.obroty = Math.max(0, Math.min(obroty, this.maxObroty));
    }


    public void uruchom() {
        this.obroty = Math.min(800, this.maxObroty);
    }

    public void zatrzymaj() {
        this.obroty = 0;
    }

    public void zwiekszObroty(int wartosc) {
        if (wartosc > 0) {
            this.obroty = Math.min(this.obroty + wartosc, this.maxObroty);
        }
    }

    public void zmniejszObroty(int wartosc) {
        if (wartosc > 0) {
            this.obroty = Math.max(this.obroty - wartosc, 0);
        }
    }

    public void zwiekszObroty() {
        zwiekszObroty(100);
    }

    public void zmniejszObroty() {
        zmniejszObroty(100);
    }

    public int getObroty() {
        return this.obroty;
    }

    public int getMaxObroty() {
        return this.maxObroty;
    }
}

//dziedziczy po komponetn; maxObroty, obroty i 3 konstruktory przechowują aktualne i maksymalne obroty;
//konstruktory wywołują super() (inicjalizując częsci z Kompomnent) i ustawiają obroty: domyślne, same obroty albo pełen zestaw danych;
//Math.max i Math.min pilnują, zeby obroty nie były ujemne albo większe niż maksymalne; włączanie ustawia obroty na 800, a wyłącznie na 0;
//zmiana obrotów: z parametrem zmniejsza/zwieksza je o zadana ilosc, bezargumentowo zmienia je o 100;
//gettery zwracają na zewnątrz aktualne oraz maksymalne obroty;

