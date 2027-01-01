import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int N=scan.nextInt();
        int M=scan.nextInt();
        int K=scan.nextInt();

        System.out.println(Math.min(M,K)+Math.min(N-M,N-K));

    }
}