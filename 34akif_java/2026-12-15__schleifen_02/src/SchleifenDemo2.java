public class SchleifenDemo2 {

    /**
     * Gibt Zahlen von 0 bis n (exklusive) aus
     * @param n
     */
    public void zahlenVon0BisNfor(int n) {
        for (int i=0; i<n; i++) {
            System.out.print(i + " ");
        }
    }

    public void zahlenVon0BisNwhile(int n) {
        int i = 0;
        // Bedingung wird vor der ersten Ausführung
        // der Schleife geprüft
        while (i<n) {
            System.out.print(i + " ");
            i++;
        }
    }

    public void zahlenVon0BisNdoWhile(int n) {
        if (n > 0) {
            int i = 0;
            // Fortsetzungsbedingung wird erst nach
            // erstem Durchlauf der Schleife geprüft
            do {
                System.out.print(i + " ");
                i++;
            } while (i < n);
        } else {
            // Fehler
        }
    }

    public void zahlenVonBisFor(int von, int bis) {
        if (von <= bis) {
            for (int i=von; i<bis; i++) {
                System.out.print(i);
                if (i < bis-1) {
                    System.out.print(", ");
                }
            }
        } else {
            System.out.println("Fehler: Parameter von muss kleiner gleich Parameter bis sein.");
        }
    }

    public void zahlenVonBisWhile(int von, int bis) {
        if (von <= bis) {
            int i = von;
            while (i < bis) {
                System.out.print(i);
                if (i < bis-1) {
                    System.out.print(", ");
                }
                i++;
            }
        } else {
            System.out.println("Fehler: Parameter von muss kleiner gleich Parameter bis sein.");
        }
    }

    public void multiplikationsTabelle(int zahl) {
        System.out.println("Multiplikationstabelle für " + zahl);
        for (int i=0; i<10; i++) {
            System.out.println(zahl + " * " + i + " = " + (i*zahl));
        }
    }

//    public void login() {
//        boolean loginSuccessful = false;
//        do {
//            String passwort = inputPassword();
//            loginSuccessful = validatePassword(passwort);
//        } while (!loginSuccessful);
//    }

}
