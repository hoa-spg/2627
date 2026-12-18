public class Markt {

    private String name;
    private String stadt;

    private Stand pos1;
    private Stand pos2;
    private Stand pos3;
    private Stand pos4;

    public Markt() {
        setName("Heumarkt");
        setStadt("Wien");
    }

    public Markt(String name, String stadt) {
        setName(name);
        setStadt(stadt);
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

    public String getStadt() {
        return stadt;
    }

    public void setStadt(String stadt) {
        if (stadt != null && !stadt.isBlank()) {
            this.stadt = stadt;
        } else {
            System.out.println("Fehler: ungueltige Stadt: " + stadt);
        }
    }

    // keine Set-Methoden für die Stellplätze:
    // werden nur von standHinzufuegen verändert
    public Stand getPos1() {
        return pos1;
    }

    public Stand getPos2() {
        return pos2;
    }

    public Stand getPos3() {
        return pos3;
    }

    public Stand getPos4() {
        return pos4;
    }

    // der Stand bekommt den ersten freien Stellplatz, Rückgabewert true.
    // Ist kein Platz frei oder gibt es bereits einen Essensstand:
    // Fehlermeldung und Rückgabewert false
    public boolean standHinzufuegen(Stand stand) {
        if (stand != null) {
            if (stand.isEssen() && anzahlEssensStaende() < 1 || !stand.isEssen()) {
                if (pos1 == null) {
                    pos1 = stand;
                } else if (pos2 == null) {
                    pos2 = stand;
                } else if (pos3 == null) {
                    pos3 = stand;
                } else if (pos4 == null) {
                    pos4 = stand;
                } else {
                    System.out.println("Fehler: Markt voll, kein Stellplatz mehr vorhanden.");
                    return false;
                }
            } else {
                System.out.println("Fehler: es ist nur ein Essensstand erlaubt.");
                return false;
            }
        } else {
            System.out.println("Fehler: Stand ist null.");
            return false;
        }
        return true;
    }

    public Stand standEntfernen(String name) {
        if (name != null) {
            if (pos1 != null && pos1.getName().equals(name)) {
                Stand stand = pos1;
                pos1 = null;
                return stand;
            }
            if (pos2 != null && pos2.getName().equals(name)) {
                Stand stand = pos2;
                pos2 = null;
                return stand;
            }
            if (pos3 != null && pos3.getName().equals(name)) {
                Stand stand = pos3;
                pos3 = null;
                return stand;
            }
            if (pos4 != null && pos4.getName().equals(name)) {
                Stand stand = pos4;
                pos4 = null;
                return stand;
            }
        } else{
            System.out.println("Fehler: name ist null.");
        }
        return null;
    }

    public int anzahlStaende() {
        int anzahl = 0;
        if (pos1 != null) {
            // anzahl = anzahl + 1;
            anzahl++;
        }
        if (pos2 != null) {
            anzahl++;
        }
        if (pos3 != null) {
            anzahl++;
        }
        if (pos4 != null) {
            anzahl++;
        }
        return anzahl;
    }

    public int anzahlEssensStaende() {
        int anzahl = 0;
        if (pos1 != null && pos1.isEssen()) {
            anzahl++;
        }
        if (pos2 != null && pos2.isEssen()) {
            anzahl++;
        }
        if (pos3 != null && pos3.isEssen()) {
            anzahl++;
        }
        if (pos4 != null && pos4.isEssen()) {
            anzahl++;
        }
        return anzahl;
    }

    public int anzahlFreiePlaetze() {
        return 4 - anzahlStaende();
    }

    public String toString() {
        String str = "Name: " + name + "\n";
        str += "Stadt: " + stadt + "\n";
        str += "--------------------------------------\n";
        if (pos1 != null) {
            str += "Stand 1: " + pos1.toString() + "\n";
        } else {
            str += "Stand 1: -leer-\n";
        }

        if (pos2 != null) {
            str += "Stand 2: " + pos2.toString() + "\n";
        } else {
            str += "Stand 2: -leer-\n";
        }

        if (pos3 != null) {
            str += "Stand 3: " + pos3.toString() + "\n";
        } else {
            str += "Stand 3: -leer-\n";
        }

        if (pos4 != null) {
            str += "Stand 4: " + pos4.toString() + "\n";
        } else {
            str += "Stand 4: -leer-\n";
        }

        str += "--------------------------------------";

        return str;
    }

    public void printMarkt() {
        System.out.println(this);
    }
}
