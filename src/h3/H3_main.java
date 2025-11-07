package h3;

public class H3_main {
    public static void main(String[] args) {
        // 1. Variablen deklarieren und initialisieren
        int max = 5;        // maximale Anzahl von Fixplätzen
        int fix = 2;        // aktuell vergebene Fixplätze
        int wartend = 12;   // Personen auf der Warteliste
        boolean istVoll = false; // wird später angepasst

        // 2. Logik zur Verwaltung der Warteliste
        if (fix < max && wartend > 0) {
            int freiePlaetze = max - fix;

            if (wartend >= freiePlaetze) {
                fix += freiePlaetze;
                wartend -= freiePlaetze;
                istVoll = true;
            } else {
                fix += wartend;
                wartend = 0;
                istVoll = false;
            }
        } else {
            if (fix >= max) {
                istVoll = true;
            } else {
                istVoll = false;
            }
        }

        // 3. Ausgabe
        System.out.println("Maximale Plätze: " + max);
        System.out.println("Fix vergebene Plätze: " + fix);
        System.out.println("Wartende Personen: " + wartend);
        System.out.println("Ist voll: " + istVoll);
    }
}
