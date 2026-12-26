package Srodowisko_i_Zarzadzanie;

import Ul_i_Populacja.Ul;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class Swiat {
    private final boolean wlasne_dane = false;
    ArrayList<Ul> ule = new ArrayList<>();
    private final int rok = 2025;
    private int dni_w_grze = 0;
    short publiczna_godzina;
    double publiczna_temperatura;
    private int wschod;
    private int zachod;
    double T_min;
    double T_max;
    double T_sr;
    double opad;

    public record DataWKalendarzu(Miesiac miesiac, int dzienMiesiaca) {}


    void main() {
        if (rok % 4 == 0){
            for (short dzien = 1; dzien < 367; dzien++){
                System.out.println("~~ DZIEN " + dzien + " ~~");
                symuluj_dzien(dzien);
                dni_w_grze++;
            }
        }
        else{
            for (short dzien = 1; dzien < 366; dzien++){
                System.out.println("~~ DZIEN " + dzien + " ~~");
                symuluj_dzien(dzien);
                dni_w_grze++;
            }
        }
//        sprawdzanie działania temperatury
//        test_sprawdz_temperatura(18,10,13,5,13);
//        test_sprawdz_temperatura(20,0,10,8,16);
//        test_sprawdz_temperatura(20,-20,10,6,18);
    }

    void symuluj_dzien(short  dzien) {
        czytanie_danych_czasowych(dzien);
        czytanie_danych_pogodowych(dzien);
        for (short godzina = 0; godzina<25;godzina++){
            publiczna_godzina = godzina;
            publiczna_temperatura = sprawdz_temperature(godzina);
            System.out.println("Dzień: " + dzien + ", Godz: " + godzina + ", Temp:" + publiczna_temperatura);
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


    // ######################################################################################
    // ######################################################################################
    // ################################# WCZYTYWANIE POGODY #################################
    // ######################################################################################
    // ######################################################################################


    public DataWKalendarzu kalendarz(short dzien) {
        int dzienRoku = ((dzien - 1) % 365) + 1;
        LocalDate data = LocalDate.ofYearDay(rok, dzienRoku);

        Miesiac miesiac = Miesiac.zNumeru(data.getMonthValue());
        int dzienMiesiaca = data.getDayOfMonth();

        return new DataWKalendarzu(miesiac, dzienMiesiaca);
    }

    void czytanie_danych_czasowych(short dzien){
        String url;
        if (!wlasne_dane) {
            //Źródło danych: https://rafalraczynski.com.pl/imgw-archiwum/
            url = "jdbc:sqlite:projekt/src/Dane_Zewnetrzne/defaultWeather.db";
        } else {
            url = "PODAJ LINK DO WŁASNYCH DANYCH";
        }

        DataWKalendarzu dzisiaj = kalendarz(dzien);

        String miesiac_slowo = dzisiaj.miesiac().getNazwa();
        String zapytanie_sql = "SELECT * FROM godziny WHERE miesiąc = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(zapytanie_sql)) {

            pstmt.setString(1, miesiac_slowo); // Java sama doda apostrofy wokół "Styczen"
            ResultSet rs = pstmt.executeQuery();


            if (rs.next()) {
                wschod = rs.getInt(2);
                zachod = rs.getInt(3);
            }

        } catch (SQLException e) {
            System.out.println("Błąd bazy: " + e.getMessage());
        }
    }

    void czytanie_danych_pogodowych(short dzien) {
        String url;
        if (!wlasne_dane) {
            //Źródło danych: https://rafalraczynski.com.pl/imgw-archiwum/
            url = "jdbc:sqlite:projekt/src/Dane_Zewnetrzne/defaultWeather.db";
        } else {
            url = "PODAJ LINK DO WŁASNYCH DANYCH";
        }

        //wybieranie tabeli

        DataWKalendarzu dzisiaj = kalendarz(dzien);

        // Nazwa miesiąca jako słowo (String) -> do nazwy tabeli w SQL
        String miesiac_slowo = dzisiaj.miesiac().getNazwa();
        // Numer miesiąca jako liczba (int) -> w razie potrzeby do obliczeń/warunków
        //int miesiac_liczba = dzisiaj.miesiac().getNumer();
        int nrDnia = dzisiaj.dzienMiesiaca();

        String zapytanie_sql = "SELECT * FROM " + miesiac_slowo + " LIMIT 1 OFFSET ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(zapytanie_sql)) {

            pstmt.setInt(1, nrDnia - 1); // podstawia (nrDnia - 1) pod znak '?'
            ResultSet rs = pstmt.executeQuery(); // bez argumentu w nawiasach!

            if (rs.next()) {
                T_min = rs.getDouble(2);
                T_max = rs.getDouble(3);
                T_sr = rs.getDouble(4);
                opad = rs.getDouble(7);

//                System.out.println("Wczytano dane dla: " + nrDnia + " " + miesiac_slowo);
//                System.out.println(T_min);
//                System.out.println(T_max);
//                System.out.println(T_sr);
//                System.out.println(opad);
            } else {
                System.out.println("Brak rekordu w bazie dla dnia: " + nrDnia);
            }

        } catch (SQLException e) {
            System.out.println("Błąd bazy: " + e.getMessage());
        }

    }

//    int licz_godziny_dnia(){
//        int x = Math.toIntExact(Math.round((24 * T_sr - 3 * T_max - 21 * T_min) / (T_max - T_min)));
//        System.out.println("a"+ x);
//        return x;
//    }

    double sprawdz_temperature(int obecna_godzina) {
        return switch ((Integer) obecna_godzina) {
            //noc (od północy do wschodu)
            case Integer d when d < wschod  ->
                    T_sr-(T_min-T_sr)*Math.sin(Math.PI*(double)(obecna_godzina - wschod)/(24-(zachod-wschod)));
            //dzień (od wschodu do zachodu)
            case Integer d when d < zachod ->
                    T_sr+(T_max-T_sr)*Math.sin(Math.PI*(double)(obecna_godzina-wschod)/(zachod-wschod));
            //noc (od zachodu do pólnocy dnia następnego)
            case Integer d ->
                    T_sr+(T_min-T_sr)*Math.sin(Math.PI*(double)(obecna_godzina - zachod)/(24-(zachod-wschod)));
            //błąd

        };
    }

    void test_sprawdz_temperatura(double t_max, double t_min, double t_sr, int w, int z){
        T_max =  t_max;
        T_min = t_min;
        T_sr = t_sr;
        wschod = w;
        zachod = z;

        for (int obecna_godzina = 1; obecna_godzina < 25; obecna_godzina++) {
            String line = (obecna_godzina) + ": " + (sprawdz_temperature(obecna_godzina));
            System.out.println(line);

        }
    }

    public short getPubliczna_godzina(){return publiczna_godzina;}
    public double getObecna_temperatura(){return sprawdz_temperature(publiczna_godzina);}

    //Martyna - gettery
    public float getTemperatura() {
        return (float) getObecna_temperatura();}
    //zwraca aktualną temperaturę , rzutowaną z double na float dla Ul i Robotnica

    public boolean czyJestBurza() {
        return opad > 10.0;}
    //zwraca true, jeśli opady przekraczają 10 (burza), inaczej false

    public short getMiesiac() {
        return (short) kalendarz((short) (dni_w_grze + 1)).miesiac().getNumer();}
    //wyznacza numer aktualnego miesiąca (1-12) z dni_w_grze (+1, bo licznik startuje od 0) i rzutuje na short
}


