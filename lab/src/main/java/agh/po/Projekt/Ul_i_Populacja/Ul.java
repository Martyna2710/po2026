package agh.po.Projekt.Ul_i_Populacja;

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
    private int iloscRobotnic;
    private int iloscTrutni;
    private int iloscCzerw;
    private List<Pszczola> pszczoly;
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
        this.pszczoly = new ArrayList<>();
        //tworzy faktyczne pudełko (ArrayList) i podstawia pod nie zmienną this.pszczoly
        //od teraz pszczoly nie jest juz null, tylko prawdziwą, pustą listą (rozmiar 0), do której bezpiecznie można dodawać pszczoły przez .add(...)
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
        for (Pszczola p : pszczoly) { //pętla przechodzi po każdym elemencie listy pszczoly i w danym obrocie nazywa go p
            if (p instanceof Czerw && p.wiek < 3) { //sprawda 2 warunki: czy obiek p jest obiektem Czerw i czy ma mniej niż 3 dni
                mlodeCzerwie.add((Czerw) p);}} //zmienna p ma ogólny typ Pszczola, a lista mlodeCzerwie przyjmuje tylko obiekty Czerw; (Czerw) p - Java traktuje ten obiekt jako czerw
                //jeżeli obiekt spełnia te 2 warunki, dodajemy go do naszej listy
        if (!mlodeCzerwie.isEmpty()) { //zabezpieczamy sie przed stanem, gdy lista mlodeCzerwie jest pusta
            Czerw wybrany = mlodeCzerwie.get(new Random().nextInt(mlodeCzerwie.size()));
            //new Random().nextInt(mlodeCzerwie.size()) - losuje indeks od 0 do rozmiar -1 (np. dla 4 obiektów w liście losuje 0,1,2 lub 3)
            //wyciąga indeks konkretnej czerwi
            wybrany.ustawMleczko();}} //przestawia u wybranego robaka mleczko = true, więc wyrośnie na nową królową

    public void rojenie(float nastrojRojenia) {
        if (nastrojRojenia < 100.0f) {
            return;}
        //jeśli napięcie nie jest krytyczne, rojenie w ogóle nie występuje
        List<Pszczola> odlatuja = new ArrayList<>(); //tymczasowa lista pszczół do usunięcia
        int polowaRobotnic = iloscRobotnic / 2; //liczy, ile robotnic ma odlecieć
        for (Pszczola p : pszczoly) { //pętla przechodzi po każdym elemencie listy pszczoly i w danym obrocie nazywa go p
            if (p instanceof Krolowa) {
                odlatuja.add(p); //jeśli pszczoła jest królową, odleci podczas rojenia
            } else if (p instanceof Robotnica && polowaRobotnic > 0) {
                odlatuja.add(p);
                polowaRobotnic--;}} //każda napotkana robotnica trafia do odlatuj, dopóki licznik nie zejdzie do 0 (polowaRobotnic-- zmniejsza go o 1)
                //gdy licznik dobije 0, reszta robotnic zostaje w ulu
        pszczoly.removeAll(odlatuja); //usuwa z ula wszystkie pszczoły z listy odlatuj
        this.nastrojRojenia = 0.0f; //potrzebujemy this., ponieważ parametr ma takią samą nazwę jak pole klasy; zerujemy napięcie po wyrojeniu
        elekcja();} //stara królowa odleciała, więc wybieramy nową za pomocą metody elekcja

    public void symulujDzien(Swiat swiat) {
        //publiczna metoda, która nic nie zwraca; przyjmuje obiekt swiat (typu Swiat), żeby móc zapytać o dzisiejszą temperature, miesiąc i burzę
        List<Pszczola> doUsuniecia = new ArrayList<>();
        //tworzy pusty "kosz" na jeden dzień; w trakcie pętli będziemy tutaj wrzucać pszczoły które dzisiaj umarły, zostały wygnane (Truten) albo dorosły
        //(Czerw) i trzeba je podmienić; po pętli usuniemy je wszystkie z głównej listy pszczoly
        List<Pszczola> nowePszczoly = new ArrayList<>();
        //tworzy pusty "koszyk" na świeżo złożone Czerw oraz dorosłe pszczoły z dorosnij(); nie możemy isch dodawać wewnątrz pętli for, więc tutaj poczekają na koniec dnia
        boolean krolowaUmarla = false;
        //jeżeli w trakcie dnia (w pętli for) królowa umrze albo odleci, zmieni się na true, a my po przejściu pętli będziemy wiedzieli żeby odpalić elekcja()

        //PRZEBIEG DNIA DLA KAŻDEJ PSZCZOŁY
        //dla wszystkich, niezależnie od kasty:
        for (Pszczola p : pszczoly) {
            p.wiek++; //pszczoła starzeje się o jeden dzień
            p.jedz(this); //pszczoła je konkretnie ze swojego ula (this przekazuje referencję do obecnego obiektu Ul, żeby można było wywołać pobierzMiod)
            if (p.umrzyj(p.wiek, p.sytosc)) { //sprawdza śmierć obiektu ze starości lub z głodu
                doUsuniecia.add(p); //jeśli pszczoła umarła, wrzuca ją do wcześniej stworzonego koszyka doUsunięcia
                if (p instanceof Krolowa) krolowaUmarla = true; //jeśli umarła królowa, zmienia pole krolowaUmarla = true, żeby potem móc wywołać elekcja()
                continue;} //przeskakuje do kolejnej pszczoły w pętli (martwa pszczoła nie robi już nic poniżej, biedna pszczólka ;( )

            //jeśli pszczoła to robotnica
            if (p instanceof Robotnica r) {
                r.pracuj(r.getTalent(), swiat, this); //idzie zbierać miód, dostaje swój talent, pogodę (swiat) i ten konkretny ul (this), żeby tutaj oddać swój zebrany miód
            } else if (p instanceof Krolowa k) { //jeśli to królowa
                if (k.getCiaze() == 0 && iloscTrutni > 0) k.gody(iloscTrutni); //jeśli skończył sie zapas ciaze i w ulu są trutnie, robi lot godowy xD
                int jaja = k.zlozJaja(k.getCiaze()); //pobiera od królowej k jaj aktualny zapas ciaze, przekazuje tą liczbę do metody zlozJaja - królowa zużywa część zapasu i zwraca wynik typu int,
                //int jaja - zapisuje ten wynik do lokalnej zmiennej jaja
                for (int i = 0; i < jaja && pszczoly.size() + nowePszczoly.size() < pojemnoscPszczol; i++) {
                    nowePszczoly.add(new Czerw(ulID));} //tworzy nowe obiekty new Czerw(ulID) i wrzuca je do nowePszczoly na czas trwania pętli; pilnuje warunku:
                    //nie tworzy więcej niż jaja i zatrzymuje się, jeśli ul osiągnie limit pojemnoscPszczol

            //jeśli pszczoła to czerw
            } else if (p instanceof Czerw c) {
                Pszczola dorosla = c.dorosnij(c.isPlec(), c.isMleczko()); //jeśli larwa jest gotowa - dorasta (kasta zależy od płci i mleczka), jeśli nie - zwraca null
                if (dorosla != null) {
                    doUsuniecia.add(c);
                    nowePszczoly.add(dorosla);} //podmieniamy larwę na dorosłą pszczołę - stare c trafia do doUsuniecia, a dorosla do nowePszczoly

            //jeśli pszczoła to truteń
            } else if (p instanceof Truten t) {
                if (t.wygnanie(swiat.getMiesiac(), iloscCzerw)) {
                    doUsuniecia.add(t);}} //decyzja o wygnaniu trutnia w zależności od iloscCzerw i miesiąca; jeśli true trafia do doUsuniecia
        }

        //AKTUALIZACJA LISTY PSZCZÓŁ I LICZNIKÓW
        pszczoly.removeAll(doUsuniecia);
        pszczoly.addAll(nowePszczoly);
        //pętla for z głównego etapu się skończyła, więc teraz możemy spokojnie dodać i usunąć pszczoły

        iloscRobotnic = 0;
        iloscTrutni = 0;
        iloscCzerw = 0;
        //zerujemy wszystkie licznik "z wczoraj" przed ponownym zliczeniem
        for (Pszczola p : pszczoly) { //przechodzimy po każdym elemencie w zaktualizowanej liście pszczoly
            if (p instanceof Robotnica) iloscRobotnic++;
            else if (p instanceof Truten) iloscTrutni++;
            else if (p instanceof Czerw) iloscCzerw++;
            //jeśli dany obiekt w liście należy do konkretnej kasty, dodajemy +1 do licznika tej kasty
        }

        //AKTUALIZACJA MONITORINGU ULA
        temperaturaWewnetrzna = 34.0f + (swiat.getTemperatura() - 20.0f) * 0.1f; //ustawia temperature wewnątrz ula na bazowe 34 stopnie, z lekkim wpływem pogody na zwenątrz
        //(lekki wpływ zapewnia mnożnik * 0.1f)
        wilgotnosc = 50.0f; //uwstawia bazową wilgotność na 50%
        if (swiat.czyJestBurza()) {
            wilgotnosc += 10.0f;} //sprawdza pogodę - jeżeli jest burza, podnosi wilgotność o 10%

        wilgotnosc = Math.min(90.0f, wilgotnosc);  //wybiera mniejszą wartość wilgotności: wyliczoną lub 90% (maksymalna)
        halas = pszczoly.size() * 0.1f + nastrojRojenia * 0.2f; //bazowy hałas w ulu - im więcej pszczół i im większy nastrój rojenia, tym głośniej
        if (swiat.czyJestBurza()) {
            halas += 5.0f;} //jeśli na dworze jest burza - podnosi hałas w ulu o 5

        if (pszczoly.size() > pojemnoscPszczol * 0.8) {
            nastrojRojenia = Math.min(100.0f, nastrojRojenia + 10.0f); //jeśli w ulu jest zaciasno (więcej niż 80% pojemności) zwiększa się nastrój rojenia (maksymalnie 100)
        } else {
            nastrojRojenia = Math.max(0.0f, nastrojRojenia - 2.0f); //gdy w ulu jest jeszcze luz, nastrój rojenia maleje (ale nie poniżej 0)
        }

        //ELEKCJA I ROJENIE
        if (krolowaUmarla) elekcja(); //jeśli w trakcie dnia królowa umarła, wykonuje się metoda elekcja()
        rojenie(nastrojRojenia);} //wywołuje metodę rojenie z dzisiejszym nastrojem rojenia (jeśli nastój jest mniejszy niż 100 metoda się przerywa, jeśli jest 100, nstępuje rojenie)
}
