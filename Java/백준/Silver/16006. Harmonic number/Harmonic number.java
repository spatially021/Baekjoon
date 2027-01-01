import java.math.BigInteger;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();
        scan.close();

        BigInteger[] frac = new BigInteger[]{BigInteger.ONE, BigInteger.ONE};

        for (int i = 2; i <= N; i++) {
            frac = accumulateSum(frac, i);
        }

        frac = reduce(frac);

        System.out.println(frac[0] + "\n" + frac[1]);
    }

    private static BigInteger[] accumulateSum(BigInteger[] n, long p) {
        BigInteger numerator = n[0].multiply(BigInteger.valueOf(p)).add(n[1]);
        BigInteger denominator = n[1].multiply(BigInteger.valueOf(p));

        return new BigInteger[]{numerator, denominator};
    }

    private static BigInteger[] reduce(BigInteger[] n) {
        BigInteger gcd = gcd(n[0], n[1]);
        return new BigInteger[]{n[0].divide(gcd), n[1].divide(gcd)};
    }

    private static BigInteger gcd(BigInteger a, BigInteger b) {
        while (!b.equals(BigInteger.ZERO)) {
            BigInteger temp = a.mod(b);
            a = b;
            b = temp;
        }
        return a;
    }
}
