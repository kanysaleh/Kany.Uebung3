package h1;

public class H1_main {
    public static void main(String[] args) {
        // 1. Variablen deklarieren und mit beliebigen Werten initialisieren
        double guthaben = -200;      // aktuelles Guthaben
        double monEingang = 300;     // monatlicher Geldeingang
        int rating = -2;             // aktuelle Bewertung
        boolean warnhinweis;
        boolean negativ;

        // 2. negativ setzen, wenn guthaben < 0
        if (guthaben < 0) {
            negativ = true;
        } else {
            negativ = false;
        }

        // 3. rating anpassen
        if (guthaben > 0) {
            rating += 3; // Guthaben positiv
        } else if (guthaben == 0) {
            rating += 2; // Guthaben genau 0
        } else { // guthaben < 0
            double absGuthaben = Math.abs(guthaben);

            if (monEingang >= absGuthaben) {
                rating += 1;
            } else {
                rating -= 1;
            }
        }

        // 4. warnhinweis setzen
        if (guthaben < 0 && monEingang < Math.abs(guthaben) && rating < 0) {
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }

        // 5. Ausgabe aller Variablen
        System.out.println("Guthaben: " + guthaben);
        System.out.println("Monatlicher Eingang: " + monEingang);
        System.out.println("Rating: " + rating);
        System.out.println("Negativ: " + negativ);
        System.out.println("Warnhinweis: " + warnhinweis);
    }
}
