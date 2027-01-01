import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int a = scan.nextInt();
        int b = scan.nextInt();

        int sum = 0;
        int min = -1;
        boolean isMin = false;

        for (int n = a; n <= b; n++) {
            int temp = 0;
            for (int i = 1; i <= n; i++) {

                if (n % i == 0) temp++;

            }
            if (temp == 2) {
                sum += n;
                if (!isMin) {
                    min = n;
                    isMin = true;
                }
            }

        }

        scan.close();
        if (sum != 0) System.out.println(sum + "\n" + min);
        else System.out.println(-1);

    }
}