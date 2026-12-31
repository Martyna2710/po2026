package agh.po.symulatorgui;

import symulator.Samochod;
import symulator.SamochodListener;
import symulator.Pozycja;
//importy logiki samochodu (sam obiekt samochód, słuchacze i pozycja, którą wybieramy kliknięciem w ekran)
import javafx.scene.control.Alert; //okno z błędem
import javafx.scene.control.Button; //przycisk
import javafx.scene.control.ComboBox; //rozwijana lista
import javafx.scene.control.TextField; //pole tekstowe
import javafx.scene.image.ImageView; //wyświetlanie obrazka (obrazek kotka)
import javafx.scene.layout.Pane; //mapa, po której jeździ samochód
//elementy widoczne na ekranie (konrolki)
import javafx.collections.FXCollections; //klasa pomocnicza do tworzenia specjalnych list
import javafx.collections.ObservableList; //specjalna lista - kiedy doda się lub usunie do niej samochód, ComboList sama się zaktualizuje
//listy dla GUI
import javafx.fxml.FXML; //skleja logike z GUI
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
//te same 3 klasy służące do otwierania mniejszego, drugiego okna
import java.io.IOException; //obsługa wyjątków
//.fxml i drugie okno
import javafx.application.Platform; //tylko wątek GUI może modyfikować ekran

