package symulator;

public class SkrzyniaBiegow extends Komponent {
    //klasa dziedzicząca po komponent
    int aktualnyBieg;
    int iloscBiegow;
    Sprzeglo sprzeglo;

    public SkrzyniaBiegow() {
        super();
        this.aktualnyBieg = 0;
        this.iloscBiegow = 0;
        this.sprzeglo = new Sprzeglo();
    }
    //domyślny konstruktor

    public SkrzyniaBiegow(int aktualnyBieg, int iloscBiegow) {
        super();
        this.aktualnyBieg = aktualnyBieg;
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = new Sprzeglo();
    }
    //wywołuje domyślny konstruktor klasy Komponent, tworzymy własne domyślne sprzęgło za pomocą konstruktora w klasie Sprzeglo
    //własna ilość biegów i aktualny bieg

    public SkrzyniaBiegow(int aktualnyBieg, int iloscBiegow, Sprzeglo sprzeglo) {
        super();
        this.aktualnyBieg = aktualnyBieg;
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
    }
    //własna ilość biegów i aktualny bieg, wywołuje domyślny konstruktor w klasie Komponent
    //nie tworzy nowego sprzęgła, przypisuje fo pola gotowy obiekt przekazany z zewnątrz

    public SkrzyniaBiegow(String producent, String model, String nazwa, int waga, int cena, int aktualnyBieg, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model, nazwa, waga, cena);
        this.aktualnyBieg = aktualnyBieg;
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
    }
    //pełen konstruktor, w klasie Komponent wywouje 2 konstruktor


    public void zwiekszBieg() {
        if (!this.sprzeglo.getStanSprzegla()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (this.aktualnyBieg < this.iloscBiegow) {
            this.aktualnyBieg += 1;
        }
    }

    public void zmniejszBieg() {
        if (!this.sprzeglo.getStanSprzegla()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (this.aktualnyBieg > 0) {
            this.aktualnyBieg -= 1;
        }
    }

    public void biegJalowy() {
        if (this.aktualnyBieg != 0) {
            this.aktualnyBieg = 0;
        }
    }
    //metody obsługujące skrzynię biegów

    public int getPrzelozenie() {
        return this.aktualnyBieg;
    }

    public Sprzeglo getSprzeglo() {
        return this.sprzeglo;
    }
}
//gettery - zwaracają aktualny bieg i obiekt Sprzeglo