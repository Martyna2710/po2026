package agh.po.symulatorgui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class SamochodApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new
                FXMLLoader(getClass().getResource("samochod-view.fxml"));
        stage.setTitle("Symulator samochodu");
        stage.setScene(new Scene(loader.load(), 1000, 600));
        stage.show();
    }
    public static void main(String[] args) { launch(args); }

}
//JavaFX uruchamia dzilnik graficzny i tworzy okno programu; metoda start(Stage starge)
//buduje i pokazuje okno aplikacji; FXMLLoader wczytuje wygląd z pliku samochod-view.fxml;
//stage.setScene(new Scene(loader.load(), 1000, 600)) tworzy scenę z wczytanego FXML-a o wymiarach 1000×600 i wpina ją w okno;
//stage.show() wyświetla okno na ekranie; metoda main(String[] args) — wywołuje launch(args), które startuje JavaFX i automatycznie odpala metodę start(...)
