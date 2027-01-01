package agh.po.symulatorgui;

import javafx.fxml.FXML; //łączy pola i metody z plikiem fxml
import javafx.scene.control.Alert; //okienko z błędami
import javafx.scene.control.Button; //przyciski
import javafx.scene.control.ComboBox; //rozwijana lista
import javafx.scene.control.TextField; //pole tekstowe
import javafx.stage.Stage; //ramka małego okna
import symulator.RodzajSilnika; //enum
//klasy potrzebne do złożenia nowego samochodu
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
    //kontorlki dla przycisków, list itp. w oknie graficznym

    private SamochodController mainController;
    //przechowuje referencję (kontkat) do głównego okna SamochodController

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }
    //setter – główne okno przekazuje tu samo siebie przy otwieraniu tego formularza, żeby można było później wywołać jego metody (np. dodajSamochod i czyIstniejeRejestracja)

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(5, 6);
        gearsComboBox.getSelectionModel().selectFirst();
    }
    // wywoływana automatycznie przy otwarciu okienka – wypełnia listy wyboru silników (wszystkie pozycje z enuma RodzajSilnika) i liczby biegów (5 lub 6) oraz zaznacza domyślne pierwsze opcje

    @FXML
    private void onConfirmButton() {
        //obsługa przycisku "Dodaj" – sprawdza, czy wpisane dane są poprawne, tworzy nowe auto i oddaje je głównemu oknu
        String model = modelTextField.getText().trim();
        //pobiera wpisany tekst i ucina spacje na początku/końcu
        if (model.isEmpty()) { //jeśli puste – błąd i kończymy
            pokazBlad("Podaj model samochodu.");
            return;}
        String rejestracja = registrationTextField.getText().trim();
        if (rejestracja.isEmpty()) {
            pokazBlad("Podaj numer rejestracyjny.");
            return;}
        if (mainController.czyIstniejeRejestracja(rejestracja)) { //pyta główne okno, czy taki numer już jest na liście
            pokazBlad("Samochód o takim numerze rejestracyjnym już istnieje!");
            return;}
        double waga;
        try {
            waga = Double.parseDouble(weightTextField.getText().trim()); //zamienia wpisany tekst na liczbę
            if (waga <= 0) {
                pokazBlad("Waga musi być większa od zera.");
                return;}
        } catch (NumberFormatException e) {
            pokazBlad("Waga musi być poprawną liczbą (np. 1200)."); //jeśli ktoś wpisał litery zamiast liczby, łapiemy błąd i pokazujemy okienko
            return;}

        Silnik silnik = engineComboBox.getValue().utworz(); //tworzy nowy silnik z wybranej opcji na liście
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0, gearsComboBox.getValue()); //tworzy skrzynię na luzie z wybraną liczbą biegów
        Samochod nowy = new Samochod(model, rejestracja, waga, silnik, skrzynia); //składa cały samochód w całość

        mainController.dodajSamochod(nowy); //oddaje gotowe auto głównemu oknu
        ((Stage) confirmButton.getScene().getWindow()).close(); //zamyka to małe okienko
    }

    @FXML
    private void onCancelButton() {
        ((Stage) cancelButton.getScene().getWindow()).close();
    }
    //obsługa przycisku "Anuluj" – zamyka to małe okienko bez dodawania samochodu

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
    //wyświetla okienko z treścią błędu
}
