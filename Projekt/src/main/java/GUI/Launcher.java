package GUI;

public class Launcher {
    //po co nam w ogóle Launcher skoro mam pasiekaApp to otwierania okna?
    //gdy otwieramy okno przez pasiekaApp (extends Applications), Java często wywala błąd o komponentach JavaFx, mimo że są zadeklarowane w pom.xml
    //Launcher nie jest klasą dziedziczącą po Applications, więc omija ten błąd
    public static void main(String[] args) {
        //tutaj uruchamiamy aplikację!!
        PasiekaApp.main(args);}}
        //przekazujemy start do pasiekaApp (argumentów nie podajemy)
