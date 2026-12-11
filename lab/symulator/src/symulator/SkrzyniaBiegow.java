package symulator;

public class SkrzyniaBiegow extends Komponent {
    int aktualnyBieg;
    int iloscBiegow;
    Sprzeglo sprzeglo;

    public SkrzyniaBiegow() {
        super();
        this.aktualnyBieg = 0;
        this.iloscBiegow = 0;
        this.sprzeglo = new Sprzeglo();
    }

    public SkrzyniaBiegow(int aktualnyBieg, int iloscBiegow) {
        super();
        this.aktualnyBieg = aktualnyBieg;
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = new Sprzeglo();
    }

    public SkrzyniaBiegow(int aktualnyBieg, int iloscBiegow, Sprzeglo sprzeglo) {
        super();
        this.aktualnyBieg = aktualnyBieg;
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
    }

    public SkrzyniaBiegow(String producent, String model, String nazwa, int waga, int cena, int aktualnyBieg, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model, nazwa, waga, cena);
        this.aktualnyBieg = aktualnyBieg;
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
    }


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

    public int getPrzelozenie() {
        return this.aktualnyBieg;
    }

    public Sprzeglo getSprzeglo() {
        return this.sprzeglo;
    }
}
