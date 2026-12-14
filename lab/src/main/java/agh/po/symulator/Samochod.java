package agh.po.symulator;

public class Samochod {
    private String model;
    private String nrRejestracyjny;
    Silnik silnik;
    SkrzyniaBiegow skrzynia;
    Pozycja aktualnaPozycja;

    public Samochod(String model,String nrRejestracyjny,Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja aktualnaPozycja) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;
    }

    public void wlacz() {
        silnik.uruchom();
    }
    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.ustawBieg(0);
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Pozycja getAktualnaPozycja() {
        return aktualnaPozycja;
    }

    public String getModel() {
        return model;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    public int getWaga() {
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public double getPredkosc() {
        return silnik.getObroty() / 100.0 * skrzynia.getAktualnyBieg();
    }

    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
    }


    public static void main(String[] args) {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo", 6, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("6-biegowa", 45, 2800.0, 6, sprzeglo);
        Silnik silnik = new Silnik("1.8 TDI", 150, 5500.0, 5000);
        Pozycja pozycjaStarowa = new Pozycja(0.0,0.0);

        Samochod mojSamochod = new Samochod("Opel","KK12345",silnik, skrzynia,pozycjaStarowa);

        mojSamochod.wlacz();
        System.out.println("Obroty po włączeniu: " + mojSamochod.getSilnik().getObroty());

        try {
            mojSamochod.getSkrzynia().getSprzeglo().wcisnij();
            mojSamochod.getSkrzynia().zwiekszBieg();
            mojSamochod.getSkrzynia().getSprzeglo().zwolnij();
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }

        System.out.println("Aktualny bieg: " + mojSamochod.getSkrzynia().getAktualnyBieg());
        System.out.println("Stan sprzegla: " + mojSamochod.getSkrzynia().getSprzeglo().getStanSprzegla());
        System.out.println(mojSamochod.getAktualnaPozycja().getPozycja());

        mojSamochod.wylacz();
        System.out.println("Obroty: " + mojSamochod.getSilnik().getObroty() + " Bieg: " + mojSamochod.getSkrzynia().getAktualnyBieg());
    }
}

