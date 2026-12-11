import static org.junit.jupiter.api.Assertions.*;

/**
 * Mit Claude Code generiert
 */
class PersonTest {

    // ---------- Konstruktoren ----------

    @org.junit.jupiter.api.Test
    void defaultKonstruktor() {
        Person p = new Person();

        assertEquals("n/a", p.getName());
        assertTrue(p.isMaennlich());
        assertTrue(p.hasFuehrerschein());
        assertEquals(170, p.getGroesse());
        assertEquals(70, p.getGewicht());
    }

    @org.junit.jupiter.api.Test
    void konstruktorMitParametern() {
        Person p = new Person("Lisa", false, true, 165, 55);

        assertEquals("Lisa", p.getName());
        assertFalse(p.isMaennlich());
        assertTrue(p.hasFuehrerschein());
        assertEquals(165, p.getGroesse());
        assertEquals(55, p.getGewicht());
    }

    @org.junit.jupiter.api.Test
    void konstruktorMitUngueltigenWerten() {
        Person p = new Person("", true, false, 300, 10); // Erwartet: Fehlermeldungen

        // ungueltige Werte werden nicht gesetzt
        assertNull(p.getName());
        assertEquals(0, p.getGroesse());
        assertEquals(0, p.getGewicht());
    }

    // ---------- Name ----------

    @org.junit.jupiter.api.Test
    void setNameGueltig() {
        Person p = new Person();

        p.setName("Otto");

        assertEquals("Otto", p.getName());
    }

    @org.junit.jupiter.api.Test
    void setNameNull() {
        Person p = new Person("Otto", true, true, 180, 80);

        p.setName(null); // Erwartet: Fehlermeldung

        assertEquals("Otto", p.getName());
    }

    @org.junit.jupiter.api.Test
    void setNameLeer() {
        Person p = new Person("Otto", true, true, 180, 80);

        p.setName(""); // Erwartet: Fehlermeldung

        assertEquals("Otto", p.getName());
    }

    @org.junit.jupiter.api.Test
    void setNameNurLeerzeichen() {
        Person p = new Person("Otto", true, true, 180, 80);

        p.setName("   "); // Erwartet: Fehlermeldung

        assertEquals("Otto", p.getName());
    }

    // ---------- Geschlecht, Fuehrerschein ----------

    @org.junit.jupiter.api.Test
    void setMaennlich() {
        Person p = new Person();

        p.setMaennlich(false);
        assertFalse(p.isMaennlich());

        p.setMaennlich(true);
        assertTrue(p.isMaennlich());
    }

    @org.junit.jupiter.api.Test
    void setFuehrerschein() {
        Person p = new Person();

        p.setFuehrerschein(false);
        assertFalse(p.hasFuehrerschein());

        p.setFuehrerschein(true);
        assertTrue(p.hasFuehrerschein());
    }

    // ---------- Groesse (110 - 220) ----------

    @org.junit.jupiter.api.Test
    void setGroesseGueltig() {
        Person p = new Person();

        p.setGroesse(185);

        assertEquals(185, p.getGroesse());
    }

    @org.junit.jupiter.api.Test
    void setGroesseGrenzwerte() {
        Person p = new Person();

        p.setGroesse(110);
        assertEquals(110, p.getGroesse());

        p.setGroesse(220);
        assertEquals(220, p.getGroesse());
    }

    @org.junit.jupiter.api.Test
    void setGroesseZuKlein() {
        Person p = new Person();

        p.setGroesse(109); // Erwartet: Fehlermeldung

        assertEquals(170, p.getGroesse());
    }

    @org.junit.jupiter.api.Test
    void setGroesseZuGross() {
        Person p = new Person();

        p.setGroesse(221); // Erwartet: Fehlermeldung

        assertEquals(170, p.getGroesse());
    }

    // ---------- Gewicht (30 - 150) ----------

    @org.junit.jupiter.api.Test
    void setGewichtGueltig() {
        Person p = new Person();

        p.setGewicht(85);

        assertEquals(85, p.getGewicht());
    }

    @org.junit.jupiter.api.Test
    void setGewichtGrenzwerte() {
        Person p = new Person();

        p.setGewicht(30);
        assertEquals(30, p.getGewicht());

        p.setGewicht(150);
        assertEquals(150, p.getGewicht());
    }

    @org.junit.jupiter.api.Test
    void setGewichtZuNiedrig() {
        Person p = new Person();

        p.setGewicht(29); // Erwartet: Fehlermeldung

        assertEquals(70, p.getGewicht());
    }

    @org.junit.jupiter.api.Test
    void setGewichtZuHoch() {
        Person p = new Person();

        p.setGewicht(151); // Erwartet: Fehlermeldung

        assertEquals(70, p.getGewicht());
    }

    // ---------- BMI ----------

    @org.junit.jupiter.api.Test
    void bmiBerechnen() {
        Person p = new Person("Norbert", true, true, 200, 80);

        // 80 / (2.0 * 2.0) = 20.0
        assertEquals(20.0, p.bmiBerechnen(), 0.001);
    }

    @org.junit.jupiter.api.Test
    void bmiBerechnenKommazahl() {
        Person p = new Person("Otto", true, false, 180, 80);

        // 80 / (1.8 * 1.8) = 24.69...
        assertEquals(24.69, p.bmiBerechnen(), 0.01);
    }

    // ---------- toString ----------

    @org.junit.jupiter.api.Test
    void toStringMaennlich() {
        Person p = new Person("Otto", true, false, 180, 80);

        assertEquals("Otto (m), Grösse: 180 cm, Gewicht: 80 kg", p.toString());
    }

    @org.junit.jupiter.api.Test
    void toStringWeiblich() {
        Person p = new Person("Lisa", false, true, 165, 55);

        assertEquals("Lisa (w), Grösse: 165 cm, Gewicht: 55 kg", p.toString());
    }
}
