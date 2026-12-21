package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread {
    private String model;
    private String nrRejestracyjny;
    Silnik silnik;
    SkrzyniaBiegow skrzynia;
    Pozycja aktualnaPozycja;

    private volatile Pozycja cel;

    private final List<SamochodListener> listeners = new ArrayList<>();

    public Samochod(String model,String nrRejestracyjny,Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja aktualnaPozycja) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;

        setDaemon(true);
        start();
    }

    public void jedzDo (Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while(true) {
            Pozycja docelowa = cel;
            if(docelowa != null && !aktualnaPozycja.rowna(docelowa)) {
                aktualnaPozycja.przemiesc(dt, getPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public void wlacz() {
        silnik.uruchom();
        notifyListeners();
    }
    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.ustawBieg(0);
        notifyListeners();
    }

    public void zwiekszBieg() throws Exception {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty() {
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszObroty() {
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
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
        if(skrzynia.getSprzeglo().getStanSprzegla()) {
            return 0;
        } else {
            return silnik.getObroty() / 100.0 * skrzynia.getAktualnyBieg();
        }
    }

    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
    }


    public static void main(String[] args) throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo", 6, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("6-biegowa", 45, 2800.0, 6, sprzeglo);
        Silnik silnik = new Silnik("1.8 TDI", 150, 5500.0, 5000);
        Pozycja pozycjaStarowa = new Pozycja(0.0,0.0);

        Samochod samochod = new Samochod("Fiat", "KK12345", silnik, skrzynia, pozycjaStarowa);

        Pozycja cel = new Pozycja(50.0,80.0);


        samochod.wlacz();
        samochod.wcisnijSprzeglo();
        samochod.zwiekszBieg();
        samochod.zwiekszBieg();
        samochod.zwolnijSprzeglo();
        samochod.zwiekszObroty();
        samochod.jedzDo(cel);

        for(int i = 0; i < 10; i++) {
            System.out.println(samochod.aktualnaPozycja.getPozycja());
            Thread.sleep(200);
        }


    }
}

