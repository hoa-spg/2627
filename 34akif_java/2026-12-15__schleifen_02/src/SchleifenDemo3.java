public class SchleifenDemo3 {

    public void herunterzaehlenVonNbisNull(int n) {
        // i >= n, i <= n, i <= 0
        for (int i=n; i >= 0; i--) {
            System.out.print(i + " ");
        }
    }

    /**
     * Beispiel zahlenVonBisInZweierSchritten(-3, 6)
     *  => -3, -1, 1, 3, 5
     */
    public void zahlenVonBisInZweierSchritten(int von, int bis) {
        if (von <= bis) {
            for (int i=von; i<=bis; i+=2) {
                System.out.print(i + " ");
            }
        } else {
            System.out.println("Fehler: ungueltige Parameter " + von + ", " + bis);
        }
    }
}
