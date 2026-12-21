package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import java.util.List;

public class SamochodController implements SamochodListener {
    @FXML public TextField modelTextField;
    @FXML public TextField nrRejestracyjnyTextField;
    @FXML public TextField wagaSamochoduTextField;
    @FXML public TextField predkoscTextField;
    @FXML public Button wlaczButton;
    @FXML public Button wylaczButton;


    @FXML public TextField skrzyniaNazwaTextField;
    @FXML public TextField skrzyniaCenaTextField;
    @FXML public TextField skrzyniaWagaTextField;
    @FXML public TextField biegTextField;
    @FXML public Button zwiekszBiegButton;
    @FXML public Button zmniejszBiegButton;

    @FXML public TextField silnikNazwaTextField;
    @FXML public TextField silnikCenaTextField;
    @FXML public TextField silnikWagaTextField;
    @FXML public TextField obrotyTextField;
    @FXML public Button dodajGazuButton;
    @FXML public Button ujmijGazuButton;

    @FXML public TextField sprzegloNazwaTextField;
    @FXML public TextField sprzegloCenaTextField;
    @FXML public TextField sprzegloWagaTextField;
    @FXML public TextField sprzegloStanTextField;
    @FXML public Button nacisnijSprzegloButton;
    @FXML public Button zwolnijSprzegloButton;

    @FXML public ComboBox<Samochod> samochodComboBox;
    @FXML public Button dodajNowyButton;
    @FXML public Button usunButton;

    @FXML public Pane mapaPane;
    @FXML public VBox carBox;
    @FXML public ImageView carImageView;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();

    private Samochod samochod;

    private void refresh() {
        //pola z kl. samochod
        modelTextField.setText(samochod.getModel());
        nrRejestracyjnyTextField.setText(samochod.getNrRejestracyjny());
        wagaSamochoduTextField.setText(String.valueOf(samochod.getWaga()));
        predkoscTextField.setText(String.valueOf(samochod.getPredkosc()));

        //komponent
        Silnik silnik = samochod.getSilnik();
        SkrzyniaBiegow skrzynia = samochod.getSkrzynia();
        Sprzeglo sprzeglo = skrzynia.getSprzeglo();

        elementyZKomponentu(silnik, silnikNazwaTextField, silnikCenaTextField, silnikWagaTextField);
        obrotyTextField.setText(String.valueOf(silnik.getObroty()));

        elementyZKomponentu(skrzynia, skrzyniaNazwaTextField, skrzyniaCenaTextField, skrzyniaWagaTextField);
        biegTextField.setText(String.valueOf(skrzynia.getAktualnyBieg()));

        elementyZKomponentu(sprzeglo, sprzegloNazwaTextField, sprzegloCenaTextField, sprzegloWagaTextField);
        if(sprzeglo.getStanSprzegla()) {
            sprzegloStanTextField.setText("Wciśnięte");
        } else {
            sprzegloStanTextField.setText("Zwolnione");
        }

        //przesuwanie ikony
        carBox.setTranslateX(samochod.getAktualnaPozycja().getX());
        carBox.setTranslateY(samochod.getAktualnaPozycja().getY());

    }

    private void elementyZKomponentu(Komponent k, TextField nazwa, TextField cena, TextField waga) {
        nazwa.setText(k.getNazwa());
        cena.setText(String.valueOf(k.getCena()));
        waga.setText(String.valueOf(k.getWaga()));
    }

    @FXML public void onWlaczButton() {
        samochod.wlacz();

        //refresh();
    }

    @FXML public void onWylaczButton() {
        samochod.wylacz();

        //refresh();
    }

    @FXML public void onZwiekszBieg() {
        try {
            //samochod.getSkrzynia().zwiekszBieg();
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }

        //refresh();
    }

    @FXML public void onZmniejszBieg() {
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }

        //refresh();
    }

    @FXML public void onDodajGazuButton() {
        samochod.zwiekszObroty();

        //refresh();
    }

    @FXML public void onDodajUjmijButton() {
        //samochod.getSilnik().zmniejszObroty();
        samochod.zmniejszObroty();
        //refresh();
    }

    @FXML public void onNacisnijSprzegloButton() {
        samochod.wcisnijSprzeglo();

        //refresh();
    }

    @FXML public void onZwolnijSprzegloButton() {
        //samochod.getSkrzynia().getSprzeglo().zwolnij();
        samochod.zwolnijSprzeglo();
        //refresh();
    }

    @FXML public void onDodajNowyButton() {

        //refresh();
    }

    @FXML public void onUsunButton() {

        //refresh();
    }


    @FXML public void initialize() {
        //tworzenie samochodow
        samochody.add(new Samochod("Fiat Punto", "KR  12345",
                new Silnik("1.2", 95, 3200.0, 5500),
                new SkrzyniaBiegow("5-biegowa", 35,1900.0,5,
                        new Sprzeglo("Valeo", 5, 380.0)),
                new Pozycja(0.0,0.0)));

        samochody.add(new Samochod("Audi A4", "KK 67890",
                new Silnik("2.0 TDI", 165, 9800.0, 4800),
                new SkrzyniaBiegow("6-biegowa", 48, 4200.0, 6,
                        new Sprzeglo("cierne", 7, 690.0)),
                new Pozycja(120.0, 80.0)));

        samochody.add(new Samochod("Toyota Corolla", "KRA 4521C",
                new Silnik("1.6 VVT", 120, 6500.0, 6200),
                new SkrzyniaBiegow("manualna (6 biegowa)", 42, 3100.0, 6,
                        new Sprzeglo("Aisin", 6, 520.0)),
                new Pozycja(260.0, 30.0)));

        samochody.add(new Samochod("BMW 330d", "WE 7788K",
                new Silnik("3.0 R6", 195, 18500.0, 5000),
                new SkrzyniaBiegow("6-biegowa sportowa", 55, 6800.0, 6,
                        new Sprzeglo("Sachs Performance", 9, 1250.0)),
                new Pozycja(380.0, 200.0)));

        samochody.add(new Samochod("Mazda MX-5", "KT 31337",
                new Silnik("2.0 Skyactiv-G", 110, 8900.0, 7500),
                new SkrzyniaBiegow("6-biegowa", 33, 3900.0, 6,
                        new Sprzeglo("Exedy", 5, 610.0)),
                new Pozycja(60.0, 280.0)));

        samochodComboBox.setItems(samochody);
        //samochodComboBox.getSelectionModel().selectFirst();
        //samochod = samochodComboBox.getSelectionModel().getSelectedItem();

       // samochodComboBox.setOnAction(event -> {
         //   samochod = samochodComboBox.getSelectionModel().getSelectedItem();
           // refresh();
        //});

        samochodComboBox.setOnAction(event ->
                ustawAktywny(samochodComboBox.getSelectionModel().getSelectedItem()));

        samochodComboBox.getSelectionModel().selectFirst();
        ustawAktywny(samochodComboBox.getSelectionModel().getSelectedItem());

        //refresh();

        mapaPane.setOnMouseClicked(event -> {
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
        });
    }

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }

    private void ustawAktywny(Samochod nowy) {
        if(samochod != null) {
            samochod.removeListener(this);
        }
        samochod = nowy;
        if(samochod != null) {
            samochod.addListener(this);
        }
        refresh();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
