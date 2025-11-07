package h3;

public class H3_main {
    public static void main(String[] args) {

        int max = 5;
        int fix = 2;
        int wartend = 12;

        boolean istVoll = false;

        if (fix < max && wartend > 0) {

            int frei = max - fix;

            if (wartend >= frei) {

                fix = max;
                wartend = wartend - frei;
            }
            else {

                fix = fix + wartend;
                wartend = 0;
            }
        }


        if (fix == max) {
            istVoll = true;
        }

        else {
            istVoll = false;
        }

        System.out.println("Maximale Plätze: " + max);
        System.out.println("Fixplätze: " + fix);
        System.out.println("Warteliste: " + wartend);
        System.out.println("Ist voll: " + istVoll);
    }



}
