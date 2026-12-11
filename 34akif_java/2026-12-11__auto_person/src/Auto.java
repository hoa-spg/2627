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
    public void setEigengewicht(int eigengewicht) {
        if (eigengewicht >= 600 && eigengewicht <= 3500) {
            this.eigengewicht = eigengewicht;
        } else {
            System.out.println("Fehle: ungueltiges Eigengewicht: " + eigengewicht);
        }
    }

    public Person getFahrer() {
        return fahrer;
    }

    public Person getBeifahrer() {
        return beifahrer;
    }

    public Person getRueckbank() {
        return rueckbank;
    }

    // die Person bekommt den ersten gültigen freien Platz:
    // Fahrersitz (nur mit Führerschein), Beifahrersitz, Rückbank.
    // Ist kein Platz frei: Fehlermeldung
    public void einsteigen(Person person) {
        if (person != null) {
            if (fahrer == null && person.hasFuehrerschein()) {
                fahrer = person;
            } else if (beifahrer == null) {
                beifahrer = person;
            } else if (rueckbank == null) {
                rueckbank = person;
            } else {
                System.out.println("Fehler: Auto voll, kein Platz mehr vorhanden.");
            }


        } else {
            System.out.println("Fehler: Person ist null.");
        }
    }

    // die Person verlässt ihren Platz, dieser wird wieder frei.
    // Sitzt die Person nicht im Auto: Fehlermeldung
    public void aussteigen(Person person) {
        if (person != null) {
            if (fahrer == person) {
                fahrer = null;
            } else if (beifahrer == person) {
                beifahrer = null;
            } else if (rueckbank == person) {
                rueckbank = null;
            } else {
                System.out.println("Fehler: Person nicht im Auto.");
            }
        } else {
            System.out.println("Fehler: Person ist null.");
        }
    }

    // Eigengewicht plus Gewicht aller Insassen
    public int gesamtGewicht() {
        int summe = getEigengewicht();
        if (fahrer != null) {
            summe += fahrer.getGewicht();
        }
        if (beifahrer != null) {
            summe += beifahrer.getGewicht();
        }
        if (rueckbank != null) {
            summe += rueckbank.getGewicht();
        }
        return summe;
    }

    public String toString() {
        // TODO: toString der Personen verwenden, freie Plätze als --frei--
        String str = "Auto: " + name + ", Eigengewicht: " + eigengewicht + " kg\n";
        str += "-----------------------------------------------------------------\n";
        if (fahrer != null) {
            str += "Fahrer: " + fahrer.toString() + "\n";
        } else {
            str += "Fahrer:  --frei--\n";
        }

        if (beifahrer != null) {
            str += "Beifahrer: " + beifahrer.toString() + "\n";
        } else {
            str += "Beifahrer:  --frei--\n";
        }

        if (rueckbank != null) {
            str += "Rückbank: " + rueckbank.toString() + "\n";
        } else {
            str += "Rückbank:  --frei--\n";
        }

        str += "-----------------------------------------------------------------\n";

        return str;
    }

    public void printFahrzeug() {
        System.out.println(this);
    }
}
