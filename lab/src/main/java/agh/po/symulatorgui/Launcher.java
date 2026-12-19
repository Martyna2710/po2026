package agh.po.symulatorgui;

public class Launcher {
    public static void main(String[] args)
    { SamochodApp.main(args); }
}
//wywołuje SamochodApp.main(args); gdybyśmy próbowali uruchomić aplikacje bezpośrednio przez SamochodApp
//bez konfiguracji odpowiednich modułów, moglibyśy natrafić na błęd; oddzielna klasa Launcher omija ten błąd;