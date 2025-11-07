package h3;

public class H3_main {
    public static void main(String[] args) {
        int max = 5;
        int fix = 2;
        int wartend = 12;
        boolean istVoll = false;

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

        System.out.println("Maximale Plätze: " + max);
        System.out.println("Fix vergebene Plätze: " + fix);
        System.out.println("Wartende Personen: " + wartend);
        System.out.println("Ist voll: " + istVoll);
    }
}
