public class Stand {

    private String name;
    private boolean essen;

    public Stand() {
        setName("n/a");
        setEssen(false);
    }

    public Stand(String name, boolean essen) {
        setName(name);
        setEssen(essen);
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

    public boolean isEssen() {
        return essen;
    }

    public void setEssen(boolean essen) {
        this.essen = essen;
    }

    public String toString() {
        String art;
        if (essen) {
            art = "Essensstand";
        } else {
            art = "Marktstand";
        }
        return name + " (" + art + ")";
    }

    public void printStand() {
        System.out.println(this);
    }
}
