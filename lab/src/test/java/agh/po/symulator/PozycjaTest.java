package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void przemiesc() {
        Pozycja aktualnaPoz = new Pozycja(0,0);
        Pozycja cel = new Pozycja(10,50);
        //1 - normalny ruch
        aktualnaPoz.przemiesc(10,1, cel);

        assertEquals(1.961, aktualnaPoz.getX(), 0.001);
        assertEquals(9.806, aktualnaPoz.getY(), 0.001);

        //2 - dotarcie do celu (zrównanie z celem)
        aktualnaPoz.przemiesc(100,1, cel);

        assertEquals(10.0, aktualnaPoz.getX(), 0.001);
        assertEquals(50.0, aktualnaPoz.getY(), 0.001);

        //3 - podany null
        aktualnaPoz.przemiesc(10,1, null);


        assertEquals(10.0, aktualnaPoz.getX(), 0.001);
        assertEquals(50.0, aktualnaPoz.getY(), 0.001);

    }
}