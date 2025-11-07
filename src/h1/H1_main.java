package h1;

public class H1_main {
    public static void main(String[] args) {
        double guthaben = 00;
        double monEingang = 200;

        int rating = 1;

        boolean warnhinweis = false;
        boolean negativ = false;

        System.out.println("Vorherige Rating: " + rating);

        if (guthaben < 0) {
            negativ = true;

            if (monEingang > Math.abs(guthaben)) {
                rating = rating + 1;
            } else {
                if (rating >= 0) {
                    rating = rating - 1;
                } else {
                    warnhinweis = true;
                }
            }
        } else if (guthaben > 0) {
            rating = rating + 3;
        } else {
            rating = rating + 2;
        }

        System.out.println("Guthaben: " + guthaben);
        System.out.println("Monatlicher Eingang: " + monEingang);
        System.out.println("Warnhinweis: " + warnhinweis);
        System.out.println("Negativ: " + negativ);
        System.out.println("Rating now: " + rating);



    }
}
