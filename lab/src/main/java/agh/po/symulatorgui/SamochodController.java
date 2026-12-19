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

public class SamochodController {

    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button deleteCarButton;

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
    //kiedy coś dodamy albo usuniemy z tej listy, ComboBox (zwijana lista w oknie progrmu) sama sie zaktualizuje
    private Samochod samochod;
    //przechowuje samochód, którym aktualnie sterujemy

    @FXML
    public void initialize() {
        samochody.add(new Samochod()); //Kotek (Korona Kielce)
        samochody.add(new Samochod("Fiat", "KR 12345", 1100));
        samochody.add(new Samochod("Audi", "KR 67890", 1500));

        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

        carComboBox.setOnAction(event -> {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        refresh();
    }
    //tworzy 3 startowe auta i wrzuca je do zwijanej listy; wybiera pierwszy z nich jako aktywny; podpina reakcje na na zmiane wyboru z listy;
    //na koniec wywołuje refresh, żeby pola od razu wypełniły sie danymi;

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
        refresh();
    }

    @FXML
    private void onStopButton() {
        if (samochod == null) return;
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onAddGasButton() {
        if (samochod == null) return;
        samochod.dodajGazu();
        refresh();
    }

    @FXML
    private void onReduceGasButton() {
        if (samochod == null) return;
        samochod.ujmijGazu();
        refresh();
    }

    @FXML
    private void onPressClutchButton() {
        if (samochod == null) return;
        samochod.wcisnijSprzeglo();
        refresh();
    }

    @FXML
    private void onReleaseClutchButton() {
        if (samochod == null) return;
        samochod.zwolnijSprzeglo();
        refresh();
    }

    @FXML
    private void onDeleteCarButton() {
        if (samochod != null) {
            samochody.remove(samochod);
            carComboBox.getSelectionModel().selectFirst();
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        }
    }
    //prawie wszystkie metody przycisków robią ten sam schemat: sprawdzenie czy auto jest wybrane(if), wywołanie metody na samochod
    // i odświeżenie refresh(), żeby od razu zaktualizować pola w oknie;
    //onGearUpButton() / onGearDownButton() mają dodatkowo try {...} catch (Exception e) — łapią wyjątek ze SkrzyniaBiegow;
    //onDeleteCarButton() usuwa aktualne auto z listy samochody, zaznacza pierwsze z pozostałych i odświeża ekran;

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
    //tworzy i wyświetla okno z treścią przekazanego błędu;
}
