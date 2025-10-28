package h2;

public class H2_main {
    public static void  main(String[] args) {
        int i = 28;
        int j = 13;
        int k = 42;
        int min;
        int max;

        // Logik (min)
            // Setze 'min' initial auf Wert 'i'
        min = i;

        if (j < min) {
            min = j;
        }
        if (k < min) {
            min = k;
        }

        // Logik (max)
            // Setze 'max' initial auf Wert 'i'
        max = i;

        if (j > max) {
            max = j;
        }
        if (k > max) {
            max = k;
        }
        System.out.println("Die Startwerte sind: i=" + i + ", j=" + j + ", k=" + k);
        System.out.println("Das Minimum (min) ist: " + min);
        System.out.println("Das Maximum (max) ist: " + max);
    }
}
