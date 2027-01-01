import java.util.*;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		StringBuilder sb = new StringBuilder();

		int[] dp = new int[11];

		int cnt = scan.nextInt();
		dp[1]=1;
		dp[2]=2;
		dp[3]=4;

		for(int i=4;i<11;i++){
			dp[i]=dp[i-3]+dp[i-2]+dp[i-1];
		}

		for (int q = 0; q < cnt; q++) {
			sb.append(dp[scan.nextInt()]).append("\n");
		}

		scan.close();

		System.out.println(sb);

	}
}
