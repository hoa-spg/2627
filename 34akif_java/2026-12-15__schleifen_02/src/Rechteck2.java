public class Rechteck2 {

    private int laenge;
    private int breite;

    public Rechteck2() {
        setLaenge(20);
        setBreite(7);
    }

    public Rechteck2(int laenge, int breite) {
        setLaenge(laenge);
        setBreite(breite);
    }

    public int getLaenge() {
        return laenge;
    }

    public void setLaenge(int laenge) {
        if (laenge > 0) {
            this.laenge = laenge;
        } else {
            System.out.println("Fehler: ungueltige Länge " + laenge);
        }
    }

    public int getBreite() {
        return breite;
    }

    public void setBreite(int breite) {
        if (breite > 0) {
            this.breite = breite;
        } else {
            System.out.println("Fehler: ungueltige Breite");
        }
    }

    /*
        Gibt Rechteck "graphisch" auf Konsole aus

        Z.B.:
         ####################
         #                  #
         #                  #
         #                  #
         #                  #
         #                  #
         ####################

         => 2 verschachtelte Schleifen
     */
    public void print() {
        // Zeilen ... breite
        // Spalten ... laenge
        for (int z=0; z<breite; z++) {
            for (int s=0; s<laenge; s++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }


}
