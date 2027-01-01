import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int input = scan.nextInt();

        if (input == 1010) {
            System.out.println(20);
        } else if (input > 99) {
            int a = input / 100;
            input %= 100;
            int b = input / 10;
            int c = input % 10;
            if (b == 0) System.out.println(a * 10 + c);
            else System.out.println(a + b * 10 + c);

        } else {
            System.out.println(input / 10 + input % 10);
        }

    }
}