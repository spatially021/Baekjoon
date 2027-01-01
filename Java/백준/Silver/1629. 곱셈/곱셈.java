import java.util.Scanner;

class Main {
    private static long c;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        long a = scan.nextLong();
        long b = scan.nextLong();
        c = scan.nextLong();


        System.out.println(fpow(a, b));

    }

    private static long fpow(long C, long n) {
        if (n == 1) return C%c;
        else {
            long x = fpow(C, n / 2);
            if (n % 2 == 0) return x * x % c;
            else return (x * x % c) * C % c;
        }
    }

}