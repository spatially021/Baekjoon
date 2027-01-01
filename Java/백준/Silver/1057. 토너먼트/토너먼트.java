import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt();
        int kim = scan.nextInt();
        int lim = scan.nextInt();

        boolean k = kim > lim;

        int round = 0;

        while (true) {
            round++;
            if ((k ? kim % 2 == 0 : lim % 2 == 0) && Math.abs(kim - lim) == 1) break;
            else {
                if (kim % 2 == 0) kim /= 2;
                else kim = kim / 2 + 1;
                if (lim % 2 == 0) lim /= 2;
                else lim = lim / 2 + 1;
            }
        }

        System.out.println(round);

    }
}