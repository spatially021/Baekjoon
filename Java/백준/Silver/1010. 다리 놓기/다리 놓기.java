import java.util.*;

class Main {

    static int dp[][]=new int[30][30];

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt = scan.nextInt();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cnt; i++) {

            int west = scan.nextInt();
            int east = scan.nextInt();

            sb.append(combi(east, west)).append("\n");

        }

        System.out.println(sb);

        scan.close();

    }

    static int combi(int n, int r) {

        if(dp[n][r]>0) return dp[n][r];
        else if(n==r||r==0) return 1;
        else return dp[n][r]=combi(n-1,r-1)+combi(n-1,r);

    }
}