import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MarktTest {

    // ---------- Stand hinzufügen ----------

    @Test
    void standHinzufuegenMarktLeer() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Maria's Kunsthandwerk", false);

        boolean ergebnis = m.standHinzufuegen(s1);

        assertTrue(ergebnis);
        assertEquals(s1, m.getPos1());
        assertEquals(null, m.getPos2());
        assertEquals(null, m.getPos3());
        assertEquals(null, m.getPos4());
    }

    @Test
    void standHinzufuegenMarktFastVoll() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Maria's Kunsthandwerk", false);
        Stand s2 = new Stand("Kitsch und Tand", false);
        Stand s3 = new Stand("Kerzen", false);
        Stand s4 = new Stand("Holzspielzeug", false);
        m.standHinzufuegen(s1);
        m.standHinzufuegen(s2);
        m.standHinzufuegen(s3);

        boolean ergebnis = m.standHinzufuegen(s4); // letzter freier Platz

        assertEquals(true, ergebnis);
        assertEquals(s1, m.getPos1());
        assertEquals(s2, m.getPos2());
        assertEquals(s3, m.getPos3());
        assertEquals(s4, m.getPos4());
    }

    @Test
    void standHinzufuegenMarktVoll() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Maria's Kunsthandwerk", false);
        Stand s2 = new Stand("Kitsch und Tand", false);
        Stand s3 = new Stand("Kerzen", false);
        Stand s4 = new Stand("Holzspielzeug", false);
        Stand s5 = new Stand("Christbaumschmuck", false);
        m.standHinzufuegen(s1);
        m.standHinzufuegen(s2);
        m.standHinzufuegen(s3);
        m.standHinzufuegen(s4);

        boolean ergebnis = m.standHinzufuegen(s5); // Erwartet: Fehlermeldung

        assertEquals(false, ergebnis);
        assertEquals(s1, m.getPos1());
        assertEquals(s2, m.getPos2());
        assertEquals(s3, m.getPos3());
        assertEquals(s4, m.getPos4());
    }

    @Test
    void standHinzufuegenEssensstandSchonVorhanden() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Langos und Bratkartoffeln", true);
        Stand s2 = new Stand("Punsch und Maroni", true);
        m.standHinzufuegen(s1);

        boolean ergebnis = m.standHinzufuegen(s2); // Erwartet: Fehlermeldung

        assertFalse(ergebnis);
        assertEquals(s1, m.getPos1());
        assertEquals(null, m.getPos2());
        assertEquals(null, m.getPos3());
        assertEquals(null, m.getPos4());
    }

    @Test
    void standHinzufuegenEssensstandMoeglich() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Maria's Kunsthandwerk", false);
        Stand s2 = new Stand("Langos und Bratkartoffeln", true);
        m.standHinzufuegen(s1);

        boolean ergebnis = m.standHinzufuegen(s2);

        assertTrue(ergebnis);
        assertEquals(s1, m.getPos1());
        assertEquals(s2, m.getPos2());
        assertEquals(null, m.getPos3());
        assertEquals(null, m.getPos4());
    }

    // ---------- Anzahl ----------

    @Test
    void anzahlStaende() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Maria's Kunsthandwerk", false);
        Stand s2 = new Stand("Kitsch und Tand", false);
        Stand s3 = new Stand("Langos und Bratkartoffeln", true);
        m.standHinzufuegen(s1);
        m.standHinzufuegen(s2);
        m.standHinzufuegen(s3);

        assertEquals(3, m.anzahlStaende());
    }

    @Test
    void anzahlEssensStaende() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Maria's Kunsthandwerk", false);
        Stand s2 = new Stand("Kitsch und Tand", false);
        Stand s3 = new Stand("Langos und Bratkartoffeln", true);
        m.standHinzufuegen(s1);
        m.standHinzufuegen(s2);
        m.standHinzufuegen(s3);

        assertEquals(1, m.anzahlEssensStaende());
    }

    @Test
    void anzahlFreiePlaetze() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Maria's Kunsthandwerk", false);
        Stand s2 = new Stand("Kitsch und Tand", false);
        Stand s3 = new Stand("Langos und Bratkartoffeln", true);
        m.standHinzufuegen(s1);
        m.standHinzufuegen(s2);
        m.standHinzufuegen(s3);

        assertEquals(1, m.anzahlFreiePlaetze());
    }

    // ---------- Stand entfernen ----------

    @Test
    void standEntfernenNameVorhanden() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Maria's Kunsthandwerk", false);
        Stand s2 = new Stand("Kitsch und Tand", false);
        Stand s3 = new Stand("Langos und Bratkartoffeln", true);
        m.standHinzufuegen(s1);
        m.standHinzufuegen(s2);
        m.standHinzufuegen(s3);

        Stand entfernt = m.standEntfernen("Kitsch und Tand");

        assertEquals(s2, entfernt);
        assertEquals(s1, m.getPos1());
        assertEquals(null, m.getPos2());
        assertEquals(s3, m.getPos3());
        assertEquals(null, m.getPos4());
    }

    @Test
    void standEntfernenNameNichtVorhanden() {
        Markt m = new Markt("Christkindlmarkt", "Wien");
        Stand s1 = new Stand("Maria's Kunsthandwerk", false);
        Stand s2 = new Stand("Kitsch und Tand", false);
        Stand s3 = new Stand("Langos und Bratkartoffeln", true);
        m.standHinzufuegen(s1);
        m.standHinzufuegen(s2);
        m.standHinzufuegen(s3);

        Stand entfernt = m.standEntfernen("Kerzen");

        assertEquals(null, entfernt);
        assertEquals(s1, m.getPos1());
        assertEquals(s2, m.getPos2());
        assertEquals(s3, m.getPos3());
        assertEquals(null, m.getPos4());
    }
}
