import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine(), " ");

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];

        st = new StringTokenizer(br.readLine(), " ");

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int counter = 0;
        int sum = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {

            sum += arr[right];
            while (sum > m) sum -= arr[left++];
            if (sum == m) counter++;

        }

        System.out.println(counter);

    }

}
