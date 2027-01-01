import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

		int cnt=scan.nextInt();
		for(int i=0;i<cnt;i++){
			int A=scan.nextInt();
			int B=scan.nextInt();
			int X=scan.nextInt();
			sb.append(A*(X-1)+B).append("\n");
		}

		scan.close();

		System.out.println(sb);

    }
}