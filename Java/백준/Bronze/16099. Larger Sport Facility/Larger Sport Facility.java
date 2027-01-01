import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int cnt = scan.nextInt();

        for (int i = 0; i < cnt; i++) {
            long S1 = scan.nextLong() * scan.nextLong();
            long S2 = scan.nextLong() * scan.nextLong();
            if (S1 == S2) sb.append("Tie").append("\n");
            else sb.append(S1 > S2 ? "TelecomParisTech" : "Eurecom").append("\n");
        }

        System.out.println(sb);

    }
}