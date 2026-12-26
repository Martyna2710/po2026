package Srodowisko_i_Zarzadzanie;

public class AlertRojenia {
    private short ulID;
    private float poziomNastroju;
    private short dzien;
    private short miesiac;
    private String komunikat;
    private boolean obsluzony;
    //pola przechowujące dane o alercie

    public AlertRojenia(short ulID, float poziomNastroju, short dzien, short miesiac, String komunikat) {
        this.ulID = ulID; //w którym ulu doszło do rojenia
        this.poziomNastroju = poziomNastroju; //poziom nastroju przy rojeniu
        this.dzien = dzien; //dzień w którym doszło do rojenia
        this.miesiac = miesiac;
        this.komunikat = komunikat; //komunikat, który wyświetlił się przy rojeniu
        this.obsluzony = false;} //na początku wszystkie komunikaty oznaczane są jako nieobsłużone
    //konstruktor wywoływany przez Ul.sprawdzAlertRojenia

    public void oznaczJakoObsluzony() {
        this.obsluzony = true;}
    //gdy pszczelarz zareaguje na alert zostanie on oznaczony jako obsłużony

    public short getUlID() {
        return ulID;}

    public float getPoziomNastroju() {
        return poziomNastroju;}

    public String getKomunikat() {
        return komunikat;}

    public boolean isObsluzony() {
        return obsluzony;}

    public short getDzien() {
        return dzien;}

    public short getMiesiac() {
        return miesiac;}
    //gettery, pozwalają innym klasom odczytać info związane z alertem

    @Override //java ma już swoją defaultową metodę toString(), musimy ją nadpisać
    public String toString() {
        return "[" + dzien + "." + miesiac + "] Ul " + ulID + " (nastrój: " + poziomNastroju + "): " + komunikat;}
    //zwraca wszystkie pola jako jeden tekst
}
