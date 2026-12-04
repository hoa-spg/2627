public class Auto {

    private String name;
    private int eigengewicht;
    private Person fahrer;
    private Person beifahrer;
    private Person rueckbank;

    public Auto() {
        setName("n/a");
        setEigengewicht(1300);
    }

    public Auto(String name, int eigengewicht) {
        setName(name);
        setEigengewicht(eigengewicht);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            System.out.println("Fehler: ungueltiger Name: " + name);
        }
    }

    public int getEigengewicht() {
        return eigengewicht;
    }

    // Eigengewicht muss zwischen 600 und 3500 kg liegen
    public void setEigengewicht(int gewicht) {
        // TODO
    }

    // die Person bekommt den ersten gültigen freien Platz:
    // Fahrersitz (nur mit Führerschein), Beifahrersitz, Rückbank.
    // Ist kein Platz frei: Fehlermeldung
    public void einsteigen(Person person) {
        // TODO
    }

    // die Person verlässt ihren Platz, dieser wird wieder frei.
    // Sitzt die Person nicht im Auto: Fehlermeldung
    public void aussteigen(Person person) {
        // TODO
    }

    // Eigengewicht plus Gewicht aller Insassen
    public int gesamtGewicht() {
        // TODO
        return 0;
    }

    public String toString() {
        // TODO: toString der Personen verwenden, freie Plätze als --frei--
        return "";
    }

    public void printFahrzeug() {
        System.out.println(this);
    }
}
