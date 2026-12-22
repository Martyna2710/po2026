package agh.po.Projekt.Ul_i_Populacja;

public abstract class Pszczola {
    //klasa abstrakcyjna - sam nie tworzy nowych obiektów, stanowi jedynie baze dla innych kast
    protected short wiek;
    protected float sytosc;
    protected short ulID;
    //protected - pola są widoczne dla klas dziedziczących i z tego samego pakietu, ale niewidoczne dla żadnych innych

    public Pszczola(short ulID){
        this.ulID = ulID;
        this.wiek = 0;
        this.sytosc = 100.0f;}
    //konstruktor - każda nowo powstała pszczoła zaczyna z wiekiem 0, pełną sytością i przypisanym ulem

    public void jedz(Ul ul){
        int zjedzono = ul.pobierzMiod(1);
        if (zjedzono > 0){
            sytosc = Math.min(100.0f, sytosc + 20.0f);
        } else {
            sytosc = Math.max(0.0f, sytosc -25.0f);}
    }
    //pszczoła próbuje zjeść z ula 1 jednostkę miodu; jeśli w ulu jest miód, pszczoła sobie je, jeśli nie - głoduje
    public boolean umrzyj(short wiek, float sytosc){
        return sytosc <= 0.0f || wiek > 60;}
    //zwraca true, jeśli pszczoła umarła z głodu lub ze starości (w poszczególnych podklasach będzie można napisać wiek pszczół)
}
