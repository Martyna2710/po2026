package agh.po.Projekt.Ul_i_Populacja;

public class Krolowa extends Pszczola{
    private int ciaze;
    //pole mówiące, ile jakby zapłodnionych jajeczek może złożyć??? rozmnażanie pszczół to jakaś wyższa szkoła jazdy

    public Krolowa(short ulID){
        super(ulID);
        this.ciaze = 0;}
    //dziedziczymy po Pszczola, z palca podajemy tylko ulID; wiek = 0, sytosc = 100.0

    public void gody (int iloscTrutni){
        if (iloscTrutni > 0){
            this.ciaze += iloscTrutni * 10;}}
    //im więcej trutni, tym większy zapas ciaze u królowej (tym więcej zapłodnionych może w sobie nieśc jajeczek)

    public int zlozJaja(int ciaze){
        //publiczna metoda zwracająca int; taka sama historia jak przy talencie u robotnicy - najpierw ul.symulujDzien dostaje pole ciaze od królowej
        // a potem królowa dostaje ciaze od ul.symulujDzien
        if (ciaze <= 0){
            return 0;}
        //sprawdza, czy królowa ma w ogóle zapłodnione jajeczka (i to są te poważne studia? XDDDD)
        int zlozoneJaja = 1;
        //jeśli królowa ma te zapłodnione jajeczka, to od dzisiaj składa jedno dziennie
        this.ciaze -= zlozoneJaja;
        //odejmuje 1 od pola klasy - this. jest kluczowe, bo odejmuje powtarzam OD POLA KLASY a nie od chwilowego parametru w nawiasie
        return zlozoneJaja;}
        //oddaje wynik 1 do Ul.symulujDzien, które na tej podstawie tworzy new Czerw(ulID)

    @Override
    public boolean umrzyj(short wiek, float sytosc){
        return sytosc <=0.0f || wiek > 1000;}
    //nadpisujemy metode umrzyj z klasy nadrzędnej Pszczola, bo królowa żyje dłużej (1000 dni)

    public int getCiaze(){
        return ciaze;}
        //getter dla ul.symulujDzien - again dla naszego kółeczka, to działa jak coś xD

}
