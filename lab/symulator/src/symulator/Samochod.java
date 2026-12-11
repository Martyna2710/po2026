package symulator;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzynia;
    public Samochod(){
        this.silnik = new Silnik(6000, 0);
        this.skrzynia=new SkrzyniaBiegow();
    }
    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia){
        this.silnik=silnik;
        this.skrzynia=skrzynia;
    }
    public void wlacz(){
        this.silnik.uruchom();
    }
    public void wylacz(){
        this.silnik.zatrzymaj();
        this.skrzynia.biegJalowy();
    }
    public double getPredkosc() {
        double wspolczynnik = 70;
        return wspolczynnik * silnik.getObroty() * skrzynia.getPrzelozenie();
    }
}



