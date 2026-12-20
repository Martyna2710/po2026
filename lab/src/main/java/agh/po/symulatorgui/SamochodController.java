package agh.po.symulatorgui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import symulator.Samochod;
import symulator.SamochodListener;
import symulator.Pozycja;
import javafx.application.Platform;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SamochodController implements SamochodListener {
// implements SamochodListener – kontroler staje się obserwatorem (słuchaczem) zmian w samochodzie;

    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button deleteCarButton;
    @FXML
    private void onAddCarButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }
    // po kliknięciu "Dodaj nowy" wczytuje dodaj-samochod-view.fxml w nowym oknie (Stage),
    // przekazuje nowemu kontrolerowi referencję do siebie (this) i pokazuje okno;

    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }
    // dodaje nowo utworzony samochód do listy, zaznacza go w ComboBox i wywołuje ustawAktywny()
    // (bo select() wywołane z kodu nie uruchamia setOnAction);

    public boolean czyIstniejeRejestracja(String rejestracja) {
        for (Samochod s : samochody) {
            if (s.getNrRejestracyjny().equalsIgnoreCase(rejestracja)) {
                return true;
            }
        }
        return false;
    }
    // sprawdza, czy na liście nie ma już samochodu o tym samym numerze rejestracyjnym (ignorując wielkość liter) – do walidacji;

    @FXML private TextField modelTextField;
    @FXML private TextField regNumberTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField statusTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    @FXML private TextField rpmTextField;
    @FXML private Button addGasButton;
    @FXML private Button reduceGasButton;

    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    @FXML private TextField clutchStateTextField;
    @FXML private Button pressClutchButton;
    @FXML private Button releaseClutchButton;

    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;
    //to uchwyty do kontrolek z samochod-view.fxml; JavaFX podstawia te gotowe elementy z okna programu pod zmienne w kontrolerze;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    //kiedy coś dodamy albo usuniemy z tej listy, ComboBox (rozwijana lista w oknie programu) sama sie zaktualizuje
    private Samochod samochod;
    //przechowuje samochód, którym aktualnie sterujemy

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }
// Platform.runLater wrzuca refresh() do kolejki głównego wątku JavaFX – bo update() jest teraz wołane
// z wątku samochodu w tle, a okienko JavaFX wolno zmieniać wyłącznie z wątku JavaFX (inaczej rzuci IllegalStateException);

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }
    //wypisuje kontroler ze starego auta (żeby niewybrane auto nie odświeżało okna),
    //podmienia aktywny samochod, zapisuje kontroler do nowego auta i od razu odświeża ekran;

    @FXML
    public void initialize() {
        samochody.add(new Samochod()); //Kotek (Korona Kielce)
        samochody.add(new Samochod("Fiat", "KR 12345", 1100));
        samochody.add(new Samochod("Audi", "KR 67890", 1500));

        carComboBox.setItems(samochody);
        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
        mapPane.setOnMouseClicked(event -> {
            if (samochod == null) return;
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
        });
        // po kliknięciu myszą na mapę odczytuje współrzędne (x, y) kliknięcia względem panelu mapPane,
        // tworzy z nich nowy obiekt Pozycja i ustawia go jako cel jazdy dla aktywnego samochodu;
    }
    //tworzy 3 startowe auta i wrzuca je do rozwijanej listy; podpina reakcję na zmianę wyboru z listy przez ustawAktywny();
    //zaznacza pierwsze auto i ręcznie wywołuje ustawAktywny() na start (bo selectFirst() z kodu nie uruchamia setOnAction);

    private void refresh() {
        if (samochod == null) {
            modelTextField.setText("");
            regNumberTextField.setText("");
            weightTextField.setText("");
            speedTextField.setText("");
            statusTextField.setText("");
            rpmTextField.setText("");
            gearTextField.setText("");
            clutchStateTextField.setText("");
            return;
        }

        modelTextField.setText(samochod.getModel());
        regNumberTextField.setText(samochod.getNrRejestracyjny());
        weightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(String.valueOf(samochod.getPredkosc()));
        statusTextField.setText(samochod.isWlaczony() ? "Tak" : "Nie");

        rpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getPrzelozenie()));
        clutchStateTextField.setText(samochod.getSprzeglo().getStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }
    //przepisuje aktualny stan; jeśli samochód nie jest wybrany - czyści wszystkie pola i kończy; wpisuje do wszystkich TextField-ów
    //aktualne wartości z getterów i zamienia je na tekst; zapis warunek ? "Tak" : "Nie" to skrócony if - zamienia true/false na czytelny napis; przesuwa samochód zgodnie z jego pozycją;

    @FXML
    private void onStartButton() {
        if (samochod == null) return;
        samochod.wlacz();
    }

    @FXML
    private void onStopButton() {
        if (samochod == null) return;
        samochod.wylacz();
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onAddGasButton() {
        if (samochod == null) return;
        samochod.dodajGazu();
    }

    @FXML
    private void onReduceGasButton() {
        if (samochod == null) return;
        samochod.ujmijGazu();
    }

    @FXML
    private void onPressClutchButton() {
        if (samochod == null) return;
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onReleaseClutchButton() {
        if (samochod == null) return;
        samochod.zwolnijSprzeglo();
    }

    @FXML
    private void onDeleteCarButton() {
        if (samochod != null) {
            samochody.remove(samochod);
            carComboBox.getSelectionModel().selectFirst();
            ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
        }
    }
    //metody przycisków wywołują już tylko akcje na samochod (bez ręcznego refresh(), bo samochod sam powiadamia kontroler przez Obserwatora);
    //onGearUpButton() / onGearDownButton() wołają metody przez samochod i łapią wyjątek ze SkrzyniaBiegow w try/catch;
    //onDeleteCarButton() usuwa aktualne auto z listy, zaznacza pierwsze z pozostałych i przełącza na nie obserwatora przez ustawAktywny();

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
    //tworzy i wyświetla okno z treścią przekazanego błędu;
}