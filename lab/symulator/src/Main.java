import symulator.Samochod;
import symulator.Silnik;
import symulator.SkrzyniaBiegow;

public class Main{
    public static void main(){
    Samochod punto = new Samochod(new Silnik(800,8), new SkrzyniaBiegow(1,0));
        punto.wlacz();
}}
