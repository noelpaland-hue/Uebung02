package h1;

public class H1_main {
    public static void main(String[] args) {
        int z = 7;
        int startwert = z;
        if (z > 10) {
            z = z - 10;
            System.out.println("Der Startwert (" + startwert + ") ist größer als 10. Der Wert wurde um 10 verkleinert.");
        } else {
            System.out.println("Der Startwert (" + startwert + ") ist nicht größer als 10. Der Wert bleibt unverändert.");
        }
        System.out.println("Der finale Wert von z ist: " + z);
    }
}
