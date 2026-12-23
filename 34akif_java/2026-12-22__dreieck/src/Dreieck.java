public class Dreieck {

    public void zeichneDreieck(int hoehe) {
        for (int i=0; i<hoehe; i++) {
            for (int j=0; j<hoehe; j++) {
                if (j < hoehe - i) {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}
