import static org.junit.jupiter.api.Assertions.*;

class AutoTest {

    @org.junit.jupiter.api.Test
    void einsteigenPersonMitFuehrerschein() {
        Auto a = new Auto("Mercedes", 1700);
        Person p1 = new Person("Norbert", true, true, 180, 80);

        a.einsteigen(p1);

        // p1 sitzt am Fahrersitz
        assertEquals(p1, a.getFahrer());
    }

    @org.junit.jupiter.api.Test
    void einsteigenPersonOhneFuehrerschein() {
        Auto a = new Auto("Mercedes", 1700);
        Person p1 = new Person("Otto", true, false, 180, 80);

        a.einsteigen(p1);

        assertEquals(null, a.getFahrer());
        assertEquals(p1, a.getBeifahrer());
        assertEquals(null, a.getRueckbank());
    }

    @org.junit.jupiter.api.Test
    void einsteigenPersonen() {
        Auto a = new Auto("Mercedes", 1700);

        Person p1 = new Person("Otto", true, false, 180, 80);
        Person p2 = new Person("Lisa", false, true, 180, 80);
        Person p3 = new Person("Petra", false, true, 180, 80);

        a.einsteigen(p1);
        a.einsteigen(p2);
        a.einsteigen(p3);

        assertEquals(p2, a.getFahrer());
        assertEquals(p1, a.getBeifahrer());
        assertEquals(p3, a.getRueckbank());

    }

    @org.junit.jupiter.api.Test
    void einsteigenPersonenAutoVoll() {
        Auto a = new Auto("Mercedes", 1700);

        Person p1 = new Person("Otto", true, false, 180, 80);
        Person p2 = new Person("Lisa", false, false, 180, 80);
        Person p3 = new Person("Petra", false, false, 180, 80);

        a.einsteigen(p1);
        a.einsteigen(p2);
        a.einsteigen(p3); // Erwartet: Fehlermeldung, steigt nicht ein!


        assertEquals(p1, a.getBeifahrer());
        assertEquals(p2, a.getRueckbank());
        assertEquals(null, a.getFahrer());
    }

    @org.junit.jupiter.api.Test
    void aussteigenEinePersonSteigtAus() {
        Auto a = new Auto("Mercedes", 1700);
        Person p1 = new Person("Otto", true, false, 180, 80);
        Person p2 = new Person("Lisa", false, true, 180, 80);
        Person p3 = new Person("Petra", false, true, 180, 80);
        a.einsteigen(p1);
        a.einsteigen(p2);
        a.einsteigen(p3);
        assertEquals(p2, a.getFahrer());
        assertEquals(p1, a.getBeifahrer());
        assertEquals(p3, a.getRueckbank());

        a.aussteigen(p1);

        assertEquals(p2, a.getFahrer());
        assertEquals(null, a.getBeifahrer());
        assertEquals(p3, a.getRueckbank());

    }


    @org.junit.jupiter.api.Test
    void aussteigenEinePersonSteigtEinZweitesMalAus() {
        Auto a = new Auto("Mercedes", 1700);
        Person p1 = new Person("Otto", true, false, 180, 80);
        Person p2 = new Person("Lisa", false, true, 180, 80);
        Person p3 = new Person("Petra", false, true, 180, 80);
        a.einsteigen(p1);
        a.einsteigen(p2);
        a.einsteigen(p3);
        assertEquals(p2, a.getFahrer());
        assertEquals(p1, a.getBeifahrer());
        assertEquals(p3, a.getRueckbank());

        a.aussteigen(p1);

        assertEquals(p2, a.getFahrer());
        assertEquals(null, a.getBeifahrer());
        assertEquals(p3, a.getRueckbank());

        a.aussteigen(p1); // zweites mal aussteigen -> Fehlermeldung

        assertEquals(p2, a.getFahrer());
        assertEquals(null, a.getBeifahrer());
        assertEquals(p3, a.getRueckbank());
    }

    @org.junit.jupiter.api.Test
    void gesamtgewichtAutoLeer() {
        Auto a = new Auto("Mercedes", 1700);

        assertEquals(1700, a.gesamtGewicht());
    }

    @org.junit.jupiter.api.Test
    void gesamtgewichtMitPersonen() {
        Auto a = new Auto("Mercedes", 1700);
        Person p1 = new Person("Otto", true, false, 180, 100);
        Person p2 = new Person("Lisa", false, true, 180, 50);
        Person p3 = new Person("Petra", false, true, 180, 80);
        a.einsteigen(p1);
        a.einsteigen(p2);
        a.einsteigen(p3);
        assertEquals(p2, a.getFahrer());
        assertEquals(p1, a.getBeifahrer());
        assertEquals(p3, a.getRueckbank());

        assertEquals(1930, a.gesamtGewicht());

    }


    // Ausführen von toString von Auto (kein echter Testfall)
    @org.junit.jupiter.api.Test
    void testToString() {
        Auto a = new Auto("Mercedes", 1700);
        Person p1 = new Person("Otto", true, false, 180, 100);
        Person p2 = new Person("Lisa", false, true, 180, 50);
        Person p3 = new Person("Petra", false, true, 180, 80);
        a.einsteigen(p1);
        a.einsteigen(p2);
        a.einsteigen(p3);

        System.out.println(a);
    }

}