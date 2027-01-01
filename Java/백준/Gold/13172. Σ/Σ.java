import java.io.*;
import java.util.*;

public class Main {

    private static final int modNum = 1_000_000_007;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int m = Integer.parseInt(br.readLine());

        long N = 1;
        long S = 0;


        for (int c = 0; c < m; c++) {

            st = new StringTokenizer(br.readLine(), " ");

            int n = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());

            S = s * N + S * n;
            N *= n;

            S %= modNum;
            N %= modNum;

        }

        if (S % N == 0) System.out.println(S / N);
        else System.out.println((search(N, modNum - 2) * S) % modNum);


    }

    private static long search(long N, int index) {
        if (index == 1) return N;

        long temp = search(N, index / 2);

        if (index % 2 == 1) return temp * temp % modNum *    N % modNum;
        else return temp * temp % modNum;

    }

}
