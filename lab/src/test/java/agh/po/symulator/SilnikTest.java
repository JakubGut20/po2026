package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SilnikTest {

    Silnik silnik = new Silnik("benzynowy",500,5000,6000);
    @Test
    public void zwiekszObroty() {
        silnik.uruchom();
        silnik.zwiekszObroty();
        assertEquals(1300, silnik.getObroty(), 0.001);

        for (int i=0; i<12; i++) {
            silnik.zwiekszObroty();
        }

        assertEquals(6000, silnik.getObroty(), 0.001);
        silnik.zatrzymaj();
    }

    @Test
    public void zmniejszObroty() {
        silnik.uruchom();
        silnik.zmniejszObroty();
        assertEquals(800, silnik.getObroty(), 0.001);

        for(int i=0; i<6; i++) {
            silnik.zwiekszObroty();
        }

        silnik.zmniejszObroty();
        assertEquals(3300, silnik.getObroty(), 0.001);
    }
}