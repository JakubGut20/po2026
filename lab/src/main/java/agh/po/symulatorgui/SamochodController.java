package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class SamochodController {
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

    private Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo", 6, 450.0);
    private SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("6-biegowa", 45, 2800.0, 6, sprzeglo);
    private Silnik silnik = new Silnik("1.8 TDI", 150, 5500.0, 5000);
    private Pozycja pozycjaStartowa = new Pozycja(0.0, 0.0);
    private Samochod samochod = new Samochod("Audi", "KK12345", silnik, skrzynia, pozycjaStartowa);

    public void onWlaczButton(ActionEvent actionEvent) {
        System.out.println("Wlacz");
        samochod.wlacz();
    }

    public void onWylaczButton(ActionEvent actionEvent) {
        System.out.println("Wylacz");
        samochod.wylacz();
    }
    
    public void onZwiekszBieg(ActionEvent actionEvent) throws Exception {
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            System.out.println("Błąd: " + e.getMessage());
        }
    }

    public void onZmniejszBieg(ActionEvent actionEvent) throws Exception {
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            System.out.println("Błąd: " + e.getMessage());
        }
    }

    public void onDodajGazuButton(ActionEvent actionEvent) {
        samochod.getSilnik().zmniejszObroty();
    }

    public void onDodajUjmijButton(ActionEvent actionEvent) {
        samochod.getSilnik().zwiekszObroty();
    }

    public void onNacisnijSprzegloButton(ActionEvent actionEvent) {
        samochod.getSkrzynia().getSprzeglo().wcisnij();
    }

    public void onZwolnijSprzegloButton(ActionEvent actionEvent) {
        samochod.getSkrzynia().getSprzeglo().zwolnij();
    }

    public void onDodajNowyButton(ActionEvent actionEvent) {
    }

    public void onUsunButton(ActionEvent actionEvent) {
    }
}
