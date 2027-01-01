import java.util.*;

class Main {
    private static long dp[]=new long[101];
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        long T=scan.nextLong();
        StringBuilder sb=new StringBuilder();
        dp[0]=0;
        dp[1]=1;
        dp[2]=1;
        dp[3]=1;

        for(int t=0;t<T;t++){
            sb.append(P(scan.nextInt())).append("\n");
        }

        scan.close();
        System.out.println(sb);
    }


    private static long P(int N){
        if(dp[N]>0) return dp[N];
        else{
            return dp[N]=P(N-2)+P(N-3);
        }


    }

}