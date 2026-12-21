package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;


    public void aktualizujPozycje(double deltaX, double deltaY) {
        x = deltaX;
        y = deltaY;
    }

    public void przemiesc(double dt, double V, Pozycja cel) {
        if(cel == null) {
            return;
        }

        double dx = cel.getX() - x;
        double dy = cel.getY() - y;
        double odleglosc = Math.sqrt(dx*dx + dy*dy);
        double krok = V*dt;

        if(odleglosc <= krok) {
            x = cel.getX();
            y = cel.getY();
        } else {
            x += krok*(dx/odleglosc);
            y += krok*(dy/odleglosc);
        }
    }

    public boolean rowna(Pozycja inna) {
        double tolerancja = 0.01;
        return Math.abs(x - inna.getX()) < tolerancja
                && Math.abs(y - inna.getY()) < tolerancja;
    }

    public String getPozycja() {
        return "Aktualna pozycja to x = " + x + " , y= " + y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }
}

//
