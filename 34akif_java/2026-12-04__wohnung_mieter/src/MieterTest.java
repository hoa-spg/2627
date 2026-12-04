import static org.junit.jupiter.api.Assertions.*;

class MieterTest {

    @org.junit.jupiter.api.Test
    void bezahlenGenugGeld() {
        Mieter m = new Mieter();
        m.setGeld(500);

        int bezahlt = m.bezahlen(300);

        assertEquals(200, m.getGeld());
        assertEquals(300, bezahlt);
    }

    @org.junit.jupiter.api.Test
    void bezahlenZuwenigGeld() {
        Mieter m = new Mieter();
        m.setGeld(100);

        int bezahlt = m.bezahlen(300);

        assertEquals(100, m.getGeld());
        assertEquals(-1, bezahlt);
    }
}