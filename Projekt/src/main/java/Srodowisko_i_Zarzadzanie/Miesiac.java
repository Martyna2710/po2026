package Srodowisko_i_Zarzadzanie;

public enum Miesiac {
    STYCZEN(1, "Styczen"),
    LUTY(2, "Luty"),
    MARZEC(3, "Marzec"),
    KWIECIEN(4, "Kwiecien"),
    MAJ(5, "Maj"),
    CZERWIEC(6, "Czerwiec"),
    LIPIEC(7, "Lipiec"),
    SIERPIEN(8, "Sierpien"),
    WRZESIEN(9, "Wrzesien"),
    PAZDZIERNIK(10, "Pazdziernik"),
    LISTOPAD(11, "Listopad"),
    GRUDZIEN(12, "Grudzien");

    private final int numer;
    private final String nazwa;

    Miesiac(int numer, String nazwa) {
        this.numer = numer;
        this.nazwa = nazwa;
    }

    public int getNumer() {
        return numer;
    }

    public String getNazwa() {
        return nazwa;
    }

    // Zamienia numer (1-12) z LocalDate na odpowiedni Miesiac
    public static Miesiac zNumeru(int numer) {
        return values()[numer - 1];
    }
}
