package symulator;

public class Silnik extends Komponent {
    //klasa dziedzicząca po klasie Komponent
    int maxObroty;
    int obroty;
    //pola klasy Silnik

    public Silnik() {
        super();
        //super() - dziedziczenie po klasie nadrzędnej - tutaj wywołujemy pusty konstruktor z klasy Komponent
        this.maxObroty = 6000;
        this.obroty = 0;
    }
    //konstruktor domyślny

    public Silnik(int maxObroty, int obroty) {
        super();
        this.maxObroty = Math.max(0, maxObroty);
        this.obroty = Math.max(0, Math.min(obroty, this.maxObroty));
    }
    //konstruktor, który pozwala przypisać własne wartości maxObroty i obroty

    public Silnik(String producent, String model, String nazwa, int waga, int cena, int maxObroty, int obroty) {
        super(producent, model, nazwa, waga, cena);
        this.maxObroty = Math.max(0, maxObroty);
        this.obroty = Math.max(0, Math.min(obroty, this.maxObroty));
    }
    //konstruktor, który przyjmuje dane (wywołujemy 2 konstruktor z Komponent) i dodatkowo usatwiamy własne obroty i maxObroty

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
    //metody obsługujące silnik

    public int getObroty() {
        return this.obroty;
    }

    public int getMaxObroty() {
        return this.maxObroty;
    }
    //gettery
}

