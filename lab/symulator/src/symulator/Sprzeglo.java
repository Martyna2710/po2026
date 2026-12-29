package symulator;

public class Sprzeglo extends Komponent {
    //dziedziczy po Komponent
    boolean stanSprzegla;
    //pole klasy Sprzeglo

    public Sprzeglo() {
        super();
        this.stanSprzegla = false;
    }
    //domyśłny konstruktor - sprzęgło nie jest wciśnięte

    public Sprzeglo(boolean stanSprzegla) {
        super();
        this.stanSprzegla = stanSprzegla;
    }
    //konstruktor, który przyjmuje jako argument stan sprzęgła

    public Sprzeglo(String producent, String model, String nazwa, int waga, int cena, boolean stanSprzegla) {
        super(producent, model, nazwa, waga, cena);
        this.stanSprzegla = stanSprzegla;
    }
    //wywołuje 2 konstruktor klasy Komponent i pozwala przypisać początkowy stan sprzęgła

    public void wcisnij() {
        this.stanSprzegla = true;
    }

    public void zwolnij() {
        this.stanSprzegla = false;
    }
    //metody obsługujące sprzęgło

    public boolean getStanSprzegla() {
        return this.stanSprzegla;
    }
    //getter zwaracający stan sprzęgła
}

