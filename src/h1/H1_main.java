package h1;

public class H1_main {
    public static void main(String[] args) {

        double guthaben = -100;      // aktuelles Guthaben
        double monEingang = 200;     // monatlicher Geldeingang
        int rating = -2;             // aktuelle Bewertung
        boolean warnhinweis;
        boolean negativ;

        if (guthaben < 0) {
            negativ = true;
        } else {
            negativ = false;
        }

        if (guthaben > 0) {
            rating += 3;
        } else if (guthaben == 0) {
            rating += 2;
        } else {
            double absGuthaben = Math.abs(guthaben);

            if (monEingang >= absGuthaben) {
                rating += 1;
            } else {
                rating -= 1;
            }
        }

        if (guthaben < 0 && monEingang < Math.abs(guthaben) && rating < 0) {
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }

        System.out.println("Guthaben: " + guthaben);
        System.out.println("Monatlicher Eingang: " + monEingang);
        System.out.println("Rating: " + rating);
        System.out.println("Negativ: " + negativ);
        System.out.println("Warnhinweis: " + warnhinweis);
    }
}
