public class Person {

    private String name;
    private boolean maennlich;
    private boolean fuehrerschein;
    private int groesse;
    private int gewicht;

    public Person() {
        setName("n/a");
        setMaennlich(true);
        setFuehrerschein(true);
        setGroesse(170);
        setGewicht(70);
    }

    public Person(String name, boolean maennlich, boolean fuehrerschein,
                  int groesse, int gewicht) {
        setName(name);
        setMaennlich(maennlich);
        setFuehrerschein(fuehrerschein);
        setGroesse(groesse);
        setGewicht(gewicht);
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

    public boolean isMaennlich() {
        return maennlich;
    }

    public void setMaennlich(boolean maennlich) {
        this.maennlich = maennlich;
    }

    public boolean hasFuehrerschein() {
        return fuehrerschein;
    }

    public void setFuehrerschein(boolean fuehrerschein) {
        this.fuehrerschein = fuehrerschein;
    }

    public int getGroesse() {
        return groesse;
    }

    public void setGroesse(int groesse) {
        if (groesse >= 110 && groesse <= 220) {
            this.groesse = groesse;
        } else {
            System.out.println("Fehler: ungueltige Groesse: " + groesse);
        }
    }

    public int getGewicht() {
        return gewicht;
    }

    public void setGewicht(int gewicht) {
        if (gewicht >= 30 && gewicht <= 150) {
            this.gewicht = gewicht;
        } else {
            System.out.println("Fehler: ungueltiges Gewicht: " + gewicht);
        }
    }

    public double bmiBerechnen() {
        double groesseInMeter = groesse / 100.0;
        return gewicht / (groesseInMeter * groesseInMeter);
    }

    public void bmiAusgeben() {
        double bmi = bmiBerechnen();
        int untergrenze;
        int obergrenze;
        if (maennlich) {
            untergrenze = 20;
            obergrenze = 25;
        } else {
            untergrenze = 19;
            obergrenze = 24;
        }

        String einstufung;
        if (bmi < untergrenze) {
            einstufung = "Untergewicht";
        } else if (bmi <= obergrenze) {
            einstufung = "Normalgewicht";
        } else {
            einstufung = "Uebergewicht";
        }
        System.out.printf("%s: BMI %.1f (%s)%n", name, bmi, einstufung);
    }

    public String toString() {
        String geschlecht;
        if (maennlich) {
            geschlecht = "m";
        } else {
            geschlecht = "w";
        }
        return name + " (" + geschlecht + "), Grösse: " + groesse
                + " cm, Gewicht: " + gewicht + " kg";
    }

    public void printPerson() {
        System.out.println(this); // toString() wird "automatisch" aufgerufen, da hier ein String benötigt wird
    }
}
