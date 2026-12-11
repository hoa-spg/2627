public class SchleifenDemo {

    public SchleifenDemo() {

    }

    public void zeichne10Sterne() {
        System.out.println("*");
        System.out.println("*");
        System.out.println("*");
        System.out.println("*");
        System.out.println("*");
        System.out.println("*");
        System.out.println("*");
        System.out.println("*");
        System.out.println("*");
        System.out.println("*");
    }

    public void zeichne10Sterne2() {

        // for ( Zählvariable; Fortsetzungsbedinung; Veränderung der Zählvariable) {

        // }
        // i = i + 1
        // i++


        for (int i=0; i<10; i++) {
            System.out.println("Durchlauf " + i + ": *");
        }
    }

    public void zahlenVon1Bis10() {
        for (int i=1; i<=10; i++) {
            System.out.print(i + " ");
        }
    }

    public void zahlenVon1BisN(int n) {
        for (int i=1; i<=n; i++) {
            System.out.print(i + " ");
        }
    }
}