public class SamochodController implements SamochodListener {
//mózg całego głównego okna
// implements SamochodListener – kontroler staje się obserwatorem (słuchaczem) zmian w samochodzie;
//SamochodListener mówi, że wszystkie klasy, które chcą dostawać powiadomienia o zmianach, muszą mieć u siebie metodę update(). SamochodController definiuje tę metodę (odświeżanie GUI) i jest słuchaczem — a kiedy w aucie coś się zmieni, to klasa Samochod wywołuje na nim update(), żeby ekran się zaktualizował.

    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button deleteCarButton;
    @FXML
    //@FXML - mimo, że pole jest prywatne, pozwól plikowi .fxml z nim połączyć
    //pola łączą się po nazwie fx:id="..." w pliku .fxml
    //metody łączą się po naziwe onAction="#..."
    private void onAddCarButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        //wskazuje plik z wyglądem okna
        Stage stage = new Stage();
        //tworzy nowe okno
        stage.setScene(new Scene(loader.load()));
        //pakuje to co jest w pliku z opisem graficznym do okna
        stage.setTitle("Dodaj nowy samochód");
        //tytuł
        DodajSamochodController ctrl = loader.getController();
        //pobiera kontroler drugiego okna z drugiego loadera
        ctrl.setMainController(this);
        //jeżeli w nowym okienku przypiszemy drugi samochód, tamto okno dzięki tej linijce przekaże info o tym do głownego okna
        stage.show();
        //pokazuje okno na ekranie
    }

    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy); //dodaje nowy samochód do listy samochody - ponieważ lista jest "obserwowalna", nowa pozycja od razu pojawia się w ComboList
        carComboBox.getSelectionModel().select(nowy); //zaznacza nowo dodane auto jako aktywne
        ustawAktywny(nowy); //przełącza główne okno na sterowanie nowym samochodem
    }
    //odbiera nowe auto z drugiego okna

    public boolean czyIstniejeRejestracja(String rejestracja) {
        for (Samochod s : samochody) {
            if (s.getNrRejestracyjny().equalsIgnoreCase(rejestracja)) {  // sprawdza czy rejestracja już istnieje (ignorując wielkość liter) – jeśli tak, od razu przerywa i zwraca true
                return true;
            }
        }
        return false;
    }
    //2 samochody nie mogą mieć tej samej rejestracji
    @FXML private TextField modelTextField;
    @FXML private TextField regNumberTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField statusTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;
    //ogólne pola i zapłon

    @FXML private TextField rpmTextField;
    @FXML private Button addGasButton;
    @FXML private Button reduceGasButton;
    //silnik

    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;
    //skrzynai biegów

    @FXML private TextField clutchStateTextField;
    @FXML private Button pressClutchButton;
    @FXML private Button releaseClutchButton;
    //sprzęgło

    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;
    //mapa (do jazdy)

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    //kiedy coś dodamy albo usuniemy z tej listy, ComboBox (rozwijana lista w oknie programu) sama sie zaktualizuje
    private Samochod samochod;
    //przechowuje samochód, którym aktualnie sterujemy

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }
    // metoda z interfejsu SamochodListener – wywoływana przez Samochod po każdej zmianie
    //Platform.runLater(() -> refresh()); - przekazuje wywołanie refresh() do wątku GUI, bo w JavaFX tylko wątek GUI może zmieniać ekran (a update() może przyjść z wątku samochodu)

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this); //wypisuje kontroler ze starego auta, żeby przestało nas powiadamiać
        samochod = nowy; //ustawia nowy aktywny samochód (może być null po usunięciu ostatniego)
        if (samochod != null) samochod.addListener(this); //zapisuje kontroler jako słuchacza nowego auta
        refresh(); //od razu odświeża ekran danymi nowego auta
    }

    @FXML
    public void initialize() {
        //metoda wywołuje się raz przy starcie okna - przygotowuje wszystko
        samochody.add(new Samochod()); //Kotek (Korona Kielce)
        samochody.add(new Samochod("Fiat", "KR 12345", 1100));
        samochody.add(new Samochod("Audi", "KR 67890", 1500));
        //wrzucamy 3 startowe samochody do wyboru do ComboBox

        carComboBox.setItems(samochody); //włączamy rozwijaną listę
        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem())); //samochód, który został wybrany z listy staje się aktywny, a słuchacz (SamohodController) nasłuchuje właśnie od niego
        carComboBox.getSelectionModel().selectFirst(); //na stracie programu zaznaczany jest pierwszy samochód z listy
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()); //ustaiwa pierwszy samochód z listy (ten wybrany) jako aktywny

        mapPane.setOnMouseClicked(event -> { //podpina reakcję na kliknięcie myszką na panelu mapy (event zawiera dane tego kliknięcia - współrzędne kursora)
            if (samochod == null) return; //jeśli nie ma samochodu - nic nie robimy
            Pozycja cel = new Pozycja(event.getX(), event.getY()); //tworzy obiekt Pozycja w miejscu klikniętym na mapie
            samochod.jedzDo(cel); //ustawia cel dla aktywnego samochodu
        });
    }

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
        //jeśli nie ma żadnego samichodu, czyści wszystkoe pola tekstowe i wychodzi przez return

        modelTextField.setText(samochod.getModel());
        regNumberTextField.setText(samochod.getNrRejestracyjny());
        weightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(String.valueOf(samochod.getPredkosc()));
        statusTextField.setText(samochod.isWlaczony() ? "Tak" : "Nie");

        rpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getPrzelozenie()));
        clutchStateTextField.setText(samochod.getSprzeglo().getStanSprzegla() ? "Wciśnięte" : "Zwolnione");
        //przypisywanie aktualnych danych samochodu do pól
        //pola przyjmują tylko String:
        //jeżeli dana już jest stringiem - po prostu przypisujemy
        //jeżeli jest liczbą (int/double) - robimy z nich stringa String.valueOf
        //jeżeli boolean - skrócony if / else

        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
        //pobiera aktualne współrzędne samochodu. refresh() odpala się co mega króciutko, wiec to tworzy animacje jazdy po ekranie
    }

    @FXML
    private void onStartButton() {
        if (samochod == null) return;
        samochod.wlacz();
    }
    //odpalanie auta

    @FXML
    private void onStopButton() {
        if (samochod == null) return;
        samochod.wylacz();
    }
    //gaszenie auta

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }
    // próbuje zwiększyć bieg; jeśli skrzynia rzuci wyjątek (np. brak sprzęgła), łapie go i pokazuje komunikat w oknie błędu

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }
    // próbuje zmniejszyć bieg; jeśli skrzynia rzuci wyjątek (np. brak sprzęgła), łapie go i pokazuje komunikat w oknie błędu
    @FXML
    private void onAddGasButton() {
        if (samochod == null) return;
        samochod.dodajGazu();
    }
    //dodaje gazu

    @FXML
    private void onReduceGasButton() {
        if (samochod == null) return;
        samochod.ujmijGazu();
    }
    //ujmuje gazu

    @FXML
    private void onPressClutchButton() {
        if (samochod == null) return;
        samochod.wcisnijSprzeglo();
    }
    //naciska sprzęgło

    @FXML
    private void onReleaseClutchButton() {
        if (samochod == null) return;
        samochod.zwolnijSprzeglo();
    }
    //zwalnia sprzęgło

    @FXML
    private void onDeleteCarButton() {
        if (samochod != null) {
            samochody.remove(samochod);
            carComboBox.getSelectionModel().selectFirst();
            ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
        }
    }
    //jeśli jest samochód do ustnięcia to go usuwa, ustawia pierwszy z listy jak wybrany i wywołuje metodę ustawAktywny()

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
    //tworzy i wyświetla okno z treścią przekazanego błędu;
}