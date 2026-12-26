package Ul_i_Populacja;

import Srodowisko_i_Zarzadzanie.Swiat;
import Srodowisko_i_Zarzadzanie.AlertRojenia;
import java.util.ArrayList;
//do przechowywania obiektów typu pszczoła tworzymy taką listę, na której wygodnie wykonuje się operacje
import java.util.List;
//obiekty typu pszczoła zapisujemy w tablicy
import java.util.Random;
//do losowania

public class Ul {
    private short ulID;
    private float halas;
    private float temperaturaWewnetrzna;
    private float wilgotnosc;
    private int pojemnoscMiodu;
    private int pojemnoscPszczol;
    private int zapasMiodu;
    private float nastrojRojenia;

    private Krolowa krolowa;
    private List<Robotnica> robotnice;
    private List<Truten> trutnie;
    private List<Czerw> czerwie;
    //ZMIANA - osobne listy dla każdej klasy i jedno pole klasy Krolowa

    //mówimy Javie - każdy obiekt ul bezie miał prywatną zmienną pszczoly, który może trzymać listę obiektów typu Pszczola
    //te pola to parametry każdego konkretnego ula w pasiece
    //wszystkie pola są private, żeby chronić je przed przypadkowym zepsuciem - mogą być tylko odczytywane za pomocą getterów
    //lub zmieniane w bezpieczny sposób za pomocą metod w samej klasie Ul

    public Ul(short ulID, int pojemnoscMiodu, int pojemnoscPszczol) {
        this.ulID = ulID;
        this.pojemnoscMiodu = pojemnoscMiodu;
        this.pojemnoscPszczol = pojemnoscPszczol;
        //co znaczy this. - do tego konkretnego ula przypisz awartość podaną w nawiasie
        this.temperaturaWewnetrzna = 35.0f;
        this.wilgotnosc = 55.0f;
        //f na końcu, ponieważ to mają być liczby typu float, nie double

        this.krolowa = new Krolowa(ulID);
        this.robotnice = new ArrayList<>();
        this.trutnie = new ArrayList<>();
        this.czerwie = new ArrayList<>();
        //ZMIANA - nowe listy dla każdej kasty, puste pudełka na każdą kastę i defaultowo tworzy królwową

    }

    public void dodajPszczolyStartowe(int ileRobotnic, int ileTrutni, int ileCzerwi) {
        // pszczelarz podaje początkową liczbę pszczół każdej kasty (królową utworzył już konstruktor)
        for (int i = 0; i < ileRobotnic && getIloscPszczol() < pojemnoscPszczol; i++) {
            robotnice.add(new Robotnica(ulID));} // dodaje robotnice, pilnując limitu pojemności ula

        for (int i = 0; i < ileTrutni && getIloscPszczol() < pojemnoscPszczol; i++) {
            trutnie.add(new Truten(ulID));} // dodaje trutnie, pilnując limitu pojemności ula

        for (int i = 0; i < ileCzerwi && getIloscPszczol() < pojemnoscPszczol; i++) {
            czerwie.add(new Czerw(ulID));} // dodaje czerwie, pilnując limitu pojemności ula
    }

    public float getHalas() {
        return halas;}

    public float getTemperaturaWewnetrzna() {
        return temperaturaWewnetrzna;}

    public float getWilgotnosc() {
        return wilgotnosc;}

    public int getZapasMiodu() {
        return zapasMiodu;}

    public float getNastrojRojenia() {
        return nastrojRojenia;}

    public int getIloscRobotnic() {
        return robotnice.size();}

    public int getIloscTrutni() {
        return trutnie.size();}

    public int getIloscCzerw() {
        return czerwie.size();}

    public int getIloscPszczol() {
        int suma = robotnice.size() + trutnie.size() + czerwie.size();
        if (krolowa != null) {
            suma += 1;}
        return suma;}
    //ZMIANA - nowe gettery - pobierają rozmiar bezpośrednio przez .size(), ostatni zlicza wszystko i dodaje królową

    //gettery to metody tylko do odczytu - pozwala innym klasom zobaczyć wartośc prywatnego pola, ale nie pozwala na jego zmiane
    //public - tę metodę mogą wywoływać inne klasy

    //metody zarządzania ulem:
    public void zamagazynujMiod(int ilosc) {
        if (ilosc <= 0) {
            return;
        }
        zapasMiodu = Math.min(pojemnoscMiodu, zapasMiodu + ilosc);
    }

    //dokładanie miodu do ula (przez robotnicę); pilnuje 2 granic: nie przyjmuje liczb ujemnych i nie pozwala przepełnić ula
    public int pobierzMiod(int ilosc) {
        if (ilosc <= 0 || zapasMiodu <= 0) {
            return 0;
        }
        int pobrano = Math.min(ilosc, zapasMiodu);
        zapasMiodu -= pobrano;
        return pobrano;
    }

    //odejmowanie miodu z ula (pszczoły go jedzą); odejmuje miód bez schodzenia na minus i zwraca, ile zjadły pszczoły
    public void podajSyrop(int ilosc) {
        zamagazynujMiod(ilosc);
    }

