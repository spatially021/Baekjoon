import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int A = scan.nextInt(), B = scan.nextInt();

        scan.close();

        int P = B - A;
        int Q = B;

        int gcd = gcd(P, Q);

        System.out.println(P / gcd + " " + Q / gcd);

    }

    private static int gcd(int p, int q) {
        if (q == 0)
            return p;
        return gcd(q, p % q);
    }
}