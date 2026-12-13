package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {
    Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło", 15, 500.0);
    SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual", 40, 2000.0, 2, sprzeglo);
    @Test
    public void zwiekszBieg() throws Exception {
        assertThrows(Exception.class, () -> skrzynia.zwiekszBieg());

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());

        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktualnyBieg());

        //próba przekroczenia ilości biegów
        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktualnyBieg());
    }

    @Test
    public void zmniejszBieg() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło", 15, 500.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual", 40, 2000.0, 5, sprzeglo);

        assertThrows(Exception.class, () -> skrzynia.zmniejszBieg());

        //bieg na 2
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();


        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());

        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktualnyBieg());

        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktualnyBieg());
    }

    @Test
    public void ustawBieg() {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło", 15, 500.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual", 40, 2000.0, 5, sprzeglo);

        skrzynia.ustawBieg(2);
        assertEquals(2, skrzynia.getAktualnyBieg());

        skrzynia.ustawBieg(5);
        assertEquals(5, skrzynia.getAktualnyBieg());

        skrzynia.ustawBieg(-2);
        assertEquals(5, skrzynia.getAktualnyBieg());
        skrzynia.ustawBieg(10);
        assertEquals(5, skrzynia.getAktualnyBieg());
    }
}