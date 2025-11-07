package h2;

public class H2_main {
    public static void main(String[] args) {
        // 1. Variablen deklarieren und initialisieren
        int jahr = 2024;        // beliebiges Jahr
        boolean schalt;         // wird später berechnet

        // 2. Überprüfen, ob Schaltjahr
        // Regel: Jahr ist durch 4 teilbar → Schaltjahr
        // Ausnahme: durch 100 teilbar → kein Schaltjahr
        // Ausnahme der Ausnahme: durch 400 teilbar → doch Schaltjahr
        if (jahr % 4 == 0) {
            if (jahr % 100 == 0) {
                if (jahr % 400 == 0) {
                    schalt = true;
                } else {
                    schalt = false;
                }
            } else {
                schalt = true;
            }
        } else {
            schalt = false;
        }

        // 3. Ausgabe
        System.out.println("Jahr: " + jahr);
        System.out.println("Schaltjahr: " + schalt);
    }
}
