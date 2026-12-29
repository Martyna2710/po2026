package symulator;

public enum RodzajSilnika {
    //enum - gotowy katalog silników do wyboru - robimy gotową listę do wyboru, zamiast samemu przypisywać każde pole
    BENZYNOWY("Benzynowy 1.6", 120, 6000, 6500),
    DIESEL("Diesel 2.0 TDI", 165, 9500, 4500);
    //2 stałe pozycje do wyboru - pola w środku są przekazywane do konstruktora RodzajSilnika

    private final String nazwa;
    private final int waga;
    private final int cena;
    private final int maxObroty;
    //pola klasy

    RodzajSilnika(String nazwa, int waga, int cena, int maxObroty) {
        this.nazwa = nazwa;
        this.waga = waga;
        this.cena = cena;
        this.maxObroty = maxObroty;
    }
    //konstruktor enum - jest prywatny, z zewnątrz nie da się zrobić new RodzajSilnika

    public Silnik utworz() {
        return new Silnik("", "", nazwa, waga, cena, maxObroty, 0);
    }
    //tworzy i zwraca nowy obiekt klasy Silnik na podstawie parametrów wybranej pozycji z enuma

    @Override
    public String toString() {
        return nazwa;
    }
    //nadpisuje toString(), żeby wyświetlić wybrane pola jako jeden tekst
}

