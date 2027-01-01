import java.util.Scanner;

class Main {
    private static StringBuilder sb;
    private static int[] memo;
    private static int[] sum_0;
    private static int[] sum_1;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        sb = new StringBuilder();

        memo = new int[41];
        sum_0 = new int[41];
        sum_0[0] = 1;
        sum_0[1] = 0;
        sum_1 = new int[41];
        sum_1[0] = 0;
        sum_1[1] = 1;

        int cnt = scan.nextInt();

        for (int i = 0; i < cnt; i++) {
            int N = scan.nextInt();
            for (int j = 2; j <= N; j++) {
                if (sum_0[j] == 0)
                    sum_0[j] = sum_0[j - 1] + sum_0[j - 2];
                if (sum_1[j] == 0)
                    sum_1[j] = sum_1[j - 1] + sum_1[j - 2];
            }

            sb.append(sum_0[N]).append(" ").append(sum_1[N]).append("\n");
        }

        scan.close();

        System.out.println(sb);

    }

}
