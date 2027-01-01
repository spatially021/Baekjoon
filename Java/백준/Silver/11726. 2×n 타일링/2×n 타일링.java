import java.util.*;

class Main {

	public static void main(String[] args) {

		long[] dp=new long[1001];

		Scanner scan = new Scanner(System.in);

		int N=scan.nextInt();

		scan.close();

		dp[1]=1;
		dp[2]=2;

		for(int i=3;i<1001;i++){
			dp[i]=(dp[i-1]+dp[i-2])%10007;
		}

		System.out.println(dp[N]);
	}
}