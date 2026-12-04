import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WohnungTest {

    @Test
    void testToStringMitMieter() {
        Wohnung w1 = new Wohnung();
        Mieter m1 = new Mieter();
        w1.setMieter(m1);
        w1.print();
    }

    @Test
    void testToStringOhneMieter() {
        Wohnung w1 = new Wohnung();
        w1.print();
    }

    @Test
    void mieteBezahlenOk() {
        // Vorbereiten ("Arrange")
        Wohnung w1 = new Wohnung();
        Mieter m1 = new Mieter();
        w1.setMiete(500);
        m1.setGeld(900);
        w1.setMieter(m1);
        w1.print();

        // Aktion durchfühten ("das was wir testen wollen tun")  ("Act")
        w1.mieteEinheben();

        // Überprüfen ("Assert");
        assertEquals(400, m1.getGeld());
        assertEquals(500, w1.getMieteinnahmen());
    }

    @Test
    void mieteBezahlenNichtOk() {
        // Vorbereiten ("Arrange")
        Wohnung w1 = new Wohnung();
        Mieter m1 = new Mieter();
        w1.setMiete(500);
        m1.setGeld(300);
        w1.setMieter(m1);
        w1.print();

        // Aktion durchfühten ("das was wir testen wollen tun")  ("Act")
        w1.mieteEinheben();

        // Überprüfen ("Assert");
        assertEquals(300, m1.getGeld());
        assertEquals(0, w1.getMieteinnahmen());
    }
}