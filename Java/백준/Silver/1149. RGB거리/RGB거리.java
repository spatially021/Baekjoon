import java.util.Scanner;

class Main {
    private static int[][] DP;
    private static int[][] matrix;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt();

        matrix= new int[N][3];
        DP = new int[N][3];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = scan.nextInt();
            }
        }

        System.arraycopy(matrix[0], 0, DP[0], 0, 3);

        System.out.println(Math.min(topDown(N-1,0),Math.min(topDown(N-1,1),topDown(N-1,2))));

    }

    private static int topDown(int n, int color) {

        if (DP[n][color]==0){
            if(color==0){
                DP[n][color]=Math.min(topDown(n-1, 1),topDown(n-1, 2))+matrix[n][color];
            }else if(color==1){
                DP[n][color]=Math.min(topDown(n-1, 0),topDown(n-1, 2))+matrix[n][color];
            }else{
                DP[n][color]=Math.min(topDown(n-1, 0),topDown(n-1, 1))+matrix[n][color];
            }

        }

        return DP[n][color];

    }
}