package Ul_i_Populacja;

import java.util.Random;
import Srodowisko_i_Zarzadzanie.Swiat;

public class Robotnica extends Pszczola{
    private float talent;
    //pole określające, jak robotnica jest dobra w zbieraniu miodu

    public Robotnica(short ulID){
        super(ulID);
        //uruchamia konstruktor z Pszczola, z palca wpisujemy ulID, wiek = 0 i sytosc = 100.0 jest ustawiane właśnie przez konstruktor pszczoły
        this.talent = 0.5f + new Random().nextFloat();}
        //losuje numer z zakresu 0.5 do 1.5 - najsłabsza robotnica ma 0.5, najlepsza 1.5
    //POTRZEBNY PAKIET AMELKI
    public void pracuj(float talent, Swiat pogoda, Ul ul){
        //metoda nic nie zwraca, dostaje talent z Ul.symulujDzien -
        //małe zamieszanie - żeby nie robić sajgonu w diagramie i innych klasach zostawiam: Ul pyta robotnice - r.getTalent() - robotnica podaje swój talent: 1.2;
        //następnie Ul wywołuje metodę r.pracuj(1.2, swiat, this) - robotnica liczy 1.2*4 - dlatego robotnica dostaje talent od od Ul.symulujDzien;
        //dalej dostaje bieżącą pogodę (pogoda typu Swiat) oraz ul, do którego ma zanieść miód
        if (pogoda.czyJestBurza() || pogoda.getTemperatura() < 10.0f){
            //jeśli jest burza LUB na dworze jest mniej niż 10 stopni, metoda się kończy
            return;}
        int zebranyMiod = Math.round(talent * 4);
        //mnożmy talent przez zebrany miód, zaokrąglamy do pełnej liczby
        ul.zamagazynujMiod(zebranyMiod);
        //dodajemy zebrany miód do ula (metoda zamagazynujMiod sama pilnuje żeby nie przepełnić ula)
    }

    public float getTalent(){
        return talent;}
    //getter potrzebny ul.symulujDzien - żeby zrobić nasze kółeczko z talentem ;)
}
