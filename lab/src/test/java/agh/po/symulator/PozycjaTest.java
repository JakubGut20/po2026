package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void przemiesc() {
        Pozycja aktualnaPoz = new Pozycja(0,0);
        Pozycja cel = new Pozycja(10,50);

        aktualnaPoz.przemiesc(10,1, cel);
    }
}