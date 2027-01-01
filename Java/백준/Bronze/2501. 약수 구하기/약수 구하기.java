import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int num1 = scan.nextInt();
        int num2 = scan.nextInt();
        int cnt = 0;
        int share = 0;

        for (int i = 1; i <= num1; i++) {
            if (num1 % i == 0) {
                cnt++;
                if (cnt == num2) {
                    share = i;
                    break;
                }
            }
        }

        System.out.println(share);


    }
}