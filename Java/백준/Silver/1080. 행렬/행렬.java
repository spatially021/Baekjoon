import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] input = br.readLine().split(" ");

        int N = Integer.parseInt(input[0]);
        int M = Integer.parseInt(input[1]);

        int counter=0;

        int[][] A = new int[N][M];
        int[][] B = new int[N][M];

        for(int i=0;i<N;i++){
            input=br.readLine().split("");
            for(int j=0;j<M;j++){
                A[i][j]=Integer.parseInt(input[j]);
            }
        }

        for(int i=0;i<N;i++){
            input=br.readLine().split("");
            for(int j=0;j<M;j++){
                B[i][j]=Integer.parseInt(input[j]);
            }
        }

        if (N < 3 && M < 3) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < M; j++) {
                    if (A[i][j] != B[i][j]) {
                        System.out.println(-1);
                        return;
                    }
                }
            }

            System.out.println(0);
        } else {
            for (int x = 0; x <= N - 3; x++) {
                for (int y = 0; y <= M - 3; y++) {
                    if (A[x][y] != B[x][y]) {
                        A = reverse(A, x, y);
                        counter++;
                    }
                }
            }

            if (check(A,B)) System.out.println(counter);
            else System.out.println(-1);

        }

    }

    private static int[][] reverse(int[][] arr, int x, int y) {
        for (int i = x; i < x + 3; i++) {
            for (int j = y; j < y + 3; j++) {
                arr[i][j] = arr[i][j] == 1 ? 0 : 1;
            }
        }

        return arr;
    }

    private static boolean check(int[][] arr1, int[][] arr2) {
        int counter = 0;
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[0].length; j++) {
                if (arr1[i][j] != arr2[i][j]) counter++;
            }
        }

        return counter == 0;
    }


}