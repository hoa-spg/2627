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
        } else{
            System.out.println("Fehler: ungueltiges Eigengewicht: " + eigengewicht);
        }
    }

    // die Person bekommt den ersten gültigen freien Platz:
    // Fahrersitz (nur mit Führerschein), Beifahrersitz, Rückbank.
    // Ist kein Platz frei: Fehlermeldung
    public void einsteigen(Person person) {

        if (person != null) {
            if (fahrer == null && person.hasFuehrerschein()) { // schauen, ob Fahrersitz frei ist
                fahrer = person;
            } else {
                if (beifahrer == null) {
                    beifahrer = person;
                } else {
                    if (rueckbank == null) {
                        rueckbank = person;
                    } else {
                        System.out.println("Fehler: kein gültiger Platz mehr im Auto vorhanden, Person kann nicht einsteigen.");
                    }
                }
            }
        } else {
            System.out.println("Fehler: ungueltige Person (null).");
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
            System.out.println("Fehler: ungueltige Person (null).");
        }            
    }

    // Eigengewicht plus Gewicht aller Insassen
    public int gesamtGewicht() {
        int gesamtGewicht = eigengewicht;
        if (fahrer != null) {
            gesamtGewicht = gesamtGewicht + fahrer.getGewicht();
        } 
        if (beifahrer != null) {
            gesamtGewicht = gesamtGewicht + beifahrer.getGewicht();
        }                    
        if (rueckbank != null) {
            gesamtGewicht = gesamtGewicht + rueckbank.getGewicht();
        }
  
        return gesamtGewicht;
    }

    public String toString() {
        String str = "Auto: " + name + ", Eigengewicht: " + eigengewicht + " kg\n";
        str = str + "---------------------------------------\n";
        if (fahrer != null) {
            str = str + "Fahrer: " + fahrer + "\n";
        } else {
            str = str + "Fahrer: --frei--\n";
        }
        
        if (beifahrer != null) {
            str = str + "Beifahrer: " + beifahrer + "\n";
        } else {
            str = str + "Beifahrer: --frei--\n";
        }
        
        if (rueckbank != null) {
            str = str + "Rückbank: " + rueckbank + "\n";
        } else {
            str = str + "Rückbank: --frei--\n";
        }
        str = str + "---------------------------------------\n";
        return str;
    }

    public void printFahrzeug() {
        System.out.println(this);
    }
}
