public class Wohnung {

    private String adresse;
    private Mieter mieter;
    private int miete;
    private int mieteinnahmen;

    public Wohnung() {
        setAdresse("n/a");
        setMiete(800);
        mieteinnahmen = 0;
    }

    public Wohnung(String adresse, int miete) {
        setAdresse(adresse);
        setMiete(miete);
        mieteinnahmen = 0;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        if (adresse != null && !adresse.isBlank()) {
            this.adresse = adresse;
        } else {
            System.out.println("Fehler: ungueltige Adresse: " + adresse);
        }
    }

    public Mieter getMieter() {
        return mieter;
    }

    public void setMieter(Mieter mieter) {
        if (mieter != null) {
            this.mieter = mieter;
        } else {
            System.out.println("Fehler: Parameter mieter ist null.");
        }
    }

    public int getMiete() {
        return miete;
    }

    public void setMiete(int miete) {
        if (miete >= 0) {
            this.miete = miete;
        } else {
            System.out.println("Fehler: ungueltige Miete: " + miete);
        }
    }

    // keine Set-Methode: wird nur von mieteEinheben verändert
    public int getMieteinnahmen() {
        return mieteinnahmen;
    }

    // ruft bezahlen des Mieters auf, gibt die Zahlung aus und
    // addiert sie zu den Mieteinnahmen
    public void mieteEinheben() {
        if (mieter != null) {
            int bezahlt = mieter.bezahlen(miete);
            if (bezahlt >= 0) {
                mieteinnahmen += bezahlt;
            } else {
                System.out.println("Fehler: der Mieter konnte die Miete nicht bezahlen!");
            }
        } else {
            System.out.println("Fehler: kein Mieter vorhanden.");
        }
    }

    // entfernt den Mieter (falls vorhanden)
    public void mieterKuendigen() {
        mieter = null;
    }

    public String toString() {
        String wohnung = "Wohnung: " + adresse + ", Miete: " + miete + ", Einnahmen: " + mieteinnahmen;
        String mieterString = "Mieter: ";
        if (mieter != null) {
            mieterString += mieter.toString();
        } else {
            mieterString += " kein Mieter vorhanden!";
        }
        return wohnung + "\n" + mieterString + "\n";
    }

    public void print() {
        System.out.println(this);
    }
}
