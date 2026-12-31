package agh.po.symulatorgui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
//4 importy:
//Application - baza dla każdej aplikacji okienkowej JavaFX
//FXMLLoader - zamienia plik .fxml na prawdziwe przyciski i napisy
//Scene - zawartość onka
//Stage - ramka okna


public class SamochodApp extends Application {
    //klasa SamochodApp odpowiada wyłącznie za uruchomienie JavaFX (silnika graficznego), wczytanie wyglądu okna i pokazanie go na ekranie
    //Stage - samo okno (ramka, pasek tytułu, krzyżyk do zamykania)
    //Scene - to, co jest w środku okna (wszystkie przyciski, napisy, panele)
    @Override
    public void start(Stage stage) throws Exception {
        //metoda podaje gotowe, puste okno, JavaFX wywołuje ją automatycznie; jeśli plik .fxml nie został znaleziony albo jest błędny wyrzuca wyjątek
        FXMLLoader loader = new FXMLLoader(getClass().getResource("samochod-view.fxml"));
        //tworzy czytnik i wskazuje na plik samochod-view.fxml z konkretnego folderu
        stage.setTitle("Symulator samochodu");
        //dodaje tytuł na górnym pasku
        stage.setScene(new Scene(loader.load(), 1000, 600));
        //wczytuje wygląd z pliku samochod-view.fxml (loader.load()), tworzy z niego scenę o rozmiarze 1000x600 px i wkłada ją do okna (stage)
        stage.show();
        // wyświetla gotowe okno na ekranie
    }
    public static void main(String[] args) { launch(args); }
    //launch(args) - metoda odziedziczona z Application - budzi cały silnik JavaFX, tworzy okno Stage i potem automatycznie wywołuje metodę start(stage)
}

