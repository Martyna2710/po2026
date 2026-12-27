package GUI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
//4 importy:
//Application - baza dla każdej aplikacji okienkowej JavaFX
//FXMLLoader - zamienia plik .fxml na prawdziwe przyciski i napisy
//Scene - zawartość onka
//Stage - ramka okna

public class PasiekaApp extends Application{
    //klasa pasiekaApp odpowiada wyłącznie za uruchomienie JavaFX (silnika graficznego), wczytanie wyglądu okna i pokazanie go na ekranie
    //Stage - samo okno (ramka, pasek tytułu, krzyżyk do zamykania)
    //Scene - to, co jest w środku okna (wszystkie przyciski, napisy, panele)

    @Override
    public void start(Stage stage) throws Exception {
        //metoda podaje gotowe, puste okno, JavaFX wywołuje ją automatycznie; jeśli plik .fxml nie został znaleziony albo jest błędny wyrzuca wyjątek
        FXMLLoader loader = new FXMLLoader(PasiekaApp.class.getResource("/pasieka.fxml"));
        //tworzy czytnik i wskazuje ma na plik pasieka.fxml z konkretnego folderu
        Scene scene = new Scene(loader.load(), 900, 600);
        //loader.load() wczytuje plik .fxml i buduje z niego wszystkie kontrolki (wszystkie elementy w oknie, z których sklada się interfejs)
        //new Scene(...) pakuje to w scenę o szerokości 900 na 600 pikseli
        stage.setTitle("Pszczółkarnia");
        //ustawia napis na górnym pasku
        stage.setScene(scene);
        //wkładamy zawartość sceny w ramkę okna (stage)
        stage.show();
        //wyświetla okno na ekranie
    }

    public static void main(String[] args) {
        launch(args);}
    //launch(args) - metoda odziedziczona z Application - budzi cały silnik JavaFX, tworzy okno Stage i potem automatycznie wywołuje metodę start(stage)
}