    //pszczelarz dodaje pożywienie do ula; w środku wykonuje się po prostu metoda zamagazynujMiod
    public void obnizNastrojRojenia() {
        nastrojRojenia = Math.max(0.0f, nastrojRojenia - 30.0f);
    }

    //wybiera większą z dwóch liczb i w ten sposób ustawia nastrój rojenia
    public AlertRojenia sprawdzAlertRojenia(short dzien, short miesiac) {
        if (nastrojRojenia >= 75.0f) {
            String komunikat = "Uwaga! Wysokie ryzyko rojenia w ulu nr " + ulID;
            return new AlertRojenia(ulID, nastrojRojenia, dzien, miesiac, komunikat);}
        return null;}
    //gdy nastrój rojenia zbliża się do niebezpiecznego poziomu zwraca obiekt AlertRojenia i komunikat, w przeciwnym wypadku zwraca null
    //POTRZEBNY PAKIET AMELKI W RAZIE W POTEM POPRAWIC
    public void elekcja() {
        List<Czerw> mlodeCzerwie = new ArrayList<>(); //tworzymy tymczasową, pustą listę młodych czerw - tylko na czas wykonywania tej metody

        for (Czerw c : czerwie) {
            if (c.wiek < 3) mlodeCzerwie.add(c);}
        //ZMIANA - idziemy nie po całej liście pszczół i nie sprawdzamy warunku czy to czer, tylko od razu idziemy po liście czerwi

        if (!mlodeCzerwie.isEmpty()) { //zabezpieczamy sie przed stanem, gdy lista mlodeCzerwie jest pusta
            Czerw wybrany = mlodeCzerwie.get(new Random().nextInt(mlodeCzerwie.size()));
            //new Random().nextInt(mlodeCzerwie.size()) - losuje indeks od 0 do rozmiar -1 (np. dla 4 obiektów w liście losuje 0,1,2 lub 3)
            //wyciąga indeks konkretnej czerwi
            wybrany.ustawMleczko();}} //przestawia u wybranego robaka mleczko = true, więc wyrośnie na nową królową

    public void rojenie(float nastrojRojenia) {
        if (nastrojRojenia < 100.0f) {
            return;}
        //jeśli napięcie nie jest krytyczne, rojenie w ogóle nie występujepszczoly.removeAll(odlatuja); //usuwa z ula wszystkie pszczoły z listy odlatuj

        this.krolowa = null;
        int polowaRobotnic = robotnice.size() / 2;
        for (int i = 0; i < polowaRobotnic; i++) {
            robotnice.remove(robotnice.size() - 1);}
        //ZMIANA - królowa odlatuje, ptem liczmy połowę robotnic przez .size(), potem po kolei usuwamy robotnice, aż zostanie ich połowa pierwotnej liczby

        this.nastrojRojenia = 0.0f; //potrzebujemy this., ponieważ parametr ma takią samą nazwę jak pole klasy; zerujemy napięcie po wyrojeniu
        elekcja();} //stara królowa odleciała, więc wybieramy nową za pomocą metody elekcja

