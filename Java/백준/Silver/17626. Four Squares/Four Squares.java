import java.util.Scanner;

class Main{

	public static void main(String[] args){
		
		Scanner scan=new Scanner(System.in);

		int num=scan.nextInt();
		
		scan.close();
		
		int dp[]=new int[num+1];
		dp[1]=1;

		for(int i=1;i<=num;i++){
			int min=Integer.MAX_VALUE;			
			for(int j=1;j*j<=i;j++){
				int temp=i-j*j;
				min=Math.min(min, dp[temp]);
			}

			dp[i]=min+1;
		}

		System.out.println(dp[num]);

	}
}