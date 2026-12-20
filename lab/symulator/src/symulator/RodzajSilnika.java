package symulator;

public enum RodzajSilnika {
    BENZYNOWY("Benzynowy 1.6", 120, 6000, 6500),
    DIESEL("Diesel 2.0 TDI", 165, 9500, 4500);

    private final String nazwa;
    private final int waga;
    private final int cena;
    private final int maxObroty;

    RodzajSilnika(String nazwa, int waga, int cena, int maxObroty) {
        this.nazwa = nazwa;
        this.waga = waga;
        this.cena = cena;
        this.maxObroty = maxObroty;
    }

    public Silnik utworz() {
        return new Silnik("", "", nazwa, waga, cena, maxObroty, 0);
    }

    @Override
    public String toString() {
        return nazwa;
    }
}
// enum z gotowymi szablonami silników do wyboru w ComboBox;
// metoda utworz() tworzy za każdym razem nowy, osobny obiekt Silnik (bo każde auto musi mieć własne obroty);
// toString() zwraca czytelną nazwę do wyświetlenia na rozwijanej liście;
