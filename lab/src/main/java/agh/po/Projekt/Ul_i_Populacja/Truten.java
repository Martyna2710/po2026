package agh.po.Projekt.Ul_i_Populacja;

public class Truten extends Pszczola{
    //na tapczanie siedzi leń...
    public Truten(short ulID){
        super(ulID);}
        //swój własny dostaje tylko ulID, całą reszte dziedziczy po Pszczola, żadnych innych dodatkowych pól

    public boolean wygnanie(short miesiac, int iloscCzerwu){
        //dostaje miesiac z ul.symulujDzien (który dostaje miesiąc z klasy Swiat) i ilość czerwiu (o ile to się tak odmienia)
        boolean jesienLubZima = (miesiac >= 9 || miesiac <= 2);
        //zmienna pomocnicza - sprawdza czy jest od września do grudnia LUB od stycznia do lutego
        return  jesienLubZima || (miesiac >= 8 && iloscCzerwu < 3);}
        //zwraca true (wygnanie) jeśli:
        //zimaLubJesien = true
        //LUB jest już sierpień ORAZ w ulu zostało mało czerwiu
}
