import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int broken = scan.nextInt();
        int cnt = scan.nextInt();

        int[] pack = new int[cnt];
        int[] each = new int[cnt];

        for (int i = 0; i < cnt; i++) {
            pack[i] = scan.nextInt();
            each[i] = scan.nextInt();
        }

        Arrays.sort(pack);
        Arrays.sort(each);


        if (each[0] * 6 < pack[0]) System.out.println(broken * each[0]);
        else {
            int p = broken / 6;
            int e = broken % 6;

            if (e > 0)
                System.out.println(each[0] * e > pack[0] ? (p + 1) * pack[0] : pack[0] * p + each[0] * e);
            else System.out.println(pack[0] * p);

        }

    }
}
