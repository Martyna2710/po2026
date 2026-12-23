package agh.po.Projekt.Ul_i_Populacja;

import java.util.Random;

public class Czerw extends Pszczola {
    private boolean plec; //true = samica; false = samiec;
    private boolean mleczko; //czy czerw dostaje mleczko

    public Czerw (short ulID){
        //konstruktor klasy Czerw - uruchamia się za każdym razem, gry w Ul królowa składa jaja
        super(ulID);
        //wywołuje konstruktor klasy Pszczola, żeby ustawić z palca ulID, wiek = 0 i sytość = 100.0
        this.plec = new Random().nextFloat()<0.85f;
        //losuje liczbe typu float od 0.0 do 1.0; jeśli wypadnie mniej niż 0.85, rodzi się samica
        this.mleczko = false;}
        //domyślnie żadna pszczoła nie dostaje mleczka, dopiero elekcja może zmienić tą wartość na true

    public Pszczola dorosnij(boolean plec, boolean mleczko){
        //metoda polimorficzna - czerw rośnie w różne rodzaje pszczół; wszystkie te rodzaje dziedziczą po pszczole, dlatego typem zwracanym jest klasa nadrzędna - pasuje do każdego rodzaju robaka
        if (wiek < 21){
            return null;}
        //jeśli czerw jest za młoda to jeszcz nie dorasta
        if (!plec){
            return new Truten(ulID);}
        //jeśli płeć = false - wychodzi truteń
        if (mleczko){
            return new Krolowa(ulID);}
        //jeśli czerw była karmiona mleczkiem - zostaje królową (nie ma warunku płci - gdyby to był samiec to wyłapałby go pierwszy if)
        return new Robotnica(ulID);}
    //ostatni przypadek; plec = true, mleczko = false - robotnica

    public void ustawMleczko(){
        this.mleczko = true;}
    //pole mleczko jest ustawiony dla każdej czerwi defaultowo na false; gdy umiera królowa, wykonuje się metoda elekcja(), która wywołuje właśnie
    //metodę ustawMleczko dla wybranej czerwi, która ustawia czerwi mleczko na true

    public boolean isPlec() {return plec;}
    public boolean isMleczko() {return mleczko;}
    //gettery - zwracają klasie która o to poprosi informację o płci i czy czerw dostaje mleczko;
    //w Javie gettery zwracające typ boolean zaczynają się od is
}
