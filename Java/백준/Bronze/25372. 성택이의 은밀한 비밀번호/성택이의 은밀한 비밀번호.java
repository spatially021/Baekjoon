import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt = scan.nextInt();

        StringBuilder sb = new StringBuilder();

        scan.nextLine();

        for (int i = 0; i < cnt; i++) {
            String input = scan.nextLine();
            if (input.length() >= 6 && input.length() <= 9)
                sb.append("yes").append("\n");
            else
                sb.append("no").append("\n");
        }

        scan.close();

        System.out.println(sb);

    }
}