    public void symulujDzien(Swiat swiat) {
    //ZMIANA - PRAWIE CAŁA TA METODA
        boolean krolowaUmarla = false;

        // tymczasowe koszyki dla każdej listy (żeby nie modyfikować list w trakcie pętli)
        List<Robotnica> robotniceDoUsuniecia = new ArrayList<>();
        List<Robotnica> noweRobotnice = new ArrayList<>();
        List<Truten> trutnieDoUsuniecia = new ArrayList<>();
        List<Truten> noweTrutnie = new ArrayList<>();
        List<Czerw> czerwieDoUsuniecia = new ArrayList<>();
        List<Czerw> noweCzerwie = new ArrayList<>();

        // 1. KRÓLOWA
        if (krolowa != null) { //jeśli królowa istnieje
            krolowa.wiek++; //zwiększ wiek o jeden
            krolowa.jedz(this); //królowa zje ze swojego ula
            if (krolowa.umrzyj(krolowa.wiek, krolowa.sytosc)) { //jeśli królowa umrze ze starości albo z głodu
                krolowa = null; //ul nie ma królowej
                krolowaUmarla = true; //pole królowa umarła zmienia się na true
            } else { //jeśli królowa żyje
                if (krolowa.getCiaze() == 0 && !trutnie.isEmpty()) { //jeśli królowa nie ma zapłodnionych jajeczek i w ulu są trutnie
                    krolowa.gody(trutnie.size());} //królowa zapładnia w sobie jajeczka, uwzględniając liczbę trutni w ulu
                int jaja = krolowa.zlozJaja(krolowa.getCiaze()); //ile jajeczek złożyła królowa
                for (int i = 0; i < jaja && getIloscPszczol() + noweCzerwie.size() < pojemnoscPszczol; i++) { //tworzy nowe czerwie, dopóki nie przekroczy liczby złożonych jaj ORAZ w ulu jest miejsce
                    noweCzerwie.add(new Czerw(ulID));}}} //dodaje nowe czerwie

        // 2. ROBOTNICE
        for (Robotnica r : robotnice) { //pętla po każdej robotnicy
            r.wiek++; //zwiększa wiek
            r.jedz(this); //robotnica je z tego ula
            if (r.umrzyj(r.wiek, r.sytosc)) { //jeśli robotnica umarła ze starości albo z głodu
                robotniceDoUsuniecia.add(r); //dodajemy ją do listy do usunięcia robotnic po pętli
                continue;} //lecimy dalej po liście robotnic, żeby sprawdzić, czy jeszcze jakaś umarła
            r.pracuj(r.getTalent(), swiat, this);} //robotnica dostaje talent z gettera, pogodę ze świata i ten ul (this)

        // 3. TRUTNIE
        for (Truten t : trutnie) { //pętla po wszystkich trutniach
            t.wiek++; //zwiększa wiek
            t.jedz(this); //truteń je z tego ula
            if (t.umrzyj(t.wiek, t.sytosc) || t.wygnanie(swiat.getMiesiac(), czerwie.size())) { //jeśli truteń umarł albo został wygnany na jesień
                trutnieDoUsuniecia.add(t);}} //dodajemy go do listy do usunięcia po pętli

        // 4. CZERWIE
        for (Czerw c : czerwie) { //pętla po wszystkich czerwiach
            c.wiek++; //zwiększa wiek
            c.jedz(this); //czerw je z tego ula
            if (c.umrzyj(c.wiek, c.sytosc)) { //jeśli czerw umarł
                czerwieDoUsuniecia.add(c); //dodajemy do usunięcia po pętli
                continue;} //przechodzimy do kolejnego czerwia
            Pszczola dorosla = c.dorosnij(c.isPlec(), c.isMleczko()); //sprawdza czy czerw już dorósł (zwraca dorosłą pszczołę albo null)
            if (dorosla != null) { //jeśli czerw dorósł
                czerwieDoUsuniecia.add(c); //stary obiekt czerwia idzie do usunięcia
                if (dorosla instanceof Robotnica r) { //jeśli wyrosła robotnica -> do nowych robotnic
                    noweRobotnice.add(r);
                } else if (dorosla instanceof Truten t) { //jeśli wyrósł truteń -> do nowych trutni
                    noweTrutnie.add(t);
                } else if (dorosla instanceof Krolowa k) { //jeśli wyrosła królowa -> zostaje królową ula
                    this.krolowa = k;}}}

        // AKTUALIZACJA LIST PO PĘTLACH (bez starego zerowania liczników!)
        robotnice.removeAll(robotniceDoUsuniecia);
        robotnice.addAll(noweRobotnice);

        trutnie.removeAll(trutnieDoUsuniecia);
        trutnie.addAll(noweTrutnie);

        czerwie.removeAll(czerwieDoUsuniecia);
        czerwie.addAll(noweCzerwie);
        //jesteśmy po pętli, możemy dodać i usunąć robaki

        //AKTUALIZACJA MONITORINGU ULA
        temperaturaWewnetrzna = 34.0f + (swiat.getTemperatura() - 20.0f) * 0.1f; //ustawia temperature wewnątrz ula na bazowe 34 stopnie, z lekkim wpływem pogody na zwenątrz
        //(lekki wpływ zapewnia mnożnik * 0.1f)
        wilgotnosc = 50.0f; //uwstawia bazową wilgotność na 50%
        if (swiat.czyJestBurza()) {
            wilgotnosc += 10.0f;} //sprawdza pogodę - jeżeli jest burza, podnosi wilgotność o 10%

        wilgotnosc = Math.min(90.0f, wilgotnosc);  //wybiera mniejszą wartość wilgotności: wyliczoną lub 90% (maksymalna)
        halas = getIloscPszczol() * 0.1f + nastrojRojenia * 0.2f; //bazowy hałas w ulu - im więcej pszczół i im większy nastrój rojenia, tym głośniej
        if (swiat.czyJestBurza()) {
            halas += 5.0f;} //jeśli na dworze jest burza - podnosi hałas w ulu o 5

        if (getIloscPszczol() > pojemnoscPszczol * 0.8) {
            nastrojRojenia = Math.min(100.0f, nastrojRojenia + 10.0f); //jeśli w ulu jest zaciasno (więcej niż 80% pojemności) zwiększa się nastrój rojenia (maksymalnie 100)
        } else {
            nastrojRojenia = Math.max(0.0f, nastrojRojenia - 2.0f); //gdy w ulu jest jeszcze luz, nastrój rojenia maleje (ale nie poniżej 0)
        }

        //ELEKCJA I ROJENIE
        if (krolowaUmarla) elekcja(); //jeśli w trakcie dnia królowa umarła, wykonuje się metoda elekcja()
        rojenie(nastrojRojenia);} //wywołuje metodę rojenie z dzisiejszym nastrojem rojenia (jeśli nastój jest mniejszy niż 100 metoda się przerywa, jeśli jest 100, nstępuje rojenie)
}
