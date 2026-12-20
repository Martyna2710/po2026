package agh.po.symulatorgui;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import symulator.RodzajSilnika;
import symulator.Samochod;
import symulator.Silnik;
import symulator.SkrzyniaBiegow;

public class DodajSamochodController {

    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private ComboBox<Integer> gearsComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;
    // uchwyty do pól i przycisków z dodaj-samochod-view.fxml (wstrzykiwane przez JavaFX);

    private SamochodController mainController;

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }
    // zapisuje referencję do głównego kontrolera, żeby po kliknięciu "Dodaj" móc przekazać mu nowy samochód;

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(5, 6);
        gearsComboBox.getSelectionModel().selectFirst();
    }
    // przy otwarciu okna wypełnia listy rozwijane gotowymi silnikami (z enuma) i liczbą biegów oraz zaznacza pierwsze pozycje;

    @FXML
    private void onConfirmButton() {
        String model = modelTextField.getText().trim();
        if (model.isEmpty()) {
            pokazBlad("Podaj model samochodu.");
            return;
        }

        String rejestracja = registrationTextField.getText().trim();
        if (rejestracja.isEmpty()) {
            pokazBlad("Podaj numer rejestracyjny.");
            return;
        }
        if (mainController.czyIstniejeRejestracja(rejestracja)) {
            pokazBlad("Samochód o takim numerze rejestracyjnym już istnieje!");
            return;
        }

        double waga;
        try {
            waga = Double.parseDouble(weightTextField.getText().trim());
            if (waga <= 0) {
                pokazBlad("Waga musi być większa od zera.");
                return;
            }
        } catch (NumberFormatException e) {
            pokazBlad("Waga musi być poprawną liczbą (np. 1200).");
            return;
        }

        Silnik silnik = engineComboBox.getValue().utworz();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0, gearsComboBox.getValue());
        Samochod nowy = new Samochod(model, rejestracja, waga, silnik, skrzynia);

        mainController.dodajSamochod(nowy);
        ((Stage) confirmButton.getScene().getWindow()).close();
    }
    // waliduje dane z formularza (puste pola, duplikat rejestracji, poprawna liczba w wadze przez try/catch);
    // tworzy nowy obiekt Silnik (utworz()), SkrzyniaBiegow i Samochod, przekazuje auto do głównego kontrolera i zamyka to okno;

    @FXML
    private void onCancelButton() {
        ((Stage) cancelButton.getScene().getWindow()).close();
    }
    // zamyka okno dodawania bez zapisywania;

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
    // wyświetla okienko z komunikatem błędu walidacji;
}
