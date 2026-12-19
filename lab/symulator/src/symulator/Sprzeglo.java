package symulator;

public class Sprzeglo extends Komponent {
    boolean stanSprzegla;

    public Sprzeglo() {
        super();
        this.stanSprzegla = false;
    }

    public Sprzeglo(boolean stanSprzegla) {
        super();
        this.stanSprzegla = stanSprzegla;
    }

    public Sprzeglo(String producent, String model, String nazwa, int waga, int cena, boolean stanSprzegla) {
        super(producent, model, nazwa, waga, cena);
        this.stanSprzegla = stanSprzegla;
    }

    public void wcisnij() {
        this.stanSprzegla = true;
    }

    public void zwolnij() {
        this.stanSprzegla = false;
    }

    public boolean getStanSprzegla() {
        return this.stanSprzegla;
    }
}

//pole boolean stanSprzegla i 3 konstruktory - true = wciśnięte, false = zwolnione; konstruktory wywołują super()
//i pozwalają stworyc domyślne sprzegło, z podanym stanem początkowym oraz  zpełnymi danymi komponentu; getter udostępnia'
//na zewnątrz stan sprzęgła